package com.monster.modelo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
@XmlType(propOrder = {"idLocalidad", "nombre", "capacidad", "asientos"})
public class Localidad implements Serializable {

    private Integer idLocalidad;
    private Integer idEstadio;
    private String nombre;
    private Integer capacidad;
    private List<Asiento> asientos;

    public Localidad() {
        this.asientos = new ArrayList<>();
    }

    public Localidad(Integer idLocalidad, Integer idEstadio, String nombre, Integer capacidad) {
        this.idLocalidad = idLocalidad;
        this.idEstadio = idEstadio;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.asientos = new ArrayList<>();
    }

    public Integer getIdLocalidad() {
        return idLocalidad;
    }

    public void setIdLocalidad(Integer idLocalidad) {
        this.idLocalidad = idLocalidad;
    }

    @XmlTransient
    public Integer getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(Integer idEstadio) {
        this.idEstadio = idEstadio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public List<Asiento> getAsientos() {
        return asientos;
    }

    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos;
    }

    @Override
    public String toString() {
        return nombre + " (" + capacidad + " asientos)";
    }
}
