package com.monster.servicio;

import com.monster.dao.AsientoDAO;
import com.monster.dao.EstadioDAO;
import com.monster.dao.LocalidadDAO;
import com.monster.dao.PartidoDAO;
import com.monster.dao.SeccionDAO;
import com.monster.dao.UsuarioDAO;
import com.monster.excepcion.LocalidadNoDisponibleException;
import com.monster.excepcion.PartidoNoEncontradoException;
import com.monster.excepcion.SinDisponibilidadException;
import com.monster.modelo.Asiento;
import com.monster.modelo.Estadio;
import com.monster.modelo.Localidad;
import com.monster.modelo.LocalidadPartido;
import com.monster.modelo.PartidoFutbol;
import com.monster.modelo.Usuario;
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
    private final EstadioDAO estadioDAO;
    private final SeccionDAO seccionDAO;
    private final AsientoDAO asientoDAO;
    private final UsuarioDAO usuarioDAO;

    public FederacionServiceImpl() {
        this.partidoDAO = new PartidoDAO();
        this.localidadDAO = new LocalidadDAO();
        this.estadioDAO = new EstadioDAO();
        this.seccionDAO = new SeccionDAO();
        this.asientoDAO = new AsientoDAO();
        this.usuarioDAO = new UsuarioDAO();
        LOGGER.info("Servicio FederacionServiceImpl inicializado con CRUD completo");
    }

    // ========== PARTIDOS ==========

    @Override
    public List<PartidoFutbol> consultarPartidosDisponibles() {
        LOGGER.info("WS: consultarPartidosDisponibles()");
        try {
            List<PartidoFutbol> partidos = partidoDAO.consultarPartidosDisponibles();
            for (PartidoFutbol partido : partidos) {
                partido.setLocalidades(localidadDAO.consultarLocalidadesDisponibles(partido.getCodigo()));
            }
            return partidos;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarPartidosDisponibles", e);
            throw new RuntimeException("Error al consultar partidos disponibles", e);
        }
    }

    @Override
    public List<PartidoFutbol> consultarTodosLosPartidos() {
        LOGGER.info("WS: consultarTodosLosPartidos()");
        try {
            List<PartidoFutbol> partidos = partidoDAO.consultarTodos();
            for (PartidoFutbol partido : partidos) {
                partido.setLocalidades(localidadDAO.consultarPorPartido(partido.getCodigo()));
            }
            return partidos;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarTodosLosPartidos", e);
            throw new RuntimeException("Error al consultar partidos", e);
        }
    }

    @Override
    public PartidoFutbol consultarPartido(Integer codigoPartido) throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "WS: consultarPartido({0})", codigoPartido);
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException("Código de partido inválido: " + codigoPartido);
        }
        PartidoFutbol partido = partidoDAO.buscarPorCodigo(codigoPartido);
        if (partido == null) {
            throw new PartidoNoEncontradoException("Partido no encontrado: " + codigoPartido);
        }
        partido.setLocalidades(localidadDAO.consultarPorPartido(codigoPartido));
        return partido;
    }

    @Override
    public PartidoFutbol insertarPartido(PartidoFutbol partido) {
        LOGGER.info("WS: insertarPartido()");
        return partidoDAO.insertar(partido);
    }

    @Override
    public boolean actualizarPartido(PartidoFutbol partido) throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "WS: actualizarPartido({0})", partido.getCodigo());
        if (partido.getCodigo() == null || partidoDAO.buscarPorCodigo(partido.getCodigo()) == null) {
            throw new PartidoNoEncontradoException("Partido no encontrado: " + partido.getCodigo());
        }
        return partidoDAO.actualizar(partido);
    }

    @Override
    public boolean eliminarPartido(Integer codigoPartido) throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "WS: eliminarPartido({0})", codigoPartido);
        if (codigoPartido == null || partidoDAO.buscarPorCodigo(codigoPartido) == null) {
            throw new PartidoNoEncontradoException("Partido no encontrado: " + codigoPartido);
        }
        return partidoDAO.eliminar(codigoPartido);
    }

    // ========== LOCALIDADES POR PARTIDO ==========

    @Override
    public List<LocalidadPartido> consultarLocalidades(Integer codigoPartido) throws PartidoNoEncontradoException {
        LOGGER.log(Level.INFO, "WS: consultarLocalidades({0})", codigoPartido);
        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException("Código de partido inválido: " + codigoPartido);
        }
        if (partidoDAO.buscarPorCodigo(codigoPartido) == null) {
            throw new PartidoNoEncontradoException("Partido no encontrado: " + codigoPartido);
        }
        return localidadDAO.consultarLocalidadesDisponibles(codigoPartido);
    }

    @Override
    public LocalidadPartido insertarLocalidadPartido(LocalidadPartido localidad) {
        LOGGER.info("WS: insertarLocalidadPartido()");
        return localidadDAO.insertar(localidad);
    }

    @Override
    public boolean actualizarLocalidadPartido(LocalidadPartido localidad) {
        LOGGER.info("WS: actualizarLocalidadPartido()");
        return localidadDAO.actualizar(localidad);
    }

    @Override
    public boolean eliminarLocalidadPartido(Integer codigoPartido, String codigoLocalidad) {
        LOGGER.log(Level.INFO, "WS: eliminarLocalidadPartido({0}, {1})",
            new Object[]{codigoPartido, codigoLocalidad});
        return localidadDAO.eliminar(codigoPartido, codigoLocalidad);
    }

    @Override
    public boolean decrementarDisponibilidad(Integer codigoPartido,
                                             String codigoLocalidad,
                                             int cantidad)
            throws PartidoNoEncontradoException,
                   LocalidadNoDisponibleException,
                   SinDisponibilidadException {
        LOGGER.log(Level.INFO, "WS: decrementarDisponibilidad(partido={0}, localidad={1}, cantidad={2})",
            new Object[]{codigoPartido, codigoLocalidad, cantidad});

        if (codigoPartido == null || codigoPartido <= 0) {
            throw new PartidoNoEncontradoException("Código de partido inválido: " + codigoPartido);
        }
        if (codigoLocalidad == null || codigoLocalidad.trim().isEmpty()) {
            throw new LocalidadNoDisponibleException("Código de localidad vacío");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        PartidoFutbol partido = partidoDAO.buscarPorCodigo(codigoPartido);
        if (partido == null) {
            throw new PartidoNoEncontradoException("Partido no encontrado: " + codigoPartido);
        }

        List<LocalidadPartido> localidades = localidadDAO.consultarLocalidadesDisponibles(codigoPartido);
        LocalidadPartido localidadSeleccionada = localidades.stream()
            .filter(l -> l.getCodigoLocalidad().equals(codigoLocalidad))
            .findFirst()
            .orElse(null);

        if (localidadSeleccionada == null) {
            throw new LocalidadNoDisponibleException(
                "Localidad '" + codigoLocalidad + "' no disponible para el partido " + codigoPartido);
        }
        if (localidadSeleccionada.getDisponibilidad() < cantidad) {
            throw new SinDisponibilidadException(
                "No hay suficientes boletos. Solicitados: " + cantidad +
                ", Disponibles: " + localidadSeleccionada.getDisponibilidad());
        }

        return localidadDAO.decrementarDisponibilidad(codigoPartido, codigoLocalidad, cantidad);
    }

    // ========== ESTADIOS ==========

    @Override
    public List<Estadio> consultarEstadios() {
        LOGGER.info("WS: consultarEstadios()");
        return estadioDAO.consultarTodos();
    }

    @Override
    public Estadio consultarEstadio(Integer idEstadio) {
        LOGGER.log(Level.INFO, "WS: consultarEstadio({0})", idEstadio);
        return estadioDAO.buscarPorId(idEstadio);
    }

    @Override
    public Estadio insertarEstadio(Estadio estadio) {
        LOGGER.info("WS: insertarEstadio()");
        return estadioDAO.insertar(estadio);
    }

    @Override
    public boolean actualizarEstadio(Estadio estadio) {
        LOGGER.log(Level.INFO, "WS: actualizarEstadio({0})", estadio.getIdEstadio());
        return estadioDAO.actualizar(estadio);
    }

    @Override
    public boolean eliminarEstadio(Integer idEstadio) {
        LOGGER.log(Level.INFO, "WS: eliminarEstadio({0})", idEstadio);
        return estadioDAO.eliminar(idEstadio);
    }

    // ========== LOCALIDADES (SECCIONES POR ESTADIO) ==========

    @Override
    public List<Localidad> consultarLocalidadesPorEstadio(Integer idEstadio) {
        LOGGER.log(Level.INFO, "WS: consultarLocalidadesPorEstadio({0})", idEstadio);
        return seccionDAO.consultarPorEstadio(idEstadio);
    }

    @Override
    public Localidad insertarLocalidad(Localidad localidad) {
        LOGGER.info("WS: insertarLocalidad()");
        return seccionDAO.insertar(localidad);
    }

    @Override
    public boolean actualizarLocalidad(Localidad localidad) {
        LOGGER.log(Level.INFO, "WS: actualizarLocalidad({0})", localidad.getIdLocalidad());
        return seccionDAO.actualizar(localidad);
    }

    @Override
    public boolean eliminarLocalidad(Integer idLocalidad) {
        LOGGER.log(Level.INFO, "WS: eliminarLocalidad({0})", idLocalidad);
        return seccionDAO.eliminar(idLocalidad);
    }

    // ========== ASIENTOS ==========

    @Override
    public List<Asiento> consultarAsientosPorLocalidad(Integer idLocalidad) {
        LOGGER.log(Level.INFO, "WS: consultarAsientosPorLocalidad({0})", idLocalidad);
        return asientoDAO.consultarPorLocalidad(idLocalidad);
    }

    @Override
    public Asiento insertarAsiento(Asiento asiento) {
        LOGGER.info("WS: insertarAsiento()");
        return asientoDAO.insertar(asiento);
    }

    @Override
    public boolean eliminarAsiento(Integer idAsiento) {
        LOGGER.log(Level.INFO, "WS: eliminarAsiento({0})", idAsiento);
        return asientoDAO.eliminar(idAsiento);
    }

    // ========== USUARIOS ==========

    @Override
    public List<Usuario> consultarUsuarios() {
        LOGGER.info("WS: consultarUsuarios()");
        return usuarioDAO.consultarTodos();
    }

    @Override
    public Usuario consultarUsuario(Integer idUsuario) {
        LOGGER.log(Level.INFO, "WS: consultarUsuario({0})", idUsuario);
        return usuarioDAO.buscarPorId(idUsuario);
    }

    @Override
    public Usuario insertarUsuario(Usuario usuario) {
        LOGGER.info("WS: insertarUsuario()");
        return usuarioDAO.insertar(usuario);
    }

    @Override
    public boolean actualizarUsuario(Usuario usuario) {
        LOGGER.log(Level.INFO, "WS: actualizarUsuario({0})", usuario.getIdUsuario());
        return usuarioDAO.actualizar(usuario);
    }

    @Override
    public boolean eliminarUsuario(Integer idUsuario) {
        LOGGER.log(Level.INFO, "WS: eliminarUsuario({0})", idUsuario);
        return usuarioDAO.eliminar(idUsuario);
    }
}
