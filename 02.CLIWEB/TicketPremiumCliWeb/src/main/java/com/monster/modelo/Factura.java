package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Modelo de Factura para mostrar en consola.
 */
public class Factura implements Serializable {
    
    private String numeroFactura;
    private String fechaEmision;
    private String partido;
    private List<DetalleFactura> detallesFactura;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
    private String opcionPago;
    private Integer plazo;
    private List<Amortizacion> tablaAmortizacion;
    
    public Factura() {
    }
    
    // Getters y Setters
    public String getNumeroFactura() {
        return numeroFactura;
    }
    
    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }
    
    public String getFechaEmision() {
        return fechaEmision;
    }
    
    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }
    
    public String getPartido() {
        return partido;
    }
    
    public void setPartido(String partido) {
        this.partido = partido;
    }
    
    public List<DetalleFactura> getDetallesFactura() {
        return detallesFactura;
    }
    
    public void setDetallesFactura(List<DetalleFactura> detallesFactura) {
        this.detallesFactura = detallesFactura;
    }
    
    public BigDecimal getSubtotal() {
        return subtotal;
    }
    
    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
    
    public BigDecimal getIva() {
        return iva;
    }
    
    public void setIva(BigDecimal iva) {
        this.iva = iva;
    }
    
    public BigDecimal getTotal() {
        return total;
    }
    
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getOpcionPago() {
        return opcionPago;
    }

    public void setOpcionPago(String opcionPago) {
        this.opcionPago = opcionPago;
    }

    public Integer getPlazo() {
        return plazo;
    }

    public void setPlazo(Integer plazo) {
        this.plazo = plazo;
    }

    public List<Amortizacion> getTablaAmortizacion() {
        return tablaAmortizacion;
    }

    public void setTablaAmortizacion(List<Amortizacion> tablaAmortizacion) {
        this.tablaAmortizacion = tablaAmortizacion;
    }

    /**
     * Clase interna para detalle de factura
     */
    public static class DetalleFactura implements Serializable {
        private String localidad;
        private Integer cantidad;
        private String asientos;
        private BigDecimal precioUnitario;
        private BigDecimal subtotal;
        
        public DetalleFactura() {
        }
        
        public String getLocalidad() {
            return localidad;
        }
        
        public void setLocalidad(String localidad) {
            this.localidad = localidad;
        }
        
        public Integer getCantidad() {
            return cantidad;
        }
        
        public void setCantidad(Integer cantidad) {
            this.cantidad = cantidad;
        }
        
        public String getAsientos() {
            return asientos;
        }
        
        public void setAsientos(String asientos) {
            this.asientos = asientos;
        }
        
        public BigDecimal getPrecioUnitario() {
            return precioUnitario;
        }
        
        public void setPrecioUnitario(BigDecimal precioUnitario) {
            this.precioUnitario = precioUnitario;
        }
        
        public BigDecimal getSubtotal() {
            return subtotal;
        }
        
        public void setSubtotal(BigDecimal subtotal) {
            this.subtotal = subtotal;
        }
    }
}
