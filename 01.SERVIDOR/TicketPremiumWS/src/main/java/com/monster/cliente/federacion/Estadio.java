package com.monster.cliente.federacion;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;

@XmlRootElement(namespace = "http://servicio.monster.com/")
@XmlType(namespace = "http://servicio.monster.com/", propOrder = {"idEstadio", "nombre", "direccion", "ciudad", "capacidadTotal"})
public class Estadio implements Serializable {
    private Integer idEstadio;
    private String nombre;
    private String direccion;
    private String ciudad;
    private Integer capacidadTotal;

    public Integer getIdEstadio() { return idEstadio; }
    public void setIdEstadio(Integer idEstadio) { this.idEstadio = idEstadio; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public Integer getCapacidadTotal() { return capacidadTotal; }
    public void setCapacidadTotal(Integer capacidadTotal) { this.capacidadTotal = capacidadTotal; }
}
