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
@XmlType(propOrder = {"partido", "fecha", "resumenLocalidades", "detalleVentas", "totalVendidos", "totalRecaudado"})
public class ReporteVentas implements Serializable {
    
    private String partido;
    private String fecha;
    private List<ResumenLocalidad> resumenLocalidades;
    private List<DetalleVenta> detalleVentas;
    private Integer totalVendidos;
    private BigDecimal totalRecaudado;
    
    public ReporteVentas() {
        this.resumenLocalidades = new ArrayList<>();
        this.detalleVentas = new ArrayList<>();
        this.totalVendidos = 0;
        this.totalRecaudado = BigDecimal.ZERO;
    }
    
    public void agregarResumenLocalidad(ResumenLocalidad resumen) {
        this.resumenLocalidades.add(resumen);
        this.totalVendidos += resumen.getVendidos();
        this.totalRecaudado = this.totalRecaudado.add(resumen.getTotalRecaudado());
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
        if (resumenLocalidades == null) {
            resumenLocalidades = new ArrayList<>();
        }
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
    @XmlType(propOrder = {"localidad", "vendidos", "totalRecaudado"})
    public static class ResumenLocalidad implements Serializable {
        private String localidad;
        private Integer vendidos;
        private BigDecimal totalRecaudado;
        
        public ResumenLocalidad() {
        }
        
        public ResumenLocalidad(String localidad, Integer vendidos, BigDecimal totalRecaudado) {
            this.localidad = localidad;
            this.vendidos = vendidos;
            this.totalRecaudado = totalRecaudado;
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
    @XmlType(propOrder = {"nombre", "telefono", "cedula", "localidad", "cantidad", "asientos", "subtotal"})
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
        
        public DetalleVenta(String nombre, String telefono, String cedula,
                           String localidad, Integer cantidad, String asientos, BigDecimal subtotal) {
            this.nombre = nombre;
            this.telefono = telefono;
            this.cedula = cedula;
            this.localidad = localidad;
            this.cantidad = cantidad;
            this.asientos = asientos;
            this.subtotal = subtotal;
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