package com.monster.dao;

import com.monster.config.DatabaseConfig;
import com.monster.modelo.Asiento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AsientoDAO {

    private static final Logger LOGGER = Logger.getLogger(AsientoDAO.class.getName());

    private static final String SQL_INSERT =
        "INSERT INTO ASIENTO (id_localidad, numero) VALUES (?, ?)";

    private static final String SQL_DELETE =
        "DELETE FROM ASIENTO WHERE id_asiento = ?";

    private static final String SQL_SELECT_BY_LOCALIDAD =
        "SELECT id_asiento, numero FROM ASIENTO WHERE id_localidad = ? ORDER BY numero";

    private static final String SQL_SELECT_ALL =
        "SELECT a.id_asiento, a.id_localidad, a.numero FROM ASIENTO a ORDER BY a.id_localidad, a.numero";

    public List<Asiento> consultarPorLocalidad(Integer idLocalidad) {
        List<Asiento> lista = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_BY_LOCALIDAD)) {
            stmt.setInt(1, idLocalidad);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Asiento(
                        rs.getInt("id_asiento"),
                        idLocalidad,
                        rs.getString("numero")
                    ));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar asientos", e);
            throw new RuntimeException("Error al consultar asientos", e);
        }
        return lista;
    }

    public Asiento insertar(Asiento asiento) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, asiento.getIdLocalidad());
            stmt.setString(2, asiento.getNumero());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    asiento.setIdAsiento(rs.getInt(1));
                }
            }
            return asiento;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al insertar asiento", e);
            throw new RuntimeException("Error al insertar asiento", e);
        }
    }

    public void insertarMasivo(List<Asiento> asientos) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {
            for (Asiento a : asientos) {
                stmt.setInt(1, a.getIdLocalidad());
                stmt.setString(2, a.getNumero());
                stmt.addBatch();
            }
            stmt.executeBatch();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al insertar asientos masivamente", e);
            throw new RuntimeException("Error al insertar asientos", e);
        }
    }

    public boolean eliminar(Integer idAsiento) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {
            stmt.setInt(1, idAsiento);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar asiento", e);
            throw new RuntimeException("Error al eliminar asiento", e);
        }
    }
}
