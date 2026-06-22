package com.monster.servicio;

import com.monster.excepcion.LocalidadNoDisponibleException;
import com.monster.excepcion.PartidoNoEncontradoException;
import com.monster.excepcion.SinDisponibilidadException;
import com.monster.modelo.Asiento;
import com.monster.modelo.Estadio;
import com.monster.modelo.Localidad;
import com.monster.modelo.LocalidadPartido;
import com.monster.modelo.PartidoFutbol;
import com.monster.modelo.Usuario;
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

    // ========== PARTIDOS ==========
    @WebMethod(operationName = "consultarPartidosDisponibles")
    @WebResult(name = "partido")
    List<PartidoFutbol> consultarPartidosDisponibles();

    @WebMethod(operationName = "consultarTodosLosPartidos")
    @WebResult(name = "partido")
    List<PartidoFutbol> consultarTodosLosPartidos();

    @WebMethod(operationName = "consultarPartido")
    @WebResult(name = "partido")
    PartidoFutbol consultarPartido(
        @WebParam(name = "codigoPartido") Integer codigoPartido)
        throws PartidoNoEncontradoException;

    @WebMethod(operationName = "insertarPartido")
    @WebResult(name = "partido")
    PartidoFutbol insertarPartido(
        @WebParam(name = "partido") PartidoFutbol partido);

    @WebMethod(operationName = "actualizarPartido")
    @WebResult(name = "resultado")
    boolean actualizarPartido(
        @WebParam(name = "partido") PartidoFutbol partido)
        throws PartidoNoEncontradoException;

    @WebMethod(operationName = "eliminarPartido")
    @WebResult(name = "resultado")
    boolean eliminarPartido(
        @WebParam(name = "codigoPartido") Integer codigoPartido)
        throws PartidoNoEncontradoException;

    // ========== LOCALIDADES POR PARTIDO ==========
    @WebMethod(operationName = "consultarLocalidades")
    @WebResult(name = "localidad")
    List<LocalidadPartido> consultarLocalidades(
        @WebParam(name = "codigoPartido") Integer codigoPartido)
        throws PartidoNoEncontradoException;

    @WebMethod(operationName = "insertarLocalidadPartido")
    @WebResult(name = "localidad")
    LocalidadPartido insertarLocalidadPartido(
        @WebParam(name = "localidad") LocalidadPartido localidad);

    @WebMethod(operationName = "actualizarLocalidadPartido")
    @WebResult(name = "resultado")
    boolean actualizarLocalidadPartido(
        @WebParam(name = "localidad") LocalidadPartido localidad);

    @WebMethod(operationName = "eliminarLocalidadPartido")
    @WebResult(name = "resultado")
    boolean eliminarLocalidadPartido(
        @WebParam(name = "codigoPartido") Integer codigoPartido,
        @WebParam(name = "codigoLocalidad") String codigoLocalidad);

    @WebMethod(operationName = "decrementarDisponibilidad")
    @WebResult(name = "resultado")
    boolean decrementarDisponibilidad(
        @WebParam(name = "codigoPartido") Integer codigoPartido,
        @WebParam(name = "codigoLocalidad") String codigoLocalidad,
        @WebParam(name = "cantidad") int cantidad)
        throws PartidoNoEncontradoException,
               LocalidadNoDisponibleException,
               SinDisponibilidadException;

    // ========== ESTADIOS ==========
    @WebMethod(operationName = "consultarEstadios")
    @WebResult(name = "estadio")
    List<Estadio> consultarEstadios();

    @WebMethod(operationName = "consultarEstadio")
    @WebResult(name = "estadio")
    Estadio consultarEstadio(
        @WebParam(name = "idEstadio") Integer idEstadio);

    @WebMethod(operationName = "insertarEstadio")
    @WebResult(name = "estadio")
    Estadio insertarEstadio(
        @WebParam(name = "estadio") Estadio estadio);

    @WebMethod(operationName = "actualizarEstadio")
    @WebResult(name = "resultado")
    boolean actualizarEstadio(
        @WebParam(name = "estadio") Estadio estadio);

    @WebMethod(operationName = "eliminarEstadio")
    @WebResult(name = "resultado")
    boolean eliminarEstadio(
        @WebParam(name = "idEstadio") Integer idEstadio);

    // ========== LOCALIDADES (SECCIONES POR ESTADIO) ==========
    @WebMethod(operationName = "consultarLocalidadesPorEstadio")
    @WebResult(name = "localidad")
    List<Localidad> consultarLocalidadesPorEstadio(
        @WebParam(name = "idEstadio") Integer idEstadio);

    @WebMethod(operationName = "insertarLocalidad")
    @WebResult(name = "localidad")
    Localidad insertarLocalidad(
        @WebParam(name = "localidad") Localidad localidad);

    @WebMethod(operationName = "actualizarLocalidad")
    @WebResult(name = "resultado")
    boolean actualizarLocalidad(
        @WebParam(name = "localidad") Localidad localidad);

    @WebMethod(operationName = "eliminarLocalidad")
    @WebResult(name = "resultado")
    boolean eliminarLocalidad(
        @WebParam(name = "idLocalidad") Integer idLocalidad);

    // ========== ASIENTOS ==========
    @WebMethod(operationName = "consultarAsientosPorLocalidad")
    @WebResult(name = "asiento")
    List<Asiento> consultarAsientosPorLocalidad(
        @WebParam(name = "idLocalidad") Integer idLocalidad);

    @WebMethod(operationName = "insertarAsiento")
    @WebResult(name = "asiento")
    Asiento insertarAsiento(
        @WebParam(name = "asiento") Asiento asiento);

    @WebMethod(operationName = "eliminarAsiento")
    @WebResult(name = "resultado")
    boolean eliminarAsiento(
        @WebParam(name = "idAsiento") Integer idAsiento);

    // ========== USUARIOS ==========
    @WebMethod(operationName = "consultarUsuarios")
    @WebResult(name = "usuario")
    List<Usuario> consultarUsuarios();

    @WebMethod(operationName = "consultarUsuario")
    @WebResult(name = "usuario")
    Usuario consultarUsuario(
        @WebParam(name = "idUsuario") Integer idUsuario);

    @WebMethod(operationName = "insertarUsuario")
    @WebResult(name = "usuario")
    Usuario insertarUsuario(
        @WebParam(name = "usuario") Usuario usuario);

    @WebMethod(operationName = "actualizarUsuario")
    @WebResult(name = "resultado")
    boolean actualizarUsuario(
        @WebParam(name = "usuario") Usuario usuario);

    @WebMethod(operationName = "eliminarUsuario")
    @WebResult(name = "resultado")
    boolean eliminarUsuario(
        @WebParam(name = "idUsuario") Integer idUsuario);
}
