package com.monster.excepcion;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.ws.WebFault;

@WebFault(name = "LocalidadNoDisponible",
          targetNamespace = "http://servicio.monster.com/")
public class LocalidadNoDisponibleException extends Exception {
    
    private String faultInfo;
    
    public LocalidadNoDisponibleException(String message) {
        super(message);
        this.faultInfo = message;
    }
    
    public LocalidadNoDisponibleException(String message, String faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }
    
    public String getFaultInfo() {
        return faultInfo;
    }
}
