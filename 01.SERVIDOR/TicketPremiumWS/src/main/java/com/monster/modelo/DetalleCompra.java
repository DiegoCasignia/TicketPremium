package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.math.BigDecimal;

@XmlRootElement
@XmlType(propOrder = {"codigoLocalidad", "cantidad", "precioUnitario", "subtotalLinea", "asientos"})
public class DetalleCompra implements Serializable {
    
    private Integer idDetalle;
    private Integer idCompra;
    private String codigoLocalidad;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotalLinea;
    private String asientos;
    
    public DetalleCompra() {
        this.cantidad = 0;
        this.precioUnitario = BigDecimal.ZERO;
        this.subtotalLinea = BigDecimal.ZERO;
    }
    
    public DetalleCompra(String codigoLocalidad, Integer cantidad, BigDecimal precioUnitario) {
        this.codigoLocalidad = codigoLocalidad;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotalLinea = precioUnitario.multiply(new BigDecimal(cantidad));
    }
    
    // Getters y Setters    
    public String getCodigoLocalidad() {
        return codigoLocalidad;
    }
    
    public void setCodigoLocalidad(String codigoLocalidad) {
        this.codigoLocalidad = codigoLocalidad;
    }
    
    public Integer getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
    
    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }
    
    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
    
    public BigDecimal getSubtotalLinea() {
        return subtotalLinea;
    }
    
    public void setSubtotalLinea(BigDecimal subtotalLinea) {
        this.subtotalLinea = subtotalLinea;
    }
    
    public String getAsientos() {
        return asientos;
    }

    public void setAsientos(String asientos) {
        this.asientos = asientos;
    }

    @XmlTransient
    public Integer getIdDetalle() {
        return idDetalle;
    }
    
    public void setIdDetalle(Integer idDetalle) {
        this.idDetalle = idDetalle;
    }
    
    @XmlTransient
    public Integer getIdCompra() {
        return idCompra;
    }
    
    public void setIdCompra(Integer idCompra) {
        this.idCompra = idCompra;
    }
}