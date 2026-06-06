package com.monster.excepcion;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.ws.WebFault;

@WebFault(name = "SinDisponibilidad",
          targetNamespace = "http://servicio.monster.com/")
public class SinDisponibilidadException extends Exception {
    
    private String faultInfo;
    
    public SinDisponibilidadException(String message) {
        super(message);
        this.faultInfo = message;
    }
    
    public SinDisponibilidadException(String message, String faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }
    
    public String getFaultInfo() {
        return faultInfo;
    }
}
