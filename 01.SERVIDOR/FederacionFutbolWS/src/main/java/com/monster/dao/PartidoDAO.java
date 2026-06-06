package com.monster.dao;

/**
 *
 * @author DiegoCasignia
 */
import com.monster.config.DatabaseConfig;
import com.monster.modelo.PartidoFutbol;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PartidoDAO {

    private static final Logger LOGGER = Logger.getLogger(PartidoDAO.class.getName());

    private static final String SQL_SELECT_DISPONIBLES
            = "SELECT codigo, equipo_local, equipo_visitante, fecha, lugar "
            + "FROM PARTIDO_FUTBOL "
            + "WHERE fecha >= ? "
            + "ORDER BY fecha ASC";

    private static final String SQL_SELECT_POR_CODIGO
            = "SELECT codigo, equipo_local, equipo_visitante, fecha, lugar "
            + "FROM PARTIDO_FUTBOL "
            + "WHERE codigo = ?";

    /**
     * Consulta los partidos disponibles (fecha >= fecha actual)
     */
    public List<PartidoFutbol> consultarPartidosDisponibles() {
        List<PartidoFutbol> partidos = new ArrayList<>();

        String sql = SQL_SELECT_DISPONIBLES;

        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Establecer fecha actual como parámetro
            stmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    PartidoFutbol partido = mapearPartido(rs);
                    partidos.add(partido);
                }
            }

            LOGGER.log(Level.INFO, "Partidos disponibles consultados: {0}", partidos.size());

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar partidos disponibles", e);
            throw new RuntimeException("Error al consultar partidos disponibles: " + e.getMessage(), e);
        }

        return partidos;
    }

    /**
     * Busca un partido por su código
     */
    public PartidoFutbol buscarPorCodigo(Integer codigo) {
        String sql = SQL_SELECT_POR_CODIGO;

        try (Connection conn = DatabaseConfig.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPartido(rs);
                }
            }

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al buscar partido por código: " + codigo, e);
            throw new RuntimeException("Error al buscar partido: " + e.getMessage(), e);
        }

        return null;
    }

    /**
     * Mapea un ResultSet a un objeto PartidoFutbol
     */
    private PartidoFutbol mapearPartido(ResultSet rs) throws SQLException {
        Integer codigo = rs.getInt("codigo");
        String equipoLocal = rs.getString("equipo_local");
        String equipoVisitante = rs.getString("equipo_visitante");
        LocalDateTime fecha = rs.getTimestamp("fecha").toLocalDateTime();
        String lugar = rs.getString("lugar");

        return new PartidoFutbol(codigo, equipoLocal, equipoVisitante, fecha, lugar);
    }
}
