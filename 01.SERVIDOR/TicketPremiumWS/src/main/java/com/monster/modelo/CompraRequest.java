/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
@XmlType(propOrder = {"codigoPartido", "detalles", "nombre", "telefono", "cedula",
                       "opcionPago", "plazo", "edad"})
public class CompraRequest implements Serializable {
    
    private Integer codigoPartido;
    private List<DetalleCompraRequest> detalles;
    private String nombre;
    private String telefono;
    private String cedula;
    private String opcionPago;
    private Integer plazo;
    private Integer edad;
    
    public CompraRequest() {
        this.detalles = new ArrayList<>();
    }
    
    public Integer getCodigoPartido() {
        return codigoPartido;
    }
    
    public void setCodigoPartido(Integer codigoPartido) {
        this.codigoPartido = codigoPartido;
    }
    
    public List<DetalleCompraRequest> getDetalles() {
        if (detalles == null) {
            detalles = new ArrayList<>();
        }
        return detalles;
    }
    
    public void setDetalles(List<DetalleCompraRequest> detalles) {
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

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    /**
     * Clase interna para los detalles de la solicitud de compra
     */
    @XmlType(propOrder = {"codigoLocalidad", "cantidad", "asientos"})
    public static class DetalleCompraRequest implements Serializable {
        private String codigoLocalidad;
        private Integer cantidad;
        private String asientos;
        
        public DetalleCompraRequest() {
        }
        
        public DetalleCompraRequest(String codigoLocalidad, Integer cantidad) {
            this.codigoLocalidad = codigoLocalidad;
            this.cantidad = cantidad;
        }
        
        public DetalleCompraRequest(String codigoLocalidad, Integer cantidad, String asientos) {
            this.codigoLocalidad = codigoLocalidad;
            this.cantidad = cantidad;
            this.asientos = asientos;
        }
        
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
        
        public String getAsientos() {
            return asientos;
        }
        
        public void setAsientos(String asientos) {
            this.asientos = asientos;
        }
    }
}