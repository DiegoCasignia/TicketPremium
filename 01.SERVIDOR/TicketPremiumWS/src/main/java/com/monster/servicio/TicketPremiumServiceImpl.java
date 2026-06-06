package com.monster.servicio;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.cliente.FederacionServiceClient;
import com.monster.dao.CompraDAO;
import com.monster.dao.DetalleCompraDAO;
import com.monster.excepcion.CompraException;
import com.monster.excepcion.PartidoNoEncontradoException;
import com.monster.excepcion.SinDisponibilidadException;
import com.monster.modelo.Compra;
import com.monster.modelo.CompraRequest;
import com.monster.modelo.DetalleCompra;
import com.monster.modelo.Factura;
import com.monster.modelo.LocalidadPartido;
import com.monster.modelo.PartidoFutbol;
import com.monster.modelo.ReporteVentas;
import jakarta.jws.WebService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebService(
    endpointInterface = "com.monster.servicio.TicketPremiumService",
    targetNamespace = "http://servicio.monster.com/",
    serviceName = "TicketPremiumService",
    portName = "TicketPremiumServicePort"
)
public class TicketPremiumServiceImpl implements TicketPremiumService {
    
    private static final Logger LOGGER = Logger.getLogger(TicketPremiumServiceImpl.class.getName());
    
    private final FederacionServiceClient federacionClient;
    private final CompraDAO compraDAO;
    private final DetalleCompraDAO detalleCompraDAO;
    
    // Cache simple para partidos (evita múltiples llamadas a Federación)
    private List<PartidoFutbol> cachePartidos;
    private long lastCacheUpdate = 0;
    private static final long CACHE_DURATION = 60000; // 1 minuto
    
    public TicketPremiumServiceImpl() {
        this.federacionClient = new FederacionServiceClient();
        this.compraDAO = new CompraDAO();
        this.detalleCompraDAO = new DetalleCompraDAO();
        LOGGER.info("Servicio TicketPremiumServiceImpl inicializado");
    }
    
    @Override
    public List<PartidoFutbol> consultarPartidosDisponibles() {
        LOGGER.info("=== consultarPartidosDisponibles() ===");
        
        // Verificar cache
        long ahora = System.currentTimeMillis();
        if (cachePartidos != null && (ahora - lastCacheUpdate) < CACHE_DURATION) {
            LOGGER.info("Retornando partidos desde cache");
            return cachePartidos;
        }
        
        // Obtener partidos desde la Federación
        List<PartidoFutbol> partidos = federacionClient.consultarPartidosDisponibles();
        
        // Obtener localidades para cada partido
        for (PartidoFutbol partido : partidos) {
            try {
                List<LocalidadPartido> localidades = 
                    federacionClient.consultarLocalidades(partido.getCodigo());
                partido.setLocalidades(localidades);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, 
                    "Error al obtener localidades para partido " + partido.getCodigo(), e);
                partido.setLocalidades(new ArrayList<>());
            }
        }
        
        // Actualizar cache
        cachePartidos = partidos;
        lastCacheUpdate = ahora;
        
        LOGGER.log(Level.INFO, "Partidos disponibles retornados: {0}", partidos.size());
        return partidos;
    }
    
    @Override
    public List<LocalidadPartido> consultarLocalidades(Integer codigoPartido) 
            throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "=== consultarLocalidades({0}) ===", codigoPartido);
        
        // Validar parámetro
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException(
                "Código de partido inválido: " + codigoPartido);
        }
        
        // Verificar en cache primero
        PartidoFutbol partidoCache = buscarEnCache(codigoPartido);
        if (partidoCache != null && !partidoCache.getLocalidades().isEmpty()) {
            LOGGER.info("Localidades obtenidas desde cache");
            return partidoCache.getLocalidades();
        }
        
        // Consultar a Federación
        List<LocalidadPartido> localidades = 
            federacionClient.consultarLocalidades(codigoPartido);
        
        if (localidades == null || localidades.isEmpty()) {
            throw new PartidoNoEncontradoException(
                "No se encontraron localidades disponibles para el partido: " + codigoPartido);
        }
        
        return localidades;
    }
    
    @Override
    public Factura comprarBoletos(CompraRequest compraRequest) 
            throws PartidoNoEncontradoException, 
                   SinDisponibilidadException, 
                   CompraException {
        
        LOGGER.log(Level.INFO, "=== comprarBoletos() - Partido: {0} ===", 
            compraRequest.getCodigoPartido());
        
        // Validar request
        validarCompraRequest(compraRequest);
        
        Integer codigoPartido = compraRequest.getCodigoPartido();
        
        // Obtener información del partido
        PartidoFutbol partido = buscarEnCache(codigoPartido);
        if (partido == null) {
            // Si no está en cache, obtener partidos y buscar
            consultarPartidosDisponibles();
            partido = buscarEnCache(codigoPartido);
        }
        
        if (partido == null) {
            throw new PartidoNoEncontradoException(
                "Partido no encontrado: " + codigoPartido);
        }
        
        // Obtener localidades actualizadas desde Federación
        List<LocalidadPartido> localidadesActuales = 
            federacionClient.consultarLocalidades(codigoPartido);
        
        // Crear compra
        Compra compra = new Compra();
        compra.setCodigoPartido(codigoPartido);
        compra.setEstado("PENDIENTE");
        
        // Procesar cada detalle de la compra
        for (CompraRequest.DetalleCompraRequest detalleReq : compraRequest.getDetalles()) {
            
            // Buscar localidad
            LocalidadPartido localidad = localidadesActuales.stream()
                .filter(l -> l.getCodigoLocalidad().equals(detalleReq.getCodigoLocalidad()))
                .findFirst()
                .orElse(null);
            
            if (localidad == null) {
                throw new SinDisponibilidadException(
                    "Localidad no encontrada: " + detalleReq.getCodigoLocalidad());
            }
            
            // Validar disponibilidad
            if (localidad.getDisponibilidad() < detalleReq.getCantidad()) {
                throw new SinDisponibilidadException(
                    String.format("No hay suficientes boletos en %s. Solicitados: %d, Disponibles: %d",
                        detalleReq.getCodigoLocalidad(), 
                        detalleReq.getCantidad(), 
                        localidad.getDisponibilidad()));
            }
            
            // Decrementar disponibilidad en Federación
            boolean decrementado = federacionClient.decrementarDisponibilidad(
                codigoPartido, 
                detalleReq.getCodigoLocalidad(), 
                detalleReq.getCantidad());
            
            if (!decrementado) {
                throw new CompraException(
                    "No se pudo procesar la compra para " + detalleReq.getCodigoLocalidad());
            }
            
            // Crear detalle de compra
            DetalleCompra detalle = new DetalleCompra(
                detalleReq.getCodigoLocalidad(),
                detalleReq.getCantidad(),
                localidad.getPrecio()
            );
            compra.getDetalles().add(detalle);
        }
        
        // Calcular totales (subtotal + IVA)
        compra.calcularTotales();
        compra.setEstado("COMPLETADA");
        
        // Guardar en base de datos
        compra = compraDAO.guardarCompra(compra);
        detalleCompraDAO.guardarDetalles(compra.getDetalles(), compra.getIdCompra(), codigoPartido);
        
        // Invalidar cache para forzar actualización
        cachePartidos = null;
        
        // Generar factura
        Factura factura = Factura.fromCompra(
            compra, 
            partido.getEquipoLocal(), 
            partido.getEquipoVisitante()
        );
        
        LOGGER.log(Level.INFO, "Compra completada exitosamente. Factura: {0}", 
            factura.getNumeroFactura());
        
        return factura;
    }
    
    @Override
    public ReporteVentas generarReporteVentas(Integer codigoPartido) 
            throws PartidoNoEncontradoException {
        
        LOGGER.log(Level.INFO, "=== generarReporteVentas({0}) ===", codigoPartido);
        
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException("Código de partido inválido");
        }
        
        // Buscar información del partido
        PartidoFutbol partido = buscarEnCache(codigoPartido);
        if (partido == null) {
            consultarPartidosDisponibles();
            partido = buscarEnCache(codigoPartido);
        }
        
        String nombrePartido = (partido != null) ? 
            partido.getEquipoLocal() + " vs " + partido.getEquipoVisitante() : 
            "Partido #" + codigoPartido;
        
        String fechaPartido = (partido != null) ? 
            partido.getFechaFormateada() : "No disponible";
        
        // Generar reporte desde la base de datos
        ReporteVentas reporte = compraDAO.generarReporteVentas(
            codigoPartido, nombrePartido, fechaPartido);
        
        LOGGER.log(Level.INFO, "Reporte generado: {0} localidades", 
            reporte.getResumenLocalidades().size());
        
        return reporte;
    }
    
    @Override
    public List<Compra> consultarHistorialCompras() {
        LOGGER.info("=== consultarHistorialCompras() ===");
        
        List<Compra> compras = compraDAO.consultarHistorialCompras();
        
        // Cargar detalles para cada compra
        for (Compra compra : compras) {
            List<DetalleCompra> detalles = 
                detalleCompraDAO.obtenerDetallesPorCompra(compra.getIdCompra());
            compra.setDetalles(detalles);
        }
        
        LOGGER.log(Level.INFO, "Historial retornado: {0} compras", compras.size());
        return compras;
    }
    
    // ==================== MÉTODOS PRIVADOS ====================
    
    /**
     * Busca un partido en el cache
     */
    private PartidoFutbol buscarEnCache(Integer codigoPartido) {
        if (cachePartidos != null) {
            return cachePartidos.stream()
                .filter(p -> p.getCodigo().equals(codigoPartido))
                .findFirst()
                .orElse(null);
        }
        return null;
    }
    
    /**
     * Valida que el request de compra sea válido
     */
    private void validarCompraRequest(CompraRequest request) throws CompraException {
        if (request == null) {
            throw new CompraException("La solicitud de compra no puede ser nula");
        }
        
        if (request.getCodigoPartido() == null || request.getCodigoPartido() <= 0) {
            throw new CompraException("Código de partido inválido");
        }
        
        if (request.getDetalles() == null || request.getDetalles().isEmpty()) {
            throw new CompraException("Debe incluir al menos un detalle de compra");
        }
        
        for (CompraRequest.DetalleCompraRequest detalle : request.getDetalles()) {
            if (detalle.getCodigoLocalidad() == null || detalle.getCodigoLocalidad().trim().isEmpty()) {
                throw new CompraException("Código de localidad inválido");
            }
            if (detalle.getCantidad() == null || detalle.getCantidad() <= 0) {
                throw new CompraException("La cantidad debe ser mayor a 0");
            }
        }
    }
}
