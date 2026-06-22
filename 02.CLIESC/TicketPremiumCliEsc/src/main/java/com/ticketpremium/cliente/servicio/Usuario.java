package com.ticketpremium.cliente.servicio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "usuario", propOrder = {"idUsuario","nombre","email","telefono","username","password","rol"})
public class Usuario {
    protected Integer idUsuario;
    protected String nombre;
    protected String email;
    protected String telefono;
    protected String username;
    protected String password;
    protected String rol;

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer value) { this.idUsuario = value; }
    public String getNombre() { return nombre; }
    public void setNombre(String value) { this.nombre = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String value) { this.telefono = value; }
    public String getUsername() { return username; }
    public void setUsername(String value) { this.username = value; }
    public String getPassword() { return password; }
    public void setPassword(String value) { this.password = value; }
    public String getRol() { return rol; }
    public void setRol(String value) { this.rol = value; }
}
