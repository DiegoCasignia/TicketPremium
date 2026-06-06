package com.monster.servicio;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.dao.LocalidadDAO;
import com.monster.dao.PartidoDAO;
import com.monster.excepcion.LocalidadNoDisponibleException;
import com.monster.excepcion.PartidoNoEncontradoException;
import com.monster.excepcion.SinDisponibilidadException;
import com.monster.modelo.LocalidadPartido;
import com.monster.modelo.PartidoFutbol;
import jakarta.jws.WebService;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebService(
    endpointInterface = "com.monster.servicio.FederacionService",
    targetNamespace = "http://servicio.monster.com/",
    serviceName = "FederacionService",
    portName = "FederacionServicePort"
)
public class FederacionServiceImpl implements FederacionService {
    
    private static final Logger LOGGER = Logger.getLogger(FederacionServiceImpl.class.getName());
    
    private final PartidoDAO partidoDAO;
    private final LocalidadDAO localidadDAO;
    
    public FederacionServiceImpl() {
        this.partidoDAO = new PartidoDAO();
        this.localidadDAO = new LocalidadDAO();
        LOGGER.info("Servicio FederacionServiceImpl inicializado");
    }
    
    @Override
    public List<PartidoFutbol> consultarPartidosDisponibles() {
        LOGGER.info("WS: consultarPartidosDisponibles() - INICIO");
        
        try {
            List<PartidoFutbol> partidos = partidoDAO.consultarPartidosDisponibles();
            
            // Cargar localidades disponibles para cada partido
            for (PartidoFutbol partido : partidos) {
                List<LocalidadPartido> localidades = 
                    localidadDAO.consultarLocalidadesDisponibles(partido.getCodigo());
                partido.setLocalidades(localidades);
            }
            
            LOGGER.log(Level.INFO, "WS: consultarPartidosDisponibles() - Partidos encontrados: {0}", 
                partidos.size());
            return partidos;
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarPartidosDisponibles()", e);
            throw new RuntimeException("Error al consultar partidos disponibles", e);
        }
    }
    
    @Override
    public List<LocalidadPartido> consultarLocalidades(Integer codigoPartido) 
            throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "WS: consultarLocalidades({0}) - INICIO", codigoPartido);
        
        // Validar parámetro
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException(
                "El código de partido no es válido: " + codigoPartido);
        }
        
        // Verificar que el partido existe
        PartidoFutbol partido = partidoDAO.buscarPorCodigo(codigoPartido);
        if (partido == null) {
            throw new PartidoNoEncontradoException(
                "No se encontró el partido con código: " + codigoPartido);
        }
        
        // Obtener localidades disponibles
        List<LocalidadPartido> localidades = 
            localidadDAO.consultarLocalidadesDisponibles(codigoPartido);
        
        LOGGER.log(Level.INFO, 
            "WS: consultarLocalidades({0}) - Localidades encontradas: {1}", 
            new Object[]{codigoPartido, localidades.size()});
        
        return localidades;
    }
    
    @Override
    public boolean decrementarDisponibilidad(Integer codigoPartido, 
                                             String codigoLocalidad, 
                                             int cantidad) 
            throws PartidoNoEncontradoException, 
                   LocalidadNoDisponibleException, 
                   SinDisponibilidadException {
        
        LOGGER.log(Level.INFO, 
            "WS: decrementarDisponibilidad(partido={0}, localidad={1}, cantidad={2}) - INICIO",
            new Object[]{codigoPartido, codigoLocalidad, cantidad});
        
        // Validar parámetros
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException(
                "El código de partido no es válido: " + codigoPartido);
        }
        
        if (codigoLocalidad == null || codigoLocalidad.trim().isEmpty()) {
            throw new LocalidadNoDisponibleException(
                "El código de localidad no puede estar vacío");
        }
        
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        
        // Verificar que el partido existe
        PartidoFutbol partido = partidoDAO.buscarPorCodigo(codigoPartido);
        if (partido == null) {
            throw new PartidoNoEncontradoException(
                "No se encontró el partido con código: " + codigoPartido);
        }
        
        // Obtener localidades y verificar disponibilidad
        List<LocalidadPartido> localidades = 
            localidadDAO.consultarLocalidadesDisponibles(codigoPartido);
        
        LocalidadPartido localidadSeleccionada = localidades.stream()
            .filter(l -> l.getCodigoLocalidad().equals(codigoLocalidad))
            .findFirst()
            .orElse(null);
        
        if (localidadSeleccionada == null) {
            throw new LocalidadNoDisponibleException(
                "La localidad '" + codigoLocalidad + "' no está disponible " +
                "para el partido " + codigoPartido);
        }
        
        if (localidadSeleccionada.getDisponibilidad() < cantidad) {
            throw new SinDisponibilidadException(
                "No hay suficientes boletos disponibles. " +
                "Solicitados: " + cantidad + 
                ", Disponibles: " + localidadSeleccionada.getDisponibilidad());
        }
        
        // Decrementar disponibilidad
        boolean resultado = localidadDAO.decrementarDisponibilidad(
            codigoPartido, codigoLocalidad, cantidad);
        
        LOGGER.log(Level.INFO, 
            "WS: decrementarDisponibilidad() - Resultado: {0}", resultado);
        
        return resultado;
    }
}