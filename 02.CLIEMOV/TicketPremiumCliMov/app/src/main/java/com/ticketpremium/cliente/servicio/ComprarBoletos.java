
package com.ticketpremium.cliente.servicio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para comprarBoletos complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="comprarBoletos"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="compraRequest" type="{http://servicio.monster.com/}compraRequest" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "comprarBoletos", propOrder = {
    "compraRequest"
})
public class ComprarBoletos {

    protected CompraRequest compraRequest;

    /**
     * Obtiene el valor de la propiedad compraRequest.
     * 
     * @return
     *     possible object is
     *     {@link CompraRequest }
     *     
     */
    public CompraRequest getCompraRequest() {
        return compraRequest;
    }

    /**
     * Define el valor de la propiedad compraRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link CompraRequest }
     *     
     */
    public void setCompraRequest(CompraRequest value) {
        this.compraRequest = value;
    }

}
