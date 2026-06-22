package com.monster.dao;

import com.monster.config.DatabaseConfig;
import com.monster.modelo.Estadio;
import com.monster.modelo.Localidad;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EstadioDAO {

    private static final Logger LOGGER = Logger.getLogger(EstadioDAO.class.getName());

    private static final String SQL_INSERT =
        "INSERT INTO ESTADIO (nombre, direccion, ciudad, capacidad_total) VALUES (?, ?, ?, ?)";

    private static final String SQL_UPDATE =
        "UPDATE ESTADIO SET nombre = ?, direccion = ?, ciudad = ?, capacidad_total = ? WHERE id_estadio = ?";

    private static final String SQL_DELETE =
        "DELETE FROM ESTADIO WHERE id_estadio = ?";

    private static final String SQL_SELECT_ALL =
        "SELECT id_estadio, nombre, direccion, ciudad, capacidad_total FROM ESTADIO ORDER BY nombre";

    private static final String SQL_SELECT_BY_ID =
        "SELECT id_estadio, nombre, direccion, ciudad, capacidad_total FROM ESTADIO WHERE id_estadio = ?";

    private static final String SQL_SELECT_LOCALIDADES =
        "SELECT id_localidad, nombre, capacidad FROM LOCALIDAD WHERE id_estadio = ? ORDER BY nombre";

    public List<Estadio> consultarTodos() {
        List<Estadio> lista = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearEstadio(rs));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar estadios", e);
            throw new RuntimeException("Error al consultar estadios", e);
        }
        return lista;
    }

    public Estadio buscarPorId(Integer idEstadio) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_BY_ID)) {
            stmt.setInt(1, idEstadio);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Estadio e = mapearEstadio(rs);
                    e.setLocalidades(consultarLocalidades(idEstadio));
                    return e;
                }
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al buscar estadio por id: " + idEstadio, ex);
            throw new RuntimeException("Error al buscar estadio", ex);
        }
        return null;
    }

    public Estadio insertar(Estadio estadio) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, estadio.getNombre());
            stmt.setString(2, estadio.getDireccion());
            stmt.setString(3, estadio.getCiudad());
            stmt.setInt(4, estadio.getCapacidadTotal());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    estadio.setIdEstadio(rs.getInt(1));
                }
            }
            LOGGER.log(Level.INFO, "Estadio insertado: {0}", estadio.getNombre());
            return estadio;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al insertar estadio", e);
            throw new RuntimeException("Error al insertar estadio", e);
        }
    }

    public boolean actualizar(Estadio estadio) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_UPDATE)) {
            stmt.setString(1, estadio.getNombre());
            stmt.setString(2, estadio.getDireccion());
            stmt.setString(3, estadio.getCiudad());
            stmt.setInt(4, estadio.getCapacidadTotal());
            stmt.setInt(5, estadio.getIdEstadio());
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Estadio actualizado: {0}", estadio.getNombre());
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al actualizar estadio", e);
            throw new RuntimeException("Error al actualizar estadio", e);
        }
    }

    public boolean eliminar(Integer idEstadio) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {
            stmt.setInt(1, idEstadio);
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Estadio eliminado: {0}", idEstadio);
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar estadio", e);
            throw new RuntimeException("Error al eliminar estadio", e);
        }
    }

    private List<Localidad> consultarLocalidades(Integer idEstadio) {
        List<Localidad> lista = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_LOCALIDADES)) {
            stmt.setInt(1, idEstadio);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Localidad l = new Localidad();
                    l.setIdLocalidad(rs.getInt("id_localidad"));
                    l.setIdEstadio(idEstadio);
                    l.setNombre(rs.getString("nombre"));
                    l.setCapacidad(rs.getInt("capacidad"));
                    lista.add(l);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar localidades del estadio", e);
        }
        return lista;
    }

    private Estadio mapearEstadio(ResultSet rs) throws SQLException {
        return new Estadio(
            rs.getInt("id_estadio"),
            rs.getString("nombre"),
            rs.getString("direccion"),
            rs.getString("ciudad"),
            rs.getInt("capacidad_total")
        );
    }
}
