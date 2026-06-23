package com.monster.servicio;

import com.monster.modelo.*;
import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Cliente SOAP refactorizado con ksoap2 para consumir TicketPremiumWS.
 * Elimina la dependencia de JAX-WS/JAXB.
 */
public class TicketPremiumServiceClient {

    private static final Logger LOGGER = Logger.getLogger(TicketPremiumServiceClient.class.getName());

    // ⚠️ CAMBIA localhost por la IP real de tu servidor Payara
    private static final String NAMESPACE = "http://servicio.monster.com/";
    private static final String URL = "http://192.168.137.1:8080/TicketPremiumWS/TicketPremiumService";
    private static final int TIMEOUT = 15000;

    public TicketPremiumServiceClient() {
        System.out.println("✓ Cliente TicketPremium inicializado con ksoap2");
    }

    // ==================== MÉTODOS DEL SERVICIO ====================

    /**
     * Consulta partidos disponibles
     */
    public List<PartidoFutbol> consultarPartidosDisponibles() {
        System.out.println("\nSolicitando partidos disponibles...");
        List<PartidoFutbol> partidos = new ArrayList<>();

        try {
            SoapObject request = new SoapObject(NAMESPACE, "consultarPartidosDisponibles");
            SoapSerializationEnvelope envelope = createEnvelope(request);
            
            HttpTransportSE transport = new HttpTransportSE(URL, TIMEOUT);
            transport.call(NAMESPACE + "consultarPartidosDisponibles", envelope);
            
            Object response = envelope.getResponse();
            List<SoapObject> responseItems = unwrapResponse(response);
            
            for (SoapObject pWS : responseItems) {
                PartidoFutbol p = new PartidoFutbol();
                p.setCodigo(parseInt(pWS, "codigo", "codigoPartido"));
                p.setEquipoLocal(parseString(pWS, "equipoLocal"));
                p.setEquipoVisitante(parseString(pWS, "equipoVisitante"));
                p.setFechaStr(parseString(pWS, "fechaFormateada"));
                p.setLugar(parseString(pWS, "lugar"));
                partidos.add(p);
            }

            System.out.println("✓ Partidos obtenidos: " + partidos.size());

        } catch (Exception e) {
            System.err.println("✗ Error al consultar partidos: " + e.getMessage());
            LOGGER.log(Level.SEVERE, "Error", e);
            throw new RuntimeException(e.getMessage(), e);
        }

        return partidos;
    }

    /**
     * Consulta localidades de un partido
     */
    public List<LocalidadPartido> consultarLocalidades(Integer codigoPartido) {
        System.out.println("\nSolicitando localidades para partido #" + codigoPartido + "...");
        List<LocalidadPartido> localidades = new ArrayList<>();

        try {
            SoapObject request = new SoapObject(NAMESPACE, "consultarLocalidades");
            request.addProperty("codigoPartido", codigoPartido);
            
            SoapSerializationEnvelope envelope = createEnvelope(request);
            HttpTransportSE transport = new HttpTransportSE(URL, TIMEOUT);
            transport.call(NAMESPACE + "consultarLocalidades", envelope);
            
            Object response = envelope.getResponse();
            List<SoapObject> responseItems = unwrapResponse(response);

            for (SoapObject lWS : responseItems) {
                LocalidadPartido l = new LocalidadPartido();
                l.setCodigoLocalidad(parseString(lWS, "codigoLocalidad"));
                l.setDisponibilidad(parseInt(lWS, "disponibilidad"));
                l.setPrecio(parseBigDecimal(lWS, "precio"));
                localidades.add(l);
            }

            System.out.println("✓ Localidades obtenidas: " + localidades.size());

        } catch (Exception e) {
            System.err.println("✗ Error al consultar localidades: " + e.getMessage());
        }

        return localidades;
    }

