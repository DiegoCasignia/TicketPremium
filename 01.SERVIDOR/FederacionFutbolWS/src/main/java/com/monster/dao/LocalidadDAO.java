package com.monster.dao;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.config.DatabaseConfig;
import com.monster.modelo.LocalidadPartido;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LocalidadDAO {
    
    private static final Logger LOGGER = Logger.getLogger(LocalidadDAO.class.getName());
    
    private static final String SQL_SELECT_DISPONIBLES = 
        "SELECT codigo_partido, codigo_localidad, disponibilidad, precio " +
        "FROM LOCALIDAD_PARTIDO " +
        "WHERE codigo_partido = ? AND disponibilidad > 0 " +
        "ORDER BY precio DESC";
    
    private static final String SQL_DECREMENTAR_DISPONIBILIDAD = 
        "UPDATE LOCALIDAD_PARTIDO " +
        "SET disponibilidad = disponibilidad - ? " +
        "WHERE codigo_partido = ? AND codigo_localidad = ? AND disponibilidad >= ?";
    
    /**
     * Consulta localidades disponibles para un partido
     */
    public List<LocalidadPartido> consultarLocalidadesDisponibles(Integer codigoPartido) {
        List<LocalidadPartido> localidades = new ArrayList<>();
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_DISPONIBLES)) {
            
            stmt.setInt(1, codigoPartido);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LocalidadPartido localidad = new LocalidadPartido();
                    localidad.setCodigoPartido(rs.getInt("codigo_partido"));
                    localidad.setCodigoLocalidad(rs.getString("codigo_localidad"));
                    localidad.setDisponibilidad(rs.getInt("disponibilidad"));
                    localidad.setPrecio(rs.getBigDecimal("precio"));
                    localidades.add(localidad);
                }
            }
            
            LOGGER.log(Level.INFO, 
                "Localidades disponibles para partido {0}: {1}", 
                new Object[]{codigoPartido, localidades.size()});
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, 
                "Error al consultar localidades para partido: " + codigoPartido, e);
            throw new RuntimeException("Error al consultar localidades: " + e.getMessage(), e);
        }
        
        return localidades;
    }
    
    /**
     * Decrementa la disponibilidad de una localidad
     * @return true si se pudo decrementar, false si no hay suficiente disponibilidad
     */
    public boolean decrementarDisponibilidad(Integer codigoPartido, 
                                            String codigoLocalidad, 
                                            int cantidad) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DECREMENTAR_DISPONIBILIDAD)) {
            
            stmt.setInt(1, cantidad);
            stmt.setInt(2, codigoPartido);
            stmt.setString(3, codigoLocalidad);
            stmt.setInt(4, cantidad); // Asegura que haya suficiente disponibilidad
            
            int filasAfectadas = stmt.executeUpdate();
            boolean exitoso = filasAfectadas > 0;
            
            LOGGER.log(Level.INFO, 
                "Decrementar disponibilidad: partido={0}, localidad={1}, cantidad={2}, exitoso={3}", 
                new Object[]{codigoPartido, codigoLocalidad, cantidad, exitoso});
            
            return exitoso;
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, 
                "Error al decrementar disponibilidad: partido=" + codigoPartido + 
                ", localidad=" + codigoLocalidad, e);
            throw new RuntimeException("Error al decrementar disponibilidad: " + e.getMessage(), e);
        }
    }
}