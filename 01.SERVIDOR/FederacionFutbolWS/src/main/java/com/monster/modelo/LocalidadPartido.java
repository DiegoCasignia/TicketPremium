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
@XmlType(propOrder = {"codigoLocalidad", "idLocalidad", "disponibilidad", "precio"})
public class LocalidadPartido implements Serializable {
    
    private String codigoLocalidad;
    private Integer idLocalidad;
    private Integer disponibilidad;
    private BigDecimal precio;
    private transient Integer codigoPartido;
    
    public LocalidadPartido() {
    }
    
    public LocalidadPartido(String codigoLocalidad, Integer disponibilidad, 
                           BigDecimal precio) {
        this.codigoLocalidad = codigoLocalidad;
        this.disponibilidad = disponibilidad;
        this.precio = precio;
    }
    
    public LocalidadPartido(Integer codigoPartido, String codigoLocalidad, 
                           Integer disponibilidad, BigDecimal precio) {
        this.codigoPartido = codigoPartido;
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
    
    @XmlTransient
    public Integer getCodigoPartido() {
        return codigoPartido;
    }
    
    
    public void setCodigoPartido(Integer codigoPartido) {
        this.codigoPartido = codigoPartido;
    }
    
    // Métodos de negocio
    public boolean hayDisponibilidad() {
        return disponibilidad != null && disponibilidad > 0;
    }
    
    public void decrementarDisponibilidad(int cantidad) {
        if (this.disponibilidad >= cantidad) {
            this.disponibilidad -= cantidad;
        }
    }
    
    @Override
    public String toString() {
        return "LocalidadPartido{" +
                "codigoLocalidad='" + codigoLocalidad + '\'' +
                ", disponibilidad=" + disponibilidad +
                ", precio=" + precio +
                '}';
    }
}
