package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.math.BigDecimal;

@XmlRootElement
@XmlType(propOrder = {"codigoLocalidad", "idLocalidad", "disponibilidad", "precio"})
public class LocalidadPartido implements Serializable {
    
    private String codigoLocalidad;
    private Integer idLocalidad;
    private Integer disponibilidad;
    private BigDecimal precio;
    
    public LocalidadPartido() {
    }
    
    public LocalidadPartido(String codigoLocalidad, Integer disponibilidad, BigDecimal precio) {
        this.codigoLocalidad = codigoLocalidad;
        this.disponibilidad = disponibilidad;
        this.precio = precio;
    }
    
    // Getters y Setters
    public String getCodigoLocalidad() {
        return codigoLocalidad;
    }
    
    public void setCodigoLocalidad(String codigoLocalidad) {
        this.codigoLocalidad = codigoLocalidad;
    }
    
    public Integer getIdLocalidad() {
        return idLocalidad;
    }
    
    public void setIdLocalidad(Integer idLocalidad) {
        this.idLocalidad = idLocalidad;
    }
    
    public Integer getDisponibilidad() {
        return disponibilidad;
    }
    
    public void setDisponibilidad(Integer disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
    
    public BigDecimal getPrecio() {
        return precio;
    }
    
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    
    @Override
    public String toString() {
        return String.format("%s - $%.2f (%d disponibles)", 
            codigoLocalidad, precio, disponibilidad);
    }
}