package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
@XmlType(propOrder = {"idCompra", "codigoPartido", "fechaCompra", 
                      "subtotal", "iva", "total", "estado", "detalles",
                      "nombre", "telefono", "cedula", "opcionPago", "plazo"})
public class Compra implements Serializable {
    
    private Integer idCompra;
    private Integer codigoPartido;
    private LocalDateTime fechaCompra;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
    private String estado;
    private List<DetalleCompra> detalles;
    private String nombre;
    private String telefono;
    private String cedula;
    private String opcionPago;
    private Integer plazo;
    
    private static final BigDecimal IVA_PORCENTAJE = new BigDecimal("0.12"); // 12% IVA
    
    public Compra() {
        this.detalles = new ArrayList<>();
        this.fechaCompra = LocalDateTime.now();
        this.subtotal = BigDecimal.ZERO;
        this.iva = BigDecimal.ZERO;
        this.total = BigDecimal.ZERO;
        this.estado = "PENDIENTE";
    }
    
    // Métodos de negocio
    public void calcularTotales() {
        // Calcular subtotal
        this.subtotal = BigDecimal.ZERO;
        if (detalles != null) {
            for (DetalleCompra detalle : detalles) {
                this.subtotal = this.subtotal.add(detalle.getSubtotalLinea());
            }
        }
        
        // Calcular IVA
        this.iva = this.subtotal.multiply(IVA_PORCENTAJE);
        
        // Calcular total
        this.total = this.subtotal.add(this.iva);
    }
    
    // Getters y Setters
    public Integer getIdCompra() {
        return idCompra;
    }
    
    public void setIdCompra(Integer idCompra) {
        this.idCompra = idCompra;
    }
    
    public Integer getCodigoPartido() {
        return codigoPartido;
    }
    
    public void setCodigoPartido(Integer codigoPartido) {
        this.codigoPartido = codigoPartido;
    }
    
    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }
    
    public void setFechaCompra(LocalDateTime fechaCompra) {
        this.fechaCompra = fechaCompra;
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
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public List<DetalleCompra> getDetalles() {
        if (detalles == null) {
            detalles = new ArrayList<>();
        }
        return detalles;
    }
    
    public void setDetalles(List<DetalleCompra> detalles) {
        this.detalles = detalles;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getCedula() {
        return cedula;
    }
    
    public void setCedula(String cedula) {
        this.cedula = cedula;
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
}