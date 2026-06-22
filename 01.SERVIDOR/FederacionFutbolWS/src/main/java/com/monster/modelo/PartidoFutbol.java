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
@XmlType(propOrder = {"codigo", "equipoLocal", "equipoVisitante", "fechaStr", "lugar", "idEstadio", "localidades"})
public class PartidoFutbol implements Serializable {
    
    private Integer codigo;
    private String equipoLocal;
    private String equipoVisitante;
    private LocalDateTime fecha;
    private String fechaStr;
    private String lugar;
    private Integer idEstadio;
    private List<LocalidadPartido> localidades;
    
    // Formateador para la fecha
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    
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
        this.fechaStr = fecha != null ? fecha.format(FORMATTER) : null;
        this.lugar = lugar;
        this.idEstadio = null;
        this.localidades = new ArrayList<>();
    }

    public PartidoFutbol(Integer codigo, String equipoLocal, 
                        String equipoVisitante, LocalDateTime fecha, 
                        String lugar, Integer idEstadio) {
        this.codigo = codigo;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.fecha = fecha;
        this.fechaStr = fecha != null ? fecha.format(FORMATTER) : null;
        this.lugar = lugar;
        this.idEstadio = idEstadio;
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
    
    // Getter/Setter para uso interno
    @XmlTransient
    public LocalDateTime getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
        this.fechaStr = fecha != null ? fecha.format(FORMATTER) : null;
    }
    
    // Getter/Setter para serialización XML
    public String getFechaStr() {
        return fechaStr;
    }
    
    public void setFechaStr(String fechaStr) {
        this.fechaStr = fechaStr;
        if (fechaStr != null && !fechaStr.isEmpty()) {
            try {
                this.fecha = LocalDateTime.parse(fechaStr, FORMATTER);
            } catch (Exception e) {
                this.fecha = null;
            }
        }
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
        return localidades;
    }
    
    public void setLocalidades(List<LocalidadPartido> localidades) {
        this.localidades = localidades;
    }
    
    @Override
    public String toString() {
        return String.format("%s vs %s - %s", 
            equipoLocal, equipoVisitante, 
            fechaStr != null ? fechaStr : "Sin fecha");
    }
}
