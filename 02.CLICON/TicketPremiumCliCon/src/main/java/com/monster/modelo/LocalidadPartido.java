package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Modelo de LocalidadPartido para el cliente consola.
 */
public class LocalidadPartido implements Serializable {
    
    private String codigoLocalidad;
    private Integer idLocalidad;
    private Integer disponibilidad;
    private BigDecimal precio;
    
    public LocalidadPartido() {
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
