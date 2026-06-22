package com.monster.dao;

import com.monster.config.DatabaseConfig;
import com.monster.modelo.LocalidadPartido;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LocalidadDAO {

    private static final Logger LOGGER = Logger.getLogger(LocalidadDAO.class.getName());

    private static final String SQL_INSERT =
        "INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
        "UPDATE LOCALIDAD_PARTIDO SET disponibilidad = ?, precio = ?, id_localidad = ? WHERE codigo_partido = ? AND codigo_localidad = ?";

    private static final String SQL_DELETE =
        "DELETE FROM LOCALIDAD_PARTIDO WHERE codigo_partido = ? AND codigo_localidad = ?";

    private static final String SQL_SELECT_DISPONIBLES =
        "SELECT codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio " +
        "FROM LOCALIDAD_PARTIDO WHERE codigo_partido = ? AND disponibilidad > 0 ORDER BY precio DESC";

    private static final String SQL_SELECT_POR_PARTIDO =
        "SELECT codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio " +
        "FROM LOCALIDAD_PARTIDO WHERE codigo_partido = ? ORDER BY precio DESC";

    private static final String SQL_DECREMENTAR_DISPONIBILIDAD =
        "UPDATE LOCALIDAD_PARTIDO SET disponibilidad = disponibilidad - ? " +
        "WHERE codigo_partido = ? AND codigo_localidad = ? AND disponibilidad >= ?";

    public List<LocalidadPartido> consultarLocalidadesDisponibles(Integer codigoPartido) {
        List<LocalidadPartido> localidades = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_DISPONIBLES)) {
            stmt.setInt(1, codigoPartido);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    localidades.add(mapearLocalidad(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar localidades", e);
            throw new RuntimeException("Error al consultar localidades", e);
        }
        return localidades;
    }

    public List<LocalidadPartido> consultarPorPartido(Integer codigoPartido) {
        List<LocalidadPartido> localidades = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_POR_PARTIDO)) {
            stmt.setInt(1, codigoPartido);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    localidades.add(mapearLocalidad(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar localidades del partido", e);
            throw new RuntimeException("Error al consultar localidades", e);
        }
        return localidades;
    }

    public LocalidadPartido insertar(LocalidadPartido localidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {
            stmt.setInt(1, localidad.getCodigoPartido());
            stmt.setString(2, localidad.getCodigoLocalidad());
            if (localidad.getIdLocalidad() != null) {
                stmt.setInt(3, localidad.getIdLocalidad());
            } else {
                stmt.setNull(3, java.sql.Types.INTEGER);
            }
            stmt.setInt(4, localidad.getDisponibilidad());
            stmt.setBigDecimal(5, localidad.getPrecio());
            stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Localidad insertada: {0}", localidad.getCodigoLocalidad());
            return localidad;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al insertar localidad", e);
            throw new RuntimeException("Error al insertar localidad", e);
        }
    }

    public boolean actualizar(LocalidadPartido localidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_UPDATE)) {
            stmt.setInt(1, localidad.getDisponibilidad());
            stmt.setBigDecimal(2, localidad.getPrecio());
            if (localidad.getIdLocalidad() != null) {
                stmt.setInt(3, localidad.getIdLocalidad());
            } else {
                stmt.setNull(3, java.sql.Types.INTEGER);
            }
            stmt.setInt(4, localidad.getCodigoPartido());
            stmt.setString(5, localidad.getCodigoLocalidad());
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Localidad actualizada: {0}", localidad.getCodigoLocalidad());
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al actualizar localidad", e);
            throw new RuntimeException("Error al actualizar localidad", e);
        }
    }

    public boolean eliminar(Integer codigoPartido, String codigoLocalidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {
            stmt.setInt(1, codigoPartido);
            stmt.setString(2, codigoLocalidad);
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Localidad eliminada: {0}/{1}", new Object[]{codigoPartido, codigoLocalidad});
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar localidad", e);
            throw new RuntimeException("Error al eliminar localidad", e);
        }
    }

    public boolean decrementarDisponibilidad(Integer codigoPartido,
                                             String codigoLocalidad,
                                             int cantidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DECREMENTAR_DISPONIBILIDAD)) {
            stmt.setInt(1, cantidad);
            stmt.setInt(2, codigoPartido);
            stmt.setString(3, codigoLocalidad);
            stmt.setInt(4, cantidad);
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al decrementar disponibilidad", e);
            throw new RuntimeException("Error al decrementar disponibilidad", e);
        }
    }

    private LocalidadPartido mapearLocalidad(ResultSet rs) throws SQLException {
        LocalidadPartido l = new LocalidadPartido();
        l.setCodigoPartido(rs.getInt("codigo_partido"));
        l.setCodigoLocalidad(rs.getString("codigo_localidad"));
        l.setIdLocalidad(rs.getObject("id_localidad", Integer.class));
        l.setDisponibilidad(rs.getInt("disponibilidad"));
        l.setPrecio(rs.getBigDecimal("precio"));
        return l;
    }
}
