package com.monster.modelo;

public class Asiento {
    private Integer idAsiento;
    private String numero;

    public Asiento() {}

    public Integer getIdAsiento() { return idAsiento; }
    public void setIdAsiento(Integer idAsiento) { this.idAsiento = idAsiento; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    @Override
    public String toString() { return "Asiento " + numero; }
}
