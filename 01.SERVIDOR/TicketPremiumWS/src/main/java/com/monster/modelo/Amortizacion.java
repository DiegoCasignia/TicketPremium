package com.monster.modelo;

import jakarta.xml.bind.annotation.XmlType;
import java.io.Serializable;
import java.math.BigDecimal;

@XmlType(propOrder = {"numeroCuota", "fechaPago", "valorCuota", "interes", "capital", "saldo"})
public class Amortizacion implements Serializable {

    private int numeroCuota;
    private String fechaPago;
    private BigDecimal valorCuota;
    private BigDecimal interes;
    private BigDecimal capital;
    private BigDecimal saldo;

    public Amortizacion() {
    }

    public Amortizacion(int numeroCuota, String fechaPago, BigDecimal valorCuota,
                        BigDecimal interes, BigDecimal capital, BigDecimal saldo) {
        this.numeroCuota = numeroCuota;
        this.fechaPago = fechaPago;
        this.valorCuota = valorCuota;
        this.interes = interes;
        this.capital = capital;
        this.saldo = saldo;
    }

    public int getNumeroCuota() {
        return numeroCuota;
    }

    public void setNumeroCuota(int numeroCuota) {
        this.numeroCuota = numeroCuota;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public BigDecimal getValorCuota() {
        return valorCuota;
    }

    public void setValorCuota(BigDecimal valorCuota) {
        this.valorCuota = valorCuota;
    }

    public BigDecimal getInteres() {
        return interes;
    }

    public void setInteres(BigDecimal interes) {
        this.interes = interes;
    }

    public BigDecimal getCapital() {
        return capital;
    }

    public void setCapital(BigDecimal capital) {
        this.capital = capital;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}