    /**
     * Realiza una compra de boletos
     */
    public Factura comprarBoletos(CompraRequest compraRequest) {
        System.out.println("\nProcesando compra...");

        try {
            SoapObject request = new SoapObject(NAMESPACE, "comprarBoletos");
            SoapObject compraReq = new SoapObject(NAMESPACE, "compraRequest");
            compraReq.addProperty("codigoPartido", compraRequest.getCodigoPartido());

            for (CompraRequest.DetalleCompra detalle : compraRequest.getDetalles()) {
                SoapObject detalleWS = new SoapObject(NAMESPACE, "detalleCompraRequest");
                detalleWS.addProperty("codigoLocalidad", detalle.getCodigoLocalidad());
                detalleWS.addProperty("cantidad", detalle.getCantidad());
                compraReq.addSoapObject(detalleWS);
            }
            request.addSoapObject(compraReq);

            SoapSerializationEnvelope envelope = createEnvelope(request);
            HttpTransportSE transport = new HttpTransportSE(URL, TIMEOUT);
            transport.call(NAMESPACE + "comprarBoletos", envelope);

            Object response = envelope.getResponse();
            if (!(response instanceof SoapObject)) {
                throw new RuntimeException("Respuesta de compra inesperada: " + response);
            }

            Factura factura = parseFactura((SoapObject) response);
            System.out.println("✓ Compra exitosa!");
            return factura;

        } catch (Exception e) {
            System.err.println("✗ Error en la compra: " + e.getMessage());
            LOGGER.log(Level.SEVERE, "Error en comprarBoletos", e);
            return null;
        }
    }

    /**
     * Genera reporte de ventas
     */
    public ReporteVentas generarReporteVentas(Integer codigoPartido) {
        System.out.println("\nGenerando reporte de ventas...");

        try {
            SoapObject request = new SoapObject(NAMESPACE, "generarReporteVentas");
            request.addProperty("codigoPartido", codigoPartido);

            SoapSerializationEnvelope envelope = createEnvelope(request);
            HttpTransportSE transport = new HttpTransportSE(URL, TIMEOUT);
            transport.call(NAMESPACE + "generarReporteVentas", envelope);

            Object response = envelope.getResponse();
            if (!(response instanceof SoapObject)) {
                throw new RuntimeException("Respuesta de reporte inesperada: " + response);
            }

            SoapObject soapResponse = (SoapObject) response;
            ReporteVentas reporte = new ReporteVentas();
            reporte.setPartido(parseString(soapResponse, "partido"));
            reporte.setFecha(parseString(soapResponse, "fecha"));
            reporte.setTotalVendidos(parseInt(soapResponse, "totalVendidos"));
            reporte.setTotalRecaudado(parseBigDecimal(soapResponse, "totalRecaudado"));

            List<ReporteVentas.ResumenLocalidad> resumen = new ArrayList<>();
            List<SoapObject> resumenItems = parseSoapObjectCollection(soapResponse, "resumenLocalidades");
            for (SoapObject rlWS : resumenItems) {
                ReporteVentas.ResumenLocalidad rl = new ReporteVentas.ResumenLocalidad();
                rl.setLocalidad(parseString(rlWS, "localidad"));
                rl.setVendidos(parseInt(rlWS, "vendidos"));
                rl.setTotalRecaudado(parseBigDecimal(rlWS, "totalRecaudado"));
                resumen.add(rl);
            }
            reporte.setResumenLocalidades(resumen);

            List<ReporteVentas.DetalleVenta> detalleVentas = new ArrayList<>();
            List<SoapObject> detalleItems = parseSoapObjectCollection(soapResponse, "detalleVentas");
            for (SoapObject dvWS : detalleItems) {
                ReporteVentas.DetalleVenta dv = new ReporteVentas.DetalleVenta();
                dv.setNombre(parseString(dvWS, "nombre"));
                dv.setTelefono(parseString(dvWS, "telefono"));
                dv.setCedula(parseString(dvWS, "cedula"));
                dv.setLocalidad(parseString(dvWS, "localidad"));
                dv.setCantidad(parseInt(dvWS, "cantidad"));
                dv.setAsientos(parseString(dvWS, "asientos"));
                dv.setSubtotal(parseBigDecimal(dvWS, "subtotal"));
                detalleVentas.add(dv);
            }
            reporte.setDetalleVentas(detalleVentas);

            System.out.println("✓ Reporte generado");
            return reporte;

        } catch (Exception e) {
            System.err.println("✗ Error al generar reporte: " + e.getMessage());
            LOGGER.log(Level.SEVERE, "Error en generarReporteVentas", e);
            return null;
        }
    }

    private Factura parseFactura(SoapObject facturaWS) {
        Factura factura = new Factura();
        factura.setNumeroFactura(parseString(facturaWS, "numeroFactura"));
        factura.setFechaEmision(parseString(facturaWS, "fechaEmision"));
        factura.setPartido(parseString(facturaWS, "partido"));
        factura.setSubtotal(parseBigDecimal(facturaWS, "subtotal"));
        factura.setIva(parseBigDecimal(facturaWS, "iva"));
        factura.setTotal(parseBigDecimal(facturaWS, "total"));

        List<Factura.DetalleFactura> detalles = new ArrayList<>();
        List<SoapObject> detalleItems = parseSoapObjectCollection(facturaWS, "detallesFactura");
        for (SoapObject dfWS : detalleItems) {
            Factura.DetalleFactura df = new Factura.DetalleFactura();
            df.setLocalidad(parseString(dfWS, "localidad"));
            df.setCantidad(parseInt(dfWS, "cantidad"));
            df.setPrecioUnitario(parseBigDecimal(dfWS, "precioUnitario"));
            df.setSubtotal(parseBigDecimal(dfWS, "subtotal"));
            detalles.add(df);
        }
        factura.setDetallesFactura(detalles);
        return factura;
    }

    private List<SoapObject> parseSoapObjectCollection(SoapObject source, String collectionName) {
        if (source == null || !source.hasProperty(collectionName)) {
            return Collections.emptyList();
        }

        Object property = source.getProperty(collectionName);
        if (property instanceof SoapObject) {
            SoapObject soapObject = (SoapObject) property;
            if (soapObject.getPropertyCount() == 0) {
                return Collections.emptyList();
            }

            boolean allChildrenSoapObjects = true;
            for (int i = 0; i < soapObject.getPropertyCount(); i++) {
                if (!(soapObject.getProperty(i) instanceof SoapObject)) {
                    allChildrenSoapObjects = false;
                    break;
                }
            }

            if (allChildrenSoapObjects) {
                List<SoapObject> items = new ArrayList<>();
                for (int i = 0; i < soapObject.getPropertyCount(); i++) {
                    items.add((SoapObject) soapObject.getProperty(i));
                }
                return items;
            }

            return Collections.singletonList(soapObject);
        }

        if (property instanceof java.util.Vector) {
            List<SoapObject> items = new ArrayList<>();
            for (Object item : (java.util.Vector<?>) property) {
                if (item instanceof SoapObject) {
                    items.add((SoapObject) item);
                }
            }
            return items;
        }

        return Collections.emptyList();
    }

    // ==================== MÉTODOS AUXILIARES ====================

    private SoapSerializationEnvelope createEnvelope(SoapObject request) {
        SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
        envelope.setOutputSoapObject(request);
        envelope.dotNet = false; // Cambiar a true si el servidor es .NET
        return envelope;
    }

    private List<SoapObject> unwrapResponse(Object response) {
        List<SoapObject> items = new ArrayList<>();
        if (response == null) {
            return items;
        }

        if (response instanceof SoapObject) {
            SoapObject soapResponse = (SoapObject) response;
            for (int i = 0; i < soapResponse.getPropertyCount(); i++) {
                Object property = soapResponse.getProperty(i);
                if (property instanceof SoapObject) {
                    items.add((SoapObject) property);
                }
            }
            return items;
        }

        if (response instanceof java.util.Vector) {
            java.util.Vector<?> vector = (java.util.Vector<?>) response;
            for (Object item : vector) {
                if (item instanceof SoapObject) {
                    items.add((SoapObject) item);
                }
            }
            return items;
        }

        throw new RuntimeException("Respuesta SOAP inesperada: " + response.getClass().getName());
    }

    private String parseString(SoapObject obj, String property) {
        try {
            return obj.getPropertyAsString(property);
        } catch (Exception e) {
            return "";
        }
    }

    private Integer parseInt(SoapObject obj, String property) {
        return parseInt(obj, property, property);
    }

    private Integer parseInt(SoapObject obj, String primaryProperty, String fallbackProperty) {
        try {
            String val = obj.getPropertyAsString(primaryProperty);
            if (val == null || val.isEmpty()) {
                val = obj.getPropertyAsString(fallbackProperty);
            }
            return val != null && !val.isEmpty() ? Integer.parseInt(val) : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    private BigDecimal parseBigDecimal(SoapObject obj, String property) {
        try {
            String val = obj.getPropertyAsString(property);
            return val != null && !val.isEmpty() ? new BigDecimal(val) : BigDecimal.ZERO;
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
}