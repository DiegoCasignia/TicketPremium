package com.monster.modelo;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
@XmlType(propOrder = {"codigo", "equipoLocal", "equipoVisitante", "fechaFormateada", "lugar", "idEstadio"})
public class PartidoFutbol implements Serializable {
    
    private Integer codigo;
    private String equipoLocal;
    private String equipoVisitante;
    private LocalDateTime fecha;
    private String lugar;
    private Integer idEstadio;
    private List<LocalidadPartido> localidades;
    
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    public PartidoFutbol() {
        this.localidades = new ArrayList<>();
    }
    
    public PartidoFutbol(Integer codigo, String equipoLocal, 
                        String equipoVisitante, LocalDateTime fecha, 
                        String lugar) {
        this.codigo = codigo;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.fecha = fecha;
        this.lugar = lugar;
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
    
    @XmlTransient
    public LocalDateTime getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    
    public String getFechaFormateada() {
        return fecha != null ? fecha.format(FORMATTER) : "";
    }
    
    public void setFechaFormateada(String fechaFormateada) {
        // Solo para JAXB, la fecha real se establece con setFecha()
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
    
    @XmlTransient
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
        return String.format("%s vs %s - %s", equipoLocal, equipoVisitante, getFechaFormateada());
    }
}
