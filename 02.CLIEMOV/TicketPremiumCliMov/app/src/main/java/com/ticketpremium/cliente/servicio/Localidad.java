package com.ticketpremium.cliente.servicio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "localidad", propOrder = {"idLocalidad","nombre","capacidad"})
public class Localidad {
    protected Integer idLocalidad;
    protected String nombre;
    protected Integer capacidad;

    public Integer getIdLocalidad() { return idLocalidad; }
    public void setIdLocalidad(Integer value) { this.idLocalidad = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer value) { this.capacidad = value; }
}
