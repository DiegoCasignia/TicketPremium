package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Modelo de Reporte de Ventas para mostrar en consola.
 */
public class ReporteVentas implements Serializable {
    
    private String partido;
    private String fecha;
    private List<ResumenLocalidad> resumenLocalidades;
    private Integer totalVendidos;
    private BigDecimal totalRecaudado;
    
    public ReporteVentas() {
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
}