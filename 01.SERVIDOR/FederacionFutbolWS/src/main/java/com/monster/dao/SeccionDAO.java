package com.monster.dao;

import com.monster.config.DatabaseConfig;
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

public class SeccionDAO {

    private static final Logger LOGGER = Logger.getLogger(SeccionDAO.class.getName());

    private static final String SQL_INSERT =
        "INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES (?, ?, ?)";

    private static final String SQL_UPDATE =
        "UPDATE LOCALIDAD SET nombre = ?, capacidad = ? WHERE id_localidad = ?";

    private static final String SQL_DELETE =
        "DELETE FROM LOCALIDAD WHERE id_localidad = ?";

    private static final String SQL_SELECT_BY_ESTADIO =
        "SELECT id_localidad, nombre, capacidad FROM LOCALIDAD WHERE id_estadio = ? ORDER BY nombre";

    private static final String SQL_SELECT_BY_ID =
        "SELECT id_localidad, id_estadio, nombre, capacidad FROM LOCALIDAD WHERE id_localidad = ?";

    public List<Localidad> consultarPorEstadio(Integer idEstadio) {
        List<Localidad> lista = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_BY_ESTADIO)) {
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
            LOGGER.log(Level.SEVERE, "Error al consultar localidades por estadio", e);
            throw new RuntimeException("Error al consultar localidades", e);
        }
        return lista;
    }

    public Localidad buscarPorId(Integer idLocalidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_BY_ID)) {
            stmt.setInt(1, idLocalidad);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Localidad l = new Localidad();
                    l.setIdLocalidad(rs.getInt("id_localidad"));
                    l.setIdEstadio(rs.getInt("id_estadio"));
                    l.setNombre(rs.getString("nombre"));
                    l.setCapacidad(rs.getInt("capacidad"));
                    return l;
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al buscar localidad por id", e);
            throw new RuntimeException("Error al buscar localidad", e);
        }
        return null;
    }

    public Localidad insertar(Localidad localidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, localidad.getIdEstadio());
            stmt.setString(2, localidad.getNombre());
            stmt.setInt(3, localidad.getCapacidad());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    localidad.setIdLocalidad(rs.getInt(1));
                }
            }
            LOGGER.log(Level.INFO, "Localidad insertada: {0}", localidad.getNombre());
            return localidad;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al insertar localidad", e);
            throw new RuntimeException("Error al insertar localidad", e);
        }
    }

    public boolean actualizar(Localidad localidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_UPDATE)) {
            stmt.setString(1, localidad.getNombre());
            stmt.setInt(2, localidad.getCapacidad());
            stmt.setInt(3, localidad.getIdLocalidad());
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Localidad actualizada: {0}", localidad.getNombre());
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al actualizar localidad", e);
            throw new RuntimeException("Error al actualizar localidad", e);
        }
    }

    public boolean eliminar(Integer idLocalidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {
            stmt.setInt(1, idLocalidad);
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Localidad eliminada: {0}", idLocalidad);
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar localidad", e);
            throw new RuntimeException("Error al eliminar localidad", e);
        }
    }
}
