package com.monster.cliente.federacion;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;

@XmlRootElement(namespace = "http://servicio.monster.com/")
@XmlType(namespace = "http://servicio.monster.com/", propOrder = {"idAsiento", "numero"})
public class Asiento implements Serializable {
    private Integer idAsiento;
    private String numero;

    public Integer getIdAsiento() { return idAsiento; }
    public void setIdAsiento(Integer idAsiento) { this.idAsiento = idAsiento; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
}
