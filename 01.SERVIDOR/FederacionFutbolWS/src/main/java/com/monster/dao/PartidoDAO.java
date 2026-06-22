package com.monster.dao;

import com.monster.config.DatabaseConfig;
import com.monster.modelo.PartidoFutbol;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PartidoDAO {

    private static final Logger LOGGER = Logger.getLogger(PartidoDAO.class.getName());

    private static final String SQL_INSERT =
        "INSERT INTO PARTIDO_FUTBOL (equipo_local, equipo_visitante, fecha, lugar, id_estadio) VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
        "UPDATE PARTIDO_FUTBOL SET equipo_local = ?, equipo_visitante = ?, fecha = ?, lugar = ?, id_estadio = ? WHERE codigo = ?";

    private static final String SQL_DELETE =
        "DELETE FROM PARTIDO_FUTBOL WHERE codigo = ?";

    private static final String SQL_SELECT_DISPONIBLES =
        "SELECT codigo, equipo_local, equipo_visitante, fecha, lugar, id_estadio " +
        "FROM PARTIDO_FUTBOL WHERE fecha >= ? ORDER BY fecha ASC";

    private static final String SQL_SELECT_TODOS =
        "SELECT codigo, equipo_local, equipo_visitante, fecha, lugar, id_estadio " +
        "FROM PARTIDO_FUTBOL ORDER BY fecha DESC";

    private static final String SQL_SELECT_POR_CODIGO =
        "SELECT codigo, equipo_local, equipo_visitante, fecha, lugar, id_estadio " +
        "FROM PARTIDO_FUTBOL WHERE codigo = ?";

    public List<PartidoFutbol> consultarTodos() {
        List<PartidoFutbol> partidos = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_TODOS);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                partidos.add(mapearPartido(rs));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar partidos", e);
            throw new RuntimeException("Error al consultar partidos", e);
        }
        return partidos;
    }

    public List<PartidoFutbol> consultarPartidosDisponibles() {
        List<PartidoFutbol> partidos = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_DISPONIBLES)) {
            stmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    partidos.add(mapearPartido(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar partidos disponibles", e);
            throw new RuntimeException("Error al consultar partidos disponibles", e);
        }
        return partidos;
    }

    public PartidoFutbol buscarPorCodigo(Integer codigo) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_POR_CODIGO)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPartido(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al buscar partido por código: " + codigo, e);
            throw new RuntimeException("Error al buscar partido", e);
        }
        return null;
    }

    public PartidoFutbol insertar(PartidoFutbol partido) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, partido.getEquipoLocal());
            stmt.setString(2, partido.getEquipoVisitante());
            stmt.setTimestamp(3, Timestamp.valueOf(partido.getFecha()));
            stmt.setString(4, partido.getLugar());
            if (partido.getIdEstadio() != null) {
                stmt.setInt(5, partido.getIdEstadio());
            } else {
                stmt.setNull(5, java.sql.Types.INTEGER);
            }
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    partido.setCodigo(rs.getInt(1));
                }
            }
            LOGGER.log(Level.INFO, "Partido insertado: {0}", partido.getCodigo());
            return partido;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al insertar partido", e);
            throw new RuntimeException("Error al insertar partido", e);
        }
    }

    public boolean actualizar(PartidoFutbol partido) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_UPDATE)) {
            stmt.setString(1, partido.getEquipoLocal());
            stmt.setString(2, partido.getEquipoVisitante());
            stmt.setTimestamp(3, Timestamp.valueOf(partido.getFecha()));
            stmt.setString(4, partido.getLugar());
            if (partido.getIdEstadio() != null) {
                stmt.setInt(5, partido.getIdEstadio());
            } else {
                stmt.setNull(5, java.sql.Types.INTEGER);
            }
            stmt.setInt(6, partido.getCodigo());
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Partido actualizado: {0}", partido.getCodigo());
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al actualizar partido", e);
            throw new RuntimeException("Error al actualizar partido", e);
        }
    }

    public boolean eliminar(Integer codigo) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {
            stmt.setInt(1, codigo);
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Partido eliminado: {0}", codigo);
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar partido", e);
            throw new RuntimeException("Error al eliminar partido", e);
        }
    }

    private PartidoFutbol mapearPartido(ResultSet rs) throws SQLException {
        Integer codigo = rs.getInt("codigo");
        String equipoLocal = rs.getString("equipo_local");
        String equipoVisitante = rs.getString("equipo_visitante");
        LocalDateTime fecha = rs.getTimestamp("fecha").toLocalDateTime();
        String lugar = rs.getString("lugar");
        Integer idEstadio = rs.getObject("id_estadio", Integer.class);
        return new PartidoFutbol(codigo, equipoLocal, equipoVisitante, fecha, lugar, idEstadio);
    }
}
