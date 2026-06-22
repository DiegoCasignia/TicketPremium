package com.monster.modelo;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;

@XmlRootElement
@XmlType(propOrder = {"idAsiento", "numero"})
public class Asiento implements Serializable {

    private Integer idAsiento;
    private Integer idLocalidad;
    private String numero;

    public Asiento() {
    }

    public Asiento(Integer idAsiento, Integer idLocalidad, String numero) {
        this.idAsiento = idAsiento;
        this.idLocalidad = idLocalidad;
        this.numero = numero;
    }

    public Integer getIdAsiento() {
        return idAsiento;
    }

    public void setIdAsiento(Integer idAsiento) {
        this.idAsiento = idAsiento;
    }

    @XmlTransient
    public Integer getIdLocalidad() {
        return idLocalidad;
    }

    public void setIdLocalidad(Integer idLocalidad) {
        this.idLocalidad = idLocalidad;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Asiento " + numero;
    }
}
