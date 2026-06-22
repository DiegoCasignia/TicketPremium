package com.monster.cliente.federacion;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;

@XmlRootElement(namespace = "http://servicio.monster.com/")
@XmlType(namespace = "http://servicio.monster.com/", propOrder = {"idLocalidad", "nombre", "capacidad"})
public class Localidad implements Serializable {
    private Integer idLocalidad;
    private String nombre;
    private Integer capacidad;

    public Integer getIdLocalidad() { return idLocalidad; }
    public void setIdLocalidad(Integer idLocalidad) { this.idLocalidad = idLocalidad; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }
}
