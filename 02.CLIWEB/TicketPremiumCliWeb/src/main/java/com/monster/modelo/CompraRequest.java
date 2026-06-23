package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de solicitud de compra.
 */
public class CompraRequest implements Serializable {
    
    private Integer codigoPartido;
    private List<DetalleCompra> detalles;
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

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    /**
     * Clase interna para detalle de compra
     */
    public static class DetalleCompra implements Serializable {
        private String codigoLocalidad;
        private Integer cantidad;
        private String asientoNumero;
        
        public DetalleCompra() {
        }
        
        public DetalleCompra(String codigoLocalidad, Integer cantidad) {
            this.codigoLocalidad = codigoLocalidad;
            this.cantidad = cantidad;
        }
        
        public DetalleCompra(String codigoLocalidad, Integer cantidad, String asientoNumero) {
            this.codigoLocalidad = codigoLocalidad;
            this.cantidad = cantidad;
            this.asientoNumero = asientoNumero;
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
        
        public String getAsientoNumero() {
            return asientoNumero;
        }
        
        public void setAsientoNumero(String asientoNumero) {
            this.asientoNumero = asientoNumero;
        }
    }
}
