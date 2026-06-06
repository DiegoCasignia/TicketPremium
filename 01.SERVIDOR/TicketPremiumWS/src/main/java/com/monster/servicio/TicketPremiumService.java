package com.monster.servicio;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.excepcion.CompraException;
import com.monster.excepcion.PartidoNoEncontradoException;
import com.monster.excepcion.SinDisponibilidadException;
import com.monster.modelo.CompraRequest;
import com.monster.modelo.Factura;
import com.monster.modelo.LocalidadPartido;
import com.monster.modelo.PartidoFutbol;
import com.monster.modelo.ReporteVentas;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import java.util.List;

@WebService(
    targetNamespace = "http://servicio.monster.com/",
    name = "TicketPremiumService"
)
public interface TicketPremiumService {
    
    /**
     * Consulta los partidos de fútbol disponibles.
     * Internamente consume el WS de Federación.
     */
    @WebMethod(operationName = "consultarPartidosDisponibles")
    @WebResult(name = "partido")
    List<PartidoFutbol> consultarPartidosDisponibles();
    
    /**
     * Consulta las localidades disponibles para un partido.
     * Solo retorna localidades con disponibilidad > 0.
     */
    @WebMethod(operationName = "consultarLocalidades")
    @WebResult(name = "localidad")
    List<LocalidadPartido> consultarLocalidades(
        @WebParam(name = "codigoPartido") Integer codigoPartido)
        throws PartidoNoEncontradoException;
    
    /**
     * Procesa la compra de boletos:
     * 1. Valida disponibilidad
     * 2. Decrementa disponibilidad en Federación
     * 3. Registra compra en BD propia
     * 4. Genera factura con IVA
     */
    @WebMethod(operationName = "comprarBoletos")
    @WebResult(name = "factura")
    Factura comprarBoletos(
        @WebParam(name = "compraRequest") CompraRequest compraRequest)
        throws PartidoNoEncontradoException, 
               SinDisponibilidadException, 
               CompraException;
    
    /**
     * Genera reporte de ventas resumido para un partido
     */
    @WebMethod(operationName = "generarReporteVentas")
    @WebResult(name = "reporteVentas")
    ReporteVentas generarReporteVentas(
        @WebParam(name = "codigoPartido") Integer codigoPartido)
        throws PartidoNoEncontradoException;
    
    /**
     * Consulta el historial de todas las compras realizadas
     */
    @WebMethod(operationName = "consultarHistorialCompras")
    @WebResult(name = "compra")
    List<com.monster.modelo.Compra> consultarHistorialCompras();
}
