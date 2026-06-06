package com.monster.servicio;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.excepcion.LocalidadNoDisponibleException;
import com.monster.excepcion.PartidoNoEncontradoException;
import com.monster.excepcion.SinDisponibilidadException;
import com.monster.modelo.LocalidadPartido;
import com.monster.modelo.PartidoFutbol;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import java.util.List;

@WebService(
    targetNamespace = "http://servicio.monster.com/",
    name = "FederacionService"
)
public interface FederacionService {
    
    @WebMethod(operationName = "consultarPartidosDisponibles")
    @WebResult(name = "partido")
    List<PartidoFutbol> consultarPartidosDisponibles();
    
    @WebMethod(operationName = "consultarLocalidades")
    @WebResult(name = "localidad")
    List<LocalidadPartido> consultarLocalidades(
        @WebParam(name = "codigoPartido") Integer codigoPartido)
        throws PartidoNoEncontradoException;
    
    @WebMethod(operationName = "decrementarDisponibilidad")
    @WebResult(name = "resultado")
    boolean decrementarDisponibilidad(
        @WebParam(name = "codigoPartido") Integer codigoPartido,
        @WebParam(name = "codigoLocalidad") String codigoLocalidad,
        @WebParam(name = "cantidad") int cantidad)
        throws PartidoNoEncontradoException, 
               LocalidadNoDisponibleException, 
               SinDisponibilidadException;
}