package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de Reporte de Ventas para mostrar en consola.
 */
public class ReporteVentas implements Serializable {
    
    private String partido;
    private String fecha;
    private List<ResumenLocalidad> resumenLocalidades;
    private List<DetalleVenta> detalleVentas;
    private Integer totalVendidos;
    private BigDecimal totalRecaudado;
    
    public ReporteVentas() {
        this.detalleVentas = new ArrayList<>();
    }
    
    // Getters y Setters
    public String getPartido() {
        return partido;
    }
    
    public void setPartido(String partido) {
        this.partido = partido;
    }
    
    public String getFecha() {
        return fecha;
    }
    
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    public List<ResumenLocalidad> getResumenLocalidades() {
        return resumenLocalidades;
    }
    
    public void setResumenLocalidades(List<ResumenLocalidad> resumenLocalidades) {
        this.resumenLocalidades = resumenLocalidades;
    }
    
    public List<DetalleVenta> getDetalleVentas() {
        if (detalleVentas == null) {
            detalleVentas = new ArrayList<>();
        }
        return detalleVentas;
    }
    
    public void setDetalleVentas(List<DetalleVenta> detalleVentas) {
        this.detalleVentas = detalleVentas;
    }
    
    public Integer getTotalVendidos() {
        return totalVendidos;
    }
    
    public void setTotalVendidos(Integer totalVendidos) {
        this.totalVendidos = totalVendidos;
    }
    
    public BigDecimal getTotalRecaudado() {
        return totalRecaudado;
    }
    
    public void setTotalRecaudado(BigDecimal totalRecaudado) {
        this.totalRecaudado = totalRecaudado;
    }
    
    /**
     * Clase interna para resumen por localidad
     */
    public static class ResumenLocalidad implements Serializable {
        private String localidad;
        private Integer vendidos;
        private BigDecimal totalRecaudado;
        
        public ResumenLocalidad() {
        }
        
        public String getLocalidad() {
            return localidad;
        }
        
        public void setLocalidad(String localidad) {
            this.localidad = localidad;
        }
        
        public Integer getVendidos() {
            return vendidos;
        }
        
        public void setVendidos(Integer vendidos) {
            this.vendidos = vendidos;
        }
        
        public BigDecimal getTotalRecaudado() {
            return totalRecaudado;
        }
        
        public void setTotalRecaudado(BigDecimal totalRecaudado) {
            this.totalRecaudado = totalRecaudado;
        }
    }
    
    /**
     * Detalle de cada venta individual con datos del comprador y asientos
     */
    public static class DetalleVenta implements Serializable {
        private String nombre;
        private String telefono;
        private String cedula;
        private String localidad;
        private Integer cantidad;
        private String asientos;
        private BigDecimal subtotal;
        
        public DetalleVenta() {
        }
        
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
        public String getCedula() { return cedula; }
        public void setCedula(String cedula) { this.cedula = cedula; }
        public String getLocalidad() { return localidad; }
        public void setLocalidad(String localidad) { this.localidad = localidad; }
        public Integer getCantidad() { return cantidad; }
        public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
        public String getAsientos() { return asientos; }
        public void setAsientos(String asientos) { this.asientos = asientos; }
        public BigDecimal getSubtotal() { return subtotal; }
        public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    }
}