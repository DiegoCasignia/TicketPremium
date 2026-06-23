package com.monster.dao;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.config.DatabaseConfig;
import com.monster.modelo.Compra;
import com.monster.modelo.DetalleCompra;
import com.monster.modelo.ReporteVentas;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CompraDAO {
    
    private static final Logger LOGGER = Logger.getLogger(CompraDAO.class.getName());
    
    private static final String SQL_INSERT_COMPRA = 
        "INSERT INTO COMPRA (fecha_compra, subtotal, iva, total, estado, nombre, telefono, cedula, opcion_pago, plazo) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    
    private static final String SQL_SELECT_VENTAS_POR_PARTIDO = 
        "SELECT dc.codigo_localidad, SUM(dc.cantidad) as total_vendidos, " +
        "SUM(dc.subtotal_linea) as total_recaudado " +
        "FROM COMPRA c " +
        "INNER JOIN DETALLE_COMPRA dc ON c.id_compra = dc.id_compra " +
        "WHERE dc.codigo_partido = ? AND c.estado = 'COMPLETADA' " +
        "GROUP BY dc.codigo_localidad " +
        "ORDER BY total_recaudado DESC";
    
    private static final String SQL_SELECT_DETALLES_POR_PARTIDO =
        "SELECT c.nombre, c.telefono, c.cedula, " +
        "dc.codigo_localidad, dc.cantidad, dc.asientos, dc.subtotal_linea " +
        "FROM COMPRA c " +
        "INNER JOIN DETALLE_COMPRA dc ON c.id_compra = dc.id_compra " +
        "WHERE dc.codigo_partido = ? AND c.estado = 'COMPLETADA' " +
        "ORDER BY c.id_compra";
    
    private static final String SQL_SELECT_TODAS_COMPRAS = 
        "SELECT c.* FROM COMPRA c ORDER BY c.fecha_compra DESC";
    
    private static final String SQL_SELECT_COMPRA_POR_ID = 
        "SELECT c.* FROM COMPRA c WHERE c.id_compra = ?";
    
    /**
     * Guarda una compra y retorna el ID generado
     */
    public Compra guardarCompra(Compra compra) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT_COMPRA, 
                 Statement.RETURN_GENERATED_KEYS)) {
            
            conn.setAutoCommit(false);
            
            try {
                // Insertar compra
                stmt.setTimestamp(1, Timestamp.valueOf(compra.getFechaCompra()));
                stmt.setBigDecimal(2, compra.getSubtotal());
                stmt.setBigDecimal(3, compra.getIva());
                stmt.setBigDecimal(4, compra.getTotal());
                stmt.setString(5, compra.getEstado());
                stmt.setString(6, compra.getNombre());
                stmt.setString(7, compra.getTelefono());
                stmt.setString(8, compra.getCedula());
                stmt.setString(9, compra.getOpcionPago() != null ? compra.getOpcionPago() : "efectivo");
                if (compra.getPlazo() != null) {
                    stmt.setInt(10, compra.getPlazo());
                } else {
                    stmt.setNull(10, java.sql.Types.INTEGER);
                }
                
                stmt.executeUpdate();
                
                // Obtener ID generado
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        compra.setIdCompra(rs.getInt(1));
                    }
                }
                
                conn.commit();
                LOGGER.log(Level.INFO, "Compra guardada exitosamente. ID: {0}", compra.getIdCompra());
                
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al guardar compra", e);
            throw new RuntimeException("Error al guardar compra: " + e.getMessage(), e);
        }
        
        return compra;
    }
    
    /**
     * Genera reporte de ventas para un partido específico
     */
    public ReporteVentas generarReporteVentas(Integer codigoPartido, 
                                              String nombrePartido, 
                                              String fechaPartido) {
        ReporteVentas reporte = new ReporteVentas();
        reporte.setPartido(nombrePartido);
        reporte.setFecha(fechaPartido);
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_VENTAS_POR_PARTIDO)) {
            
            stmt.setInt(1, codigoPartido);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String localidad = rs.getString("codigo_localidad");
                    int vendidos = rs.getInt("total_vendidos");
                    BigDecimal recaudado = rs.getBigDecimal("total_recaudado");
                    
                    ReporteVentas.ResumenLocalidad resumen = 
                        new ReporteVentas.ResumenLocalidad(localidad, vendidos, recaudado);
                    reporte.agregarResumenLocalidad(resumen);
                }
            }
            
            // Consultar detalle de ventas con datos del comprador
            try (PreparedStatement stmtDet = conn.prepareStatement(SQL_SELECT_DETALLES_POR_PARTIDO)) {
                stmtDet.setInt(1, codigoPartido);
                try (ResultSet rsDet = stmtDet.executeQuery()) {
                    while (rsDet.next()) {
                        ReporteVentas.DetalleVenta dv = new ReporteVentas.DetalleVenta(
                            rsDet.getString("nombre"),
                            rsDet.getString("telefono"),
                            rsDet.getString("cedula"),
                            rsDet.getString("codigo_localidad"),
                            rsDet.getInt("cantidad"),
                            rsDet.getString("asientos"),
                            rsDet.getBigDecimal("subtotal_linea")
                        );
                        reporte.getDetalleVentas().add(dv);
                    }
                }
            }
            
            LOGGER.log(Level.INFO, 
                "Reporte generado para partido {0}. Localidades: {1}, Detalles: {2}", 
                new Object[]{codigoPartido, reporte.getResumenLocalidades().size(), 
                             reporte.getDetalleVentas().size()});
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al generar reporte de ventas", e);
            throw new RuntimeException("Error al generar reporte: " + e.getMessage(), e);
        }
        
        return reporte;
    }
    
    /**
     * Consulta todas las compras realizadas
     */
    public List<Compra> consultarHistorialCompras() {
        List<Compra> compras = new ArrayList<>();
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_TODAS_COMPRAS);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Compra compra = new Compra();
                compra.setIdCompra(rs.getInt("id_compra"));
                compra.setFechaCompra(rs.getTimestamp("fecha_compra").toLocalDateTime());
                compra.setSubtotal(rs.getBigDecimal("subtotal"));
                compra.setIva(rs.getBigDecimal("iva"));
                compra.setTotal(rs.getBigDecimal("total"));
                compra.setEstado(rs.getString("estado"));
                compras.add(compra);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar historial de compras", e);
            throw new RuntimeException("Error al consultar historial: " + e.getMessage(), e);
        }
        
        return compras;
    }
}