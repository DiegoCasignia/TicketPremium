package com.monster.modelo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
@XmlType(propOrder = {"idEstadio", "nombre", "direccion", "ciudad", "capacidadTotal", "localidades"})
public class Estadio implements Serializable {

    private Integer idEstadio;
    private String nombre;
    private String direccion;
    private String ciudad;
    private Integer capacidadTotal;
    private List<Localidad> localidades;

    public Estadio() {
        this.localidades = new ArrayList<>();
    }

    public Estadio(Integer idEstadio, String nombre, String direccion, String ciudad, Integer capacidadTotal) {
        this.idEstadio = idEstadio;
        this.nombre = nombre;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.capacidadTotal = capacidadTotal;
        this.localidades = new ArrayList<>();
    }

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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public Integer getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(Integer capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public List<Localidad> getLocalidades() {
        return localidades;
    }

    public void setLocalidades(List<Localidad> localidades) {
        this.localidades = localidades;
    }

    @Override
    public String toString() {
        return nombre != null ? nombre : "Estadio #" + idEstadio;
    }
}
