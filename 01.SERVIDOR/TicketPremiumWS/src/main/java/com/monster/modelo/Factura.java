package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;

@XmlRootElement
@XmlType(propOrder = {"numeroFactura", "fechaEmision", "partido", 
                      "detallesFactura", "subtotal", "iva", "total",
                      "opcionPago", "plazo", "tablaAmortizacion"})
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
    
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    
    public Factura() {
    }
    
    public static Factura fromCompra(Compra compra, String equipoLocal, String equipoVisitante) {
        Factura factura = new Factura();
        factura.setNumeroFactura(String.format("FAC-%06d", compra.getIdCompra()));
        factura.setFechaEmision(compra.getFechaCompra().format(FORMATTER));
        factura.setPartido(equipoLocal + " vs " + equipoVisitante);
        factura.setSubtotal(compra.getSubtotal());
        factura.setIva(compra.getIva());
        factura.setTotal(compra.getTotal());
        factura.setOpcionPago(compra.getOpcionPago());
        factura.setPlazo(compra.getPlazo());
        
        // Convertir detalles
        List<DetalleFactura> detallesFact = new java.util.ArrayList<>();
        for (DetalleCompra dc : compra.getDetalles()) {
            detallesFact.add(new DetalleFactura(
                dc.getCodigoLocalidad(),
                dc.getCantidad(),
                dc.getAsientos(),
                dc.getPrecioUnitario(),
                dc.getSubtotalLinea()
            ));
        }
        factura.setDetallesFactura(detallesFact);
        
        return factura;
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
    @XmlType(propOrder = {"localidad", "cantidad", "asientos", "precioUnitario", "subtotal"})
    public static class DetalleFactura implements Serializable {
        private String localidad;
        private Integer cantidad;
        private String asientos;
        private BigDecimal precioUnitario;
        private BigDecimal subtotal;
        
        public DetalleFactura() {
        }
        
        public DetalleFactura(String localidad, Integer cantidad, 
                             BigDecimal precioUnitario, BigDecimal subtotal) {
            this.localidad = localidad;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
            this.subtotal = subtotal;
        }
        
        public DetalleFactura(String localidad, Integer cantidad, String asientos,
                             BigDecimal precioUnitario, BigDecimal subtotal) {
            this.localidad = localidad;
            this.cantidad = cantidad;
            this.asientos = asientos;
            this.precioUnitario = precioUnitario;
            this.subtotal = subtotal;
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
