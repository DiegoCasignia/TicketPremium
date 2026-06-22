package com.ticketpremium.cliente.servicio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "estadio", propOrder = {"idEstadio","nombre","direccion","ciudad","capacidadTotal"})
public class Estadio {
    protected Integer idEstadio;
    protected String nombre;
    protected String direccion;
    protected String ciudad;
    protected Integer capacidadTotal;

    public Integer getIdEstadio() { return idEstadio; }
    public void setIdEstadio(Integer value) { this.idEstadio = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String value) { this.direccion = value; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String value) { this.ciudad = value; }
    public Integer getCapacidadTotal() { return capacidadTotal; }
    public void setCapacidadTotal(Integer value) { this.capacidadTotal = value; }
}
