package com.monster.excepcion;

/**
 *
 * @author DiegoCasignia
 */

import jakarta.xml.ws.WebFault;

@WebFault(name = "PartidoNoEncontrado",
          targetNamespace = "http://servicio.monster.com/")
public class PartidoNoEncontradoException extends Exception {
    
    private String faultInfo;
    
    public PartidoNoEncontradoException(String message) {
        super(message);
        this.faultInfo = message;
    }
    
    public PartidoNoEncontradoException(String message, String faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }
    
    public String getFaultInfo() {
        return faultInfo;
    }
}