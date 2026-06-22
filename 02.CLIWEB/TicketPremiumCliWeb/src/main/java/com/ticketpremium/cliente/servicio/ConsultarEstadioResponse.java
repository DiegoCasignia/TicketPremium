
package com.ticketpremium.cliente.servicio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para consultarEstadioResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="consultarEstadioResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="estadio" type="{http://servicio.monster.com/}estadio" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "consultarEstadioResponse", propOrder = {
    "estadio"
})
public class ConsultarEstadioResponse {

    protected Estadio estadio;

    /**
     * Obtiene el valor de la propiedad estadio.
     * 
     * @return
     *     possible object is
     *     {@link Estadio }
     *     
     */
    public Estadio getEstadio() {
        return estadio;
    }

    /**
     * Define el valor de la propiedad estadio.
     * 
     * @param value
     *     allowed object is
     *     {@link Estadio }
     *     
     */
    public void setEstadio(Estadio value) {
        this.estadio = value;
    }

}
