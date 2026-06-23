package com.monster.servicio;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.modelo.*;
import com.ticketpremium.cliente.servicio.TicketPremiumService;
import com.ticketpremium.cliente.servicio.TicketPremiumService_Service;
import jakarta.xml.ws.BindingProvider;
import java.math.BigDecimal;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Cliente SOAP para consumir el Web Service de TicketPremium.
 * Utiliza las clases generadas por wsimport desde el WSDL de TicketPremiumWS.
 */
public class TicketPremiumServiceClient {
    
    private static final Logger LOGGER = Logger.getLogger(TicketPremiumServiceClient.class.getName());
    
    private static final String WSDL_URL = 
        "http://localhost:8080/TicketPremiumWS/TicketPremiumService?wsdl";
    
    private static final String ENDPOINT = 
        "http://localhost:8080/TicketPremiumWS/TicketPremiumService";
    
    private TicketPremiumService ticketPremiumService;
    private boolean inicializado = false;
    private Exception errorInicializacion;
    
    public TicketPremiumServiceClient() {
    }
    
    private TicketPremiumService getService() {
        if (!inicializado) {
            try {
                URL wsdlURL = new URL(WSDL_URL);
                TicketPremiumService_Service service = new TicketPremiumService_Service(wsdlURL);
                ticketPremiumService = service.getTicketPremiumServicePort();
                
                BindingProvider bp = (BindingProvider) ticketPremiumService;
                bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, ENDPOINT);
                bp.getRequestContext().put("com.sun.xml.ws.connect.timeout", 10000);
                bp.getRequestContext().put("com.sun.xml.ws.request.timeout", 15000);
                
                inicializado = true;
                System.out.println("✓ Conectado al servicio TicketPremium");
            } catch (Exception e) {
                errorInicializacion = e;
                inicializado = true;
                LOGGER.log(Level.SEVERE, "Error al conectar con TicketPremium", e);
            }
        }
        if (errorInicializacion != null) {
            throw new RuntimeException("Error de conexión con TicketPremiumWS: " + errorInicializacion.getMessage(), errorInicializacion);
        }
        return ticketPremiumService;
    }
    
    /**
     * Consulta partidos disponibles
     */
    public List<PartidoFutbol> consultarPartidosDisponibles() {
        System.out.println("\nSolicitando partidos disponibles...");
        
        List<PartidoFutbol> partidosModelo = new ArrayList<>();
        
        try {
            List<com.ticketpremium.cliente.servicio.PartidoFutbol> partidosWS = 
                getService().consultarPartidosDisponibles();
            
            if (partidosWS != null) {
                for (com.ticketpremium.cliente.servicio.PartidoFutbol pWS : partidosWS) {
                    PartidoFutbol p = convertirPartido(pWS);
                    partidosModelo.add(p);
                }
            }
            
            System.out.println("✓ Partidos obtenidos: " + partidosModelo.size());
            
        } catch (Exception e) {
            System.err.println("✗ Error al consultar partidos: " + e.getMessage());
            LOGGER.log(Level.SEVERE, "Error", e);
        }
        
        return partidosModelo;
    }
    
    /**
     * Consulta localidades de un partido
     */
    public List<LocalidadPartido> consultarLocalidades(Integer codigoPartido) {
        System.out.println("\nSolicitando localidades para partido #" + codigoPartido + "...");
        
        List<LocalidadPartido> localidadesModelo = new ArrayList<>();
        
        try {
            List<com.ticketpremium.cliente.servicio.LocalidadPartido> localidadesWS = 
                getService().consultarLocalidades(codigoPartido);
            
            if (localidadesWS != null) {
                for (com.ticketpremium.cliente.servicio.LocalidadPartido lWS : localidadesWS) {
                    LocalidadPartido l = new LocalidadPartido();
                    l.setCodigoLocalidad(lWS.getCodigoLocalidad());
                    l.setIdLocalidad(lWS.getIdLocalidad());
                    l.setDisponibilidad(lWS.getDisponibilidad());
                    l.setPrecio(lWS.getPrecio());
                    localidadesModelo.add(l);
                }
            }
            
            System.out.println("✓ Localidades obtenidas: " + localidadesModelo.size());
            
        } catch (Exception e) {
            System.err.println("✗ Error al consultar localidades: " + e.getMessage());
        }
        
        return localidadesModelo;
    }
    
    /**
     * Consulta asientos de una localidad
     */
    public List<Asiento> consultarAsientosPorLocalidad(Integer idLocalidad) {
        System.out.println("\nSolicitando asientos para localidad #" + idLocalidad + "...");
        List<Asiento> asientosModelo = new ArrayList<>();
        try {
            List<com.ticketpremium.cliente.servicio.Asiento> asientosWS =
                getService().consultarAsientosPorLocalidad(idLocalidad);
            if (asientosWS != null) {
                for (com.ticketpremium.cliente.servicio.Asiento aWS : asientosWS) {
                    Asiento a = new Asiento();
                    a.setIdAsiento(aWS.getIdAsiento());
                    a.setNumero(aWS.getNumero());
                    asientosModelo.add(a);
                }
            }
        } catch (Exception e) {
            System.err.println("✗ Error al consultar asientos: " + e.getMessage());
        }
        return asientosModelo;
    }

    /**
     * Realiza una compra de boletos
     */
    public Factura comprarBoletos(CompraRequest compraRequest) {
        System.out.println("\nProcesando compra...");
        
        // Convertir al request del WS
        com.ticketpremium.cliente.servicio.CompraRequest requestWS = 
            new com.ticketpremium.cliente.servicio.CompraRequest();
        requestWS.setCodigoPartido(compraRequest.getCodigoPartido());
        requestWS.setNombre(compraRequest.getNombre());
        requestWS.setTelefono(compraRequest.getTelefono());
        requestWS.setCedula(compraRequest.getCedula());
        requestWS.setOpcionPago(compraRequest.getOpcionPago());
        requestWS.setPlazo(compraRequest.getPlazo());
        if ("credito".equals(compraRequest.getOpcionPago())) {
            requestWS.setEdad(compraRequest.getEdad());
        }
        
        // Convertir detalles
        for (CompraRequest.DetalleCompra detalle : compraRequest.getDetalles()) {
            com.ticketpremium.cliente.servicio.DetalleCompraRequest detalleWS = 
                new com.ticketpremium.cliente.servicio.DetalleCompraRequest();
            detalleWS.setCodigoLocalidad(detalle.getCodigoLocalidad());
            detalleWS.setCantidad(detalle.getCantidad());
            detalleWS.setAsientos(detalle.getAsientoNumero());
            requestWS.getDetalles().add(detalleWS);
        }
        
        // Llamar al WS
        com.ticketpremium.cliente.servicio.Factura facturaWS;
        try {
            facturaWS = getService().comprarBoletos(requestWS);
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar la compra: " + e.getMessage(), e);
        }
        
        // Convertir factura
        Factura factura = new Factura();
        factura.setNumeroFactura(facturaWS.getNumeroFactura());
        factura.setFechaEmision(facturaWS.getFechaEmision());
        factura.setPartido(facturaWS.getPartido());
        factura.setSubtotal(facturaWS.getSubtotal());
        factura.setIva(facturaWS.getIva());
        factura.setTotal(facturaWS.getTotal());
        factura.setOpcionPago(facturaWS.getOpcionPago());
        factura.setPlazo(facturaWS.getPlazo());
        
        // Convertir tabla de amortización
        if (facturaWS.getTablaAmortizacion() != null) {
            List<Amortizacion> amortizaciones = new ArrayList<>();
            for (com.ticketpremium.cliente.servicio.Amortizacion aWS : facturaWS.getTablaAmortizacion()) {
                Amortizacion a = new Amortizacion();
                a.setNumeroCuota(aWS.getNumeroCuota());
                a.setFechaPago(aWS.getFechaPago());
                a.setValorCuota(aWS.getValorCuota());
                a.setInteres(aWS.getInteres());
                a.setCapital(aWS.getCapital());
                a.setSaldo(aWS.getSaldo());
                amortizaciones.add(a);
            }
            factura.setTablaAmortizacion(amortizaciones);
        }
        
        // Convertir detalles de factura
        List<Factura.DetalleFactura> detalles = new ArrayList<>();
        for (com.ticketpremium.cliente.servicio.DetalleFactura dfWS : 
             facturaWS.getDetallesFactura()) {
            Factura.DetalleFactura df = new Factura.DetalleFactura();
            df.setLocalidad(dfWS.getLocalidad());
            df.setCantidad(dfWS.getCantidad());
            df.setPrecioUnitario(dfWS.getPrecioUnitario());
            df.setSubtotal(dfWS.getSubtotal());
            detalles.add(df);
        }
        factura.setDetallesFactura(detalles);
        
        System.out.println("✓ Compra exitosa!");
        return factura;
    }
    
    /**
     * Genera reporte de ventas
     */
    public List<String> consultarAsientosOcupados(Integer codigoPartido, String codigoLocalidad) {
        try {
            return getService().consultarAsientosOcupados(codigoPartido, codigoLocalidad);
        } catch (Exception e) {
            System.out.println("Error al consultar asientos ocupados: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public ReporteVentas generarReporteVentas(Integer codigoPartido) {
        System.out.println("\nGenerando reporte de ventas...");
        
        try {
            com.ticketpremium.cliente.servicio.ReporteVentas reporteWS = 
                getService().generarReporteVentas(codigoPartido);
            
            ReporteVentas reporte = new ReporteVentas();
            reporte.setPartido(reporteWS.getPartido());
            reporte.setFecha(reporteWS.getFecha());
            reporte.setTotalVendidos(reporteWS.getTotalVendidos());
            reporte.setTotalRecaudado(reporteWS.getTotalRecaudado());
            
            // Convertir resumen
            List<ReporteVentas.ResumenLocalidad> resumen = new ArrayList<>();
            for (com.ticketpremium.cliente.servicio.ResumenLocalidad rlWS : 
                 reporteWS.getResumenLocalidades()) {
                ReporteVentas.ResumenLocalidad rl = new ReporteVentas.ResumenLocalidad();
                rl.setLocalidad(rlWS.getLocalidad());
                rl.setVendidos(rlWS.getVendidos());
                rl.setTotalRecaudado(rlWS.getTotalRecaudado());
                resumen.add(rl);
            }
            reporte.setResumenLocalidades(resumen);
            
            // Convertir detalle de ventas
            List<ReporteVentas.DetalleVenta> detalle = new ArrayList<>();
            for (com.ticketpremium.cliente.servicio.DetalleVenta dvWS : 
                 reporteWS.getDetalleVentas()) {
                ReporteVentas.DetalleVenta dv = new ReporteVentas.DetalleVenta();
                dv.setNombre(dvWS.getNombre());
                dv.setTelefono(dvWS.getTelefono());
                dv.setCedula(dvWS.getCedula());
                dv.setLocalidad(dvWS.getLocalidad());
                dv.setCantidad(dvWS.getCantidad());
                dv.setAsientos(dvWS.getAsientos());
                dv.setSubtotal(dvWS.getSubtotal());
                detalle.add(dv);
            }
            reporte.setDetalleVentas(detalle);
            
            System.out.println("✓ Reporte generado");
            return reporte;
            
        } catch (Exception e) {
            System.err.println("✗ Error al generar reporte: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Convierte PartidoFutbol del WS al modelo local
     */
    private PartidoFutbol convertirPartido(com.ticketpremium.cliente.servicio.PartidoFutbol pWS) {
        PartidoFutbol p = new PartidoFutbol();
        p.setCodigo(pWS.getCodigo());
        p.setEquipoLocal(pWS.getEquipoLocal());
        p.setEquipoVisitante(pWS.getEquipoVisitante());
        p.setFechaStr(pWS.getFechaFormateada());
        p.setLugar(pWS.getLugar());
        return p;
    }
}