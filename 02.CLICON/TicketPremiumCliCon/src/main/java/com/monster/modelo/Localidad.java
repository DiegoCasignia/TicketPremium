package com.monster.modelo;

import java.util.ArrayList;
import java.util.List;

public class Localidad {
    private Integer idLocalidad;
    private Integer idEstadio;
    private String nombre;
    private Integer capacidad;
    private List<Asiento> asientos;

    public Localidad() { this.asientos = new ArrayList<>(); }

    public Integer getIdLocalidad() { return idLocalidad; }
    public void setIdLocalidad(Integer idLocalidad) { this.idLocalidad = idLocalidad; }
    public Integer getIdEstadio() { return idEstadio; }
    public void setIdEstadio(Integer idEstadio) { this.idEstadio = idEstadio; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }
    public List<Asiento> getAsientos() { return asientos; }
    public void setAsientos(List<Asiento> asientos) { this.asientos = asientos; }

    @Override
    public String toString() { return nombre + " (" + capacidad + " asientos)"; }
}
