/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.monster.excepcion;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.ws.WebFault;

@WebFault(name = "CompraException",
          targetNamespace = "http://servicio.monster.com/")
public class CompraException extends Exception {
    
    private String faultInfo;
    
    public CompraException(String message) {
        super(message);
        this.faultInfo = message;
    }
    
    public CompraException(String message, String faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }
    
    public String getFaultInfo() {
        return faultInfo;
    }
}
