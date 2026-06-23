package com.monster.dao;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.config.DatabaseConfig;
import com.monster.modelo.DetalleCompra;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DetalleCompraDAO {
    
    private static final Logger LOGGER = Logger.getLogger(DetalleCompraDAO.class.getName());
    
    private static final String SQL_INSERT_DETALLE = 
        "INSERT INTO DETALLE_COMPRA (id_compra, codigo_partido, codigo_localidad, " +
        "cantidad, precio_unitario, subtotal_linea, asientos) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
    private static final String SQL_SELECT_OCUPADOS =
        "SELECT asientos FROM DETALLE_COMPRA " +
        "WHERE codigo_partido = ? AND codigo_localidad = ? AND asientos IS NOT NULL AND asientos != ''";

    private static final String SQL_SELECT_DETALLES_POR_COMPRA = 
        "SELECT * FROM DETALLE_COMPRA WHERE id_compra = ?";
    
    private static final String SQL_SELECT_VENTAS_POR_PARTIDO = 
        "SELECT codigo_localidad, SUM(cantidad) as total_vendidos, " +
        "SUM(subtotal_linea) as total_recaudado " +
        "FROM DETALLE_COMPRA " +
        "WHERE codigo_partido = ? " +
        "GROUP BY codigo_localidad";
    
    public List<String> consultarAsientosOcupados(Integer codigoPartido, String codigoLocalidad) {
        List<String> ocupados = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_OCUPADOS)) {
            stmt.setInt(1, codigoPartido);
            stmt.setString(2, codigoLocalidad);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String asientos = rs.getString("asientos");
                    if (asientos != null && !asientos.isEmpty()) {
                        for (String s : asientos.split(",")) {
                            String t = s.trim();
                            if (!t.isEmpty()) ocupados.add(t);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar asientos ocupados", e);
        }
        return ocupados;
    }

    /**
     * Guarda un detalle de compra
     */
    public void guardarDetalle(DetalleCompra detalle, Integer idCompra, Integer codigoPartido) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT_DETALLE)) {
            
            stmt.setInt(1, idCompra);
            stmt.setInt(2, codigoPartido);
            stmt.setString(3, detalle.getCodigoLocalidad());
            stmt.setInt(4, detalle.getCantidad());
            stmt.setBigDecimal(5, detalle.getPrecioUnitario());
            stmt.setBigDecimal(6, detalle.getSubtotalLinea());
            stmt.setString(7, detalle.getAsientos());
            
            stmt.executeUpdate();
            
            LOGGER.log(Level.INFO, 
                "Detalle guardado: Compra={0}, Localidad={1}, Cantidad={2}", 
                new Object[]{idCompra, detalle.getCodigoLocalidad(), detalle.getCantidad()});
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al guardar detalle de compra", e);
            throw new RuntimeException("Error al guardar detalle: " + e.getMessage(), e);
        }
    }
    
    /**
     * Guarda todos los detalles de una compra
     */
    public void guardarDetalles(List<DetalleCompra> detalles, Integer idCompra, Integer codigoPartido) {
        for (DetalleCompra detalle : detalles) {
            guardarDetalle(detalle, idCompra, codigoPartido);
        }
    }
    
    /**
     * Obtiene los detalles de una compra específica
     */
    public List<DetalleCompra> obtenerDetallesPorCompra(Integer idCompra) {
        List<DetalleCompra> detalles = new ArrayList<>();
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_DETALLES_POR_COMPRA)) {
            
            stmt.setInt(1, idCompra);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    DetalleCompra detalle = new DetalleCompra();
                    detalle.setIdDetalle(rs.getInt("id_detalle"));
                    detalle.setIdCompra(rs.getInt("id_compra"));
                    detalle.setCodigoLocalidad(rs.getString("codigo_localidad"));
                    detalle.setCantidad(rs.getInt("cantidad"));
                    detalle.setPrecioUnitario(rs.getBigDecimal("precio_unitario"));
                    detalle.setSubtotalLinea(rs.getBigDecimal("subtotal_linea"));
                    detalle.setAsientos(rs.getString("asientos"));
                    detalles.add(detalle);
                }
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al obtener detalles de compra: " + idCompra, e);
            throw new RuntimeException("Error al obtener detalles: " + e.getMessage(), e);
        }
        
        return detalles;
    }
}