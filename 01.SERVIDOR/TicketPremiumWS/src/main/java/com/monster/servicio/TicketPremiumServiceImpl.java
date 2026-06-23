package com.monster.servicio;

import com.monster.cliente.FederacionCrudClient;
import com.monster.cliente.FederacionServiceClient;
import com.monster.dao.CompraDAO;
import com.monster.dao.DetalleCompraDAO;
import com.monster.excepcion.CompraException;
import com.monster.excepcion.PartidoNoEncontradoException;
import com.monster.excepcion.SinDisponibilidadException;
import com.monster.modelo.Amortizacion;
import com.monster.modelo.Asiento;
import com.monster.modelo.Compra;
import com.monster.modelo.CompraRequest;
import com.monster.modelo.DetalleCompra;
import com.monster.modelo.Estadio;
import com.monster.modelo.Factura;
import com.monster.modelo.Localidad;
import com.monster.modelo.LocalidadPartido;
import com.monster.modelo.PartidoFutbol;
import com.monster.modelo.ReporteVentas;
import com.monster.modelo.Usuario;
import jakarta.jws.WebService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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

    private FederacionServiceClient federacionClient;
    private FederacionCrudClient federacionCrudClient;
    private final CompraDAO compraDAO;
    private final DetalleCompraDAO detalleCompraDAO;

    private List<PartidoFutbol> cachePartidos;
    private long lastCacheUpdate = 0;
    private static final long CACHE_DURATION = 60000;

    public TicketPremiumServiceImpl() {
        this.compraDAO = new CompraDAO();
        this.detalleCompraDAO = new DetalleCompraDAO();
        LOGGER.info("Servicio TicketPremiumServiceImpl inicializado");
    }

    private FederacionServiceClient getFederacionClient() {
        if (federacionClient == null) {
            federacionClient = new FederacionServiceClient();
        }
        return federacionClient;
    }

    private FederacionCrudClient getFederacionCrudClient() {
        if (federacionCrudClient == null) {
            federacionCrudClient = new FederacionCrudClient();
        }
        return federacionCrudClient;
    }

    // ========== EXISTENTES ==========

    @Override
    public List<PartidoFutbol> consultarPartidosDisponibles() {
        LOGGER.info("=== consultarPartidosDisponibles() ===");
        long ahora = System.currentTimeMillis();
        if (cachePartidos != null && (ahora - lastCacheUpdate) < CACHE_DURATION) {
            LOGGER.info("Retornando partidos desde cache");
            return cachePartidos;
        }
        List<PartidoFutbol> partidos = getFederacionClient().consultarPartidosDisponibles();
        for (PartidoFutbol partido : partidos) {
            try {
                List<LocalidadPartido> localidades = 
                    getFederacionClient().consultarLocalidades(partido.getCodigo());
                partido.setLocalidades(localidades);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, 
                    "Error al obtener localidades para partido " + partido.getCodigo(), e);
                partido.setLocalidades(new ArrayList<>());
            }
        }
        cachePartidos = partidos;
        lastCacheUpdate = ahora;
        return partidos;
    }

    @Override
    public List<LocalidadPartido> consultarLocalidades(Integer codigoPartido) 
            throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "=== consultarLocalidades({0}) ===", codigoPartido);
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException("Código de partido inválido: " + codigoPartido);
        }
        PartidoFutbol partidoCache = buscarEnCache(codigoPartido);
        if (partidoCache != null && !partidoCache.getLocalidades().isEmpty()) {
            LOGGER.info("Localidades obtenidas desde cache");
            return partidoCache.getLocalidades();
        }
        List<LocalidadPartido> localidades = 
            getFederacionClient().consultarLocalidades(codigoPartido);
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
        validarCompraRequest(compraRequest);
        Integer codigoPartido = compraRequest.getCodigoPartido();
        PartidoFutbol partido = buscarEnCache(codigoPartido);
        if (partido == null) {
            consultarPartidosDisponibles();
            partido = buscarEnCache(codigoPartido);
        }
        if (partido == null) {
            throw new PartidoNoEncontradoException("Partido no encontrado: " + codigoPartido);
        }
        List<LocalidadPartido> localidadesActuales = 
            getFederacionClient().consultarLocalidades(codigoPartido);
        Compra compra = new Compra();
        compra.setCodigoPartido(codigoPartido);
        compra.setEstado("PENDIENTE");
        compra.setNombre(compraRequest.getNombre());
        compra.setTelefono(compraRequest.getTelefono());
        compra.setCedula(compraRequest.getCedula());
        for (CompraRequest.DetalleCompraRequest detalleReq : compraRequest.getDetalles()) {
            LocalidadPartido localidad = localidadesActuales.stream()
                .filter(l -> l.getCodigoLocalidad().equals(detalleReq.getCodigoLocalidad()))
                .findFirst()
                .orElse(null);
            if (localidad == null) {
                throw new SinDisponibilidadException(
                    "Localidad no encontrada: " + detalleReq.getCodigoLocalidad());
            }
            if (localidad.getDisponibilidad() < detalleReq.getCantidad()) {
                throw new SinDisponibilidadException(
                    String.format("No hay suficientes boletos en %s. Solicitados: %d, Disponibles: %d",
                        detalleReq.getCodigoLocalidad(), 
                        detalleReq.getCantidad(), 
                        localidad.getDisponibilidad()));
            }
            boolean decrementado = getFederacionClient().decrementarDisponibilidad(
                codigoPartido, detalleReq.getCodigoLocalidad(), detalleReq.getCantidad());
            if (!decrementado) {
                throw new CompraException(
                    "No se pudo procesar la compra para " + detalleReq.getCodigoLocalidad());
            }
            DetalleCompra detalle = new DetalleCompra(
                detalleReq.getCodigoLocalidad(),
                detalleReq.getCantidad(),
                localidad.getPrecio()
            );
            detalle.setAsientos(detalleReq.getAsientos());
            compra.getDetalles().add(detalle);
        }
        compra.calcularTotales();
        compra.setEstado("COMPLETADA");
        compra.setOpcionPago(compraRequest.getOpcionPago());
        compra.setPlazo(compraRequest.getPlazo());
        compra = compraDAO.guardarCompra(compra);
        detalleCompraDAO.guardarDetalles(compra.getDetalles(), compra.getIdCompra(), codigoPartido);
        cachePartidos = null;

        Factura factura = Factura.fromCompra(compra, partido.getEquipoLocal(), partido.getEquipoVisitante());

        // Si es crédito, generar tabla de amortización
        if ("credito".equals(compraRequest.getOpcionPago())) {
            factura.setTablaAmortizacion(
                generarTablaAmortizacion(compra.getTotal(), compraRequest.getPlazo(), compra.getFechaCompra().toLocalDate())
            );
        }

        return factura;
    }

    /**
     * Genera la tabla de amortización para crédito directo.
     * Tasa anual: 16.5% → tasa mensual: 16.5/12 = 1.375%
     * Método: cuota fija (francés)
     */
    private List<Amortizacion> generarTablaAmortizacion(BigDecimal monto, int plazoMeses, LocalDate fechaInicio) {
        List<Amortizacion> tabla = new ArrayList<>();
        BigDecimal tasaAnual = new BigDecimal("0.165");
        BigDecimal tasaMensual = tasaAnual.divide(new BigDecimal("12"), 10, RoundingMode.HALF_UP);

        // Calcular cuota fija: P * (r * (1+r)^n) / ((1+r)^n - 1)
        BigDecimal uno = BigDecimal.ONE;
        BigDecimal unoMasR = uno.add(tasaMensual);
        BigDecimal potencia = unoMasR.pow(plazoMeses);
        BigDecimal numerador = tasaMensual.multiply(potencia);
        BigDecimal denominador = potencia.subtract(uno);
        BigDecimal cuota = monto.multiply(numerador).divide(denominador, 2, RoundingMode.HALF_UP);

        BigDecimal saldo = monto;
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (int i = 1; i <= plazoMeses; i++) {
            BigDecimal interes = saldo.multiply(tasaMensual).setScale(2, RoundingMode.HALF_UP);
            BigDecimal capital = cuota.subtract(interes);
            saldo = saldo.subtract(capital).setScale(2, RoundingMode.HALF_UP);
            // Última cuota: ajustar saldo a cero
            if (i == plazoMeses) {
                capital = capital.add(saldo);
                cuota = capital.add(interes);
                saldo = BigDecimal.ZERO;
            }

            String fechaPago = fechaInicio.plusMonths(i).format(fmt);

            tabla.add(new Amortizacion(i, fechaPago, cuota, interes, capital, saldo));
        }

        return tabla;
    }

    @Override
    public ReporteVentas generarReporteVentas(Integer codigoPartido) 
            throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "=== generarReporteVentas({0}) ===", codigoPartido);
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException("Código de partido inválido");
        }
        PartidoFutbol partido = buscarEnCache(codigoPartido);
        if (partido == null) {
            consultarPartidosDisponibles();
            partido = buscarEnCache(codigoPartido);
        }
        String nombrePartido = (partido != null) ? 
            partido.getEquipoLocal() + " vs " + partido.getEquipoVisitante() : "Partido #" + codigoPartido;
        String fechaPartido = (partido != null) ? partido.getFechaFormateada() : "No disponible";
        return compraDAO.generarReporteVentas(codigoPartido, nombrePartido, fechaPartido);
    }

    @Override
    public List<Compra> consultarHistorialCompras() {
        LOGGER.info("=== consultarHistorialCompras() ===");
        List<Compra> compras = compraDAO.consultarHistorialCompras();
        for (Compra compra : compras) {
            List<DetalleCompra> detalles = 
                detalleCompraDAO.obtenerDetallesPorCompra(compra.getIdCompra());
            compra.setDetalles(detalles);
        }
        return compras;
    }

    // ========== PARTIDOS CRUD ==========

    @Override
    public List<PartidoFutbol> consultarTodosLosPartidos() {
        LOGGER.info("=== consultarTodosLosPartidos() ===");
        return getFederacionCrudClient().consultarTodosLosPartidos();
    }

    @Override
    public PartidoFutbol consultarPartido(Integer codigoPartido) throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "=== consultarPartido({0}) ===", codigoPartido);
        PartidoFutbol p = getFederacionCrudClient().consultarPartido(codigoPartido);
        if (p == null) throw new PartidoNoEncontradoException("Partido no encontrado: " + codigoPartido);
        return p;
    }

    @Override
    public PartidoFutbol insertarPartido(PartidoFutbol partido) {
        LOGGER.info("=== insertarPartido() ===");
        return getFederacionCrudClient().insertarPartido(partido);
    }

    @Override
    public boolean actualizarPartido(PartidoFutbol partido) throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "=== actualizarPartido({0}) ===", partido.getCodigo());
        boolean ok = getFederacionCrudClient().actualizarPartido(partido);
        if (!ok) throw new PartidoNoEncontradoException("Partido no encontrado: " + partido.getCodigo());
        return ok;
    }

    @Override
    public boolean eliminarPartido(Integer codigoPartido) throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "=== eliminarPartido({0}) ===", codigoPartido);
        boolean ok = getFederacionCrudClient().eliminarPartido(codigoPartido);
        if (!ok) throw new PartidoNoEncontradoException("Partido no encontrado: " + codigoPartido);
        return ok;
    }

    // ========== ESTADIOS CRUD ==========

    @Override
    public List<Estadio> consultarEstadios() {
        LOGGER.info("=== consultarEstadios() ===");
        return getFederacionCrudClient().consultarEstadios();
    }

    @Override
    public Estadio consultarEstadio(Integer idEstadio) {
        LOGGER.log(Level.INFO, "=== consultarEstadio({0}) ===", idEstadio);
        return getFederacionCrudClient().consultarEstadio(idEstadio);
    }

    @Override
    public Estadio insertarEstadio(Estadio estadio) {
        LOGGER.info("=== insertarEstadio() ===");
        return getFederacionCrudClient().insertarEstadio(estadio);
    }

    @Override
    public boolean actualizarEstadio(Estadio estadio) {
        LOGGER.log(Level.INFO, "=== actualizarEstadio({0}) ===", estadio.getIdEstadio());
        return getFederacionCrudClient().actualizarEstadio(estadio);
    }

    @Override
    public boolean eliminarEstadio(Integer idEstadio) {
        LOGGER.log(Level.INFO, "=== eliminarEstadio({0}) ===", idEstadio);
        return getFederacionCrudClient().eliminarEstadio(idEstadio);
    }

    // ========== LOCALIDADES POR ESTADIO CRUD ==========

    @Override
    public List<Localidad> consultarLocalidadesPorEstadio(Integer idEstadio) {
        LOGGER.log(Level.INFO, "=== consultarLocalidadesPorEstadio({0}) ===", idEstadio);
        return getFederacionCrudClient().consultarLocalidadesPorEstadio(idEstadio);
    }

    @Override
    public Localidad insertarLocalidad(Localidad localidad) {
        LOGGER.info("=== insertarLocalidad() ===");
        return getFederacionCrudClient().insertarLocalidad(localidad);
    }

    @Override
    public boolean actualizarLocalidad(Localidad localidad) {
        LOGGER.log(Level.INFO, "=== actualizarLocalidad({0}) ===", localidad.getIdLocalidad());
        return getFederacionCrudClient().actualizarLocalidad(localidad);
    }

    @Override
    public boolean eliminarLocalidad(Integer idLocalidad) {
        LOGGER.log(Level.INFO, "=== eliminarLocalidad({0}) ===", idLocalidad);
        return getFederacionCrudClient().eliminarLocalidad(idLocalidad);
    }

    // ========== ASIENTOS ==========

    @Override
    public List<Asiento> consultarAsientosPorLocalidad(Integer idLocalidad) {
        LOGGER.log(Level.INFO, "=== consultarAsientosPorLocalidad({0}) ===", idLocalidad);
        return getFederacionCrudClient().consultarAsientosPorLocalidad(idLocalidad);
    }

    @Override
    public Asiento insertarAsiento(Asiento asiento) {
        LOGGER.info("=== insertarAsiento() ===");
        return getFederacionCrudClient().insertarAsiento(asiento);
    }

    @Override
    public boolean eliminarAsiento(Integer idAsiento) {
        LOGGER.log(Level.INFO, "=== eliminarAsiento({0}) ===", idAsiento);
        return getFederacionCrudClient().eliminarAsiento(idAsiento);
    }

    @Override
    public List<String> consultarAsientosOcupados(Integer codigoPartido, String codigoLocalidad) {
        LOGGER.log(Level.INFO, "=== consultarAsientosOcupados({0}, {1}) ===",
            new Object[]{codigoPartido, codigoLocalidad});
        return detalleCompraDAO.consultarAsientosOcupados(codigoPartido, codigoLocalidad);
    }

    // ========== USUARIOS CRUD ==========

    @Override
    public List<Usuario> consultarUsuarios() {
        LOGGER.info("=== consultarUsuarios() ===");
        return getFederacionCrudClient().consultarUsuarios();
    }

    @Override
    public Usuario consultarUsuario(Integer idUsuario) {
        LOGGER.log(Level.INFO, "=== consultarUsuario({0}) ===", idUsuario);
        return getFederacionCrudClient().consultarUsuario(idUsuario);
    }

    @Override
    public Usuario insertarUsuario(Usuario usuario) {
        LOGGER.info("=== insertarUsuario() ===");
        return getFederacionCrudClient().insertarUsuario(usuario);
    }

    @Override
    public boolean actualizarUsuario(Usuario usuario) {
        LOGGER.log(Level.INFO, "=== actualizarUsuario({0}) ===", usuario.getIdUsuario());
        return getFederacionCrudClient().actualizarUsuario(usuario);
    }

    @Override
    public boolean eliminarUsuario(Integer idUsuario) {
        LOGGER.log(Level.INFO, "=== eliminarUsuario({0}) ===", idUsuario);
        return getFederacionCrudClient().eliminarUsuario(idUsuario);
    }

    // ========== PRIVADOS ==========

    private PartidoFutbol buscarEnCache(Integer codigoPartido) {
        if (cachePartidos != null) {
            return cachePartidos.stream()
                .filter(p -> p.getCodigo().equals(codigoPartido))
                .findFirst()
                .orElse(null);
        }
        return null;
    }

    private void validarCompraRequest(CompraRequest request) throws CompraException {
        if (request == null) throw new CompraException("La solicitud de compra no puede ser nula");
        if (request.getCodigoPartido() == null || request.getCodigoPartido() <= 0)
            throw new CompraException("Código de partido inválido");
        if (request.getDetalles() == null || request.getDetalles().isEmpty())
            throw new CompraException("Debe incluir al menos un detalle de compra");
        for (CompraRequest.DetalleCompraRequest detalle : request.getDetalles()) {
            if (detalle.getCodigoLocalidad() == null || detalle.getCodigoLocalidad().trim().isEmpty())
                throw new CompraException("Código de localidad inválido");
            if (detalle.getCantidad() == null || detalle.getCantidad() <= 0)
                throw new CompraException("La cantidad debe ser mayor a 0");
        }
        // Validar crédito directo
        String opcionPago = request.getOpcionPago();
        if (opcionPago != null && !opcionPago.isEmpty()
            && !"efectivo".equals(opcionPago) && !"credito".equals(opcionPago)) {
            throw new CompraException("Opción de pago inválida: " + opcionPago);
        }
        if ("credito".equals(opcionPago)) {
            if (request.getEdad() == null || request.getEdad() <= 14) {
                throw new CompraException("Para crédito directo debe ser mayor a 14 años");
            }
            if (request.getPlazo() == null || request.getPlazo() < 3 || request.getPlazo() > 18) {
                throw new CompraException("El plazo debe ser entre 3 y 18 meses");
            }
        }
    }
}
