package com.ticketpremium.cliente.servicio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "asiento", propOrder = {"idAsiento","numero"})
public class Asiento {
    protected Integer idAsiento;
    protected String numero;

    public Integer getIdAsiento() { return idAsiento; }
    public void setIdAsiento(Integer value) { this.idAsiento = value; }
    public String getNumero() { return numero; }
    public void setNumero(String value) { this.numero = value; }
}
