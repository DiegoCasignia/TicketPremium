package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de PartidoFutbol para el cliente consola.
 */
public class PartidoFutbol implements Serializable {
    
    private Integer codigo;
    private String equipoLocal;
    private String equipoVisitante;
    private String fechaStr;
    private String lugar;
    private Integer idEstadio;
    private List<LocalidadPartido> localidades;
    
    public PartidoFutbol() {
        this.localidades = new ArrayList<>();
    }
    
    // Getters y Setters
    public Integer getCodigo() {
        return codigo;
    }
    
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }
    
    public String getEquipoLocal() {
        return equipoLocal;
    }
    
    public void setEquipoLocal(String equipoLocal) {
        this.equipoLocal = equipoLocal;
    }
    
    public String getEquipoVisitante() {
        return equipoVisitante;
    }
    
    public void setEquipoVisitante(String equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }
    
    public String getFechaStr() {
        return fechaStr;
    }
    
    public void setFechaStr(String fechaStr) {
        this.fechaStr = fechaStr;
    }
    
    public String getLugar() {
        return lugar;
    }
    
    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
    
    public Integer getIdEstadio() {
        return idEstadio;
    }
    
    public void setIdEstadio(Integer idEstadio) {
        this.idEstadio = idEstadio;
    }
    
    public List<LocalidadPartido> getLocalidades() {
        if (localidades == null) {
            localidades = new ArrayList<>();
        }
        return localidades;
    }
    
    public void setLocalidades(List<LocalidadPartido> localidades) {
        this.localidades = localidades;
    }
    
    @Override
    public String toString() {
        return String.format("[%d] %s vs %s | %s | %s", 
            codigo, equipoLocal, equipoVisitante, fechaStr, lugar);
    }
}
