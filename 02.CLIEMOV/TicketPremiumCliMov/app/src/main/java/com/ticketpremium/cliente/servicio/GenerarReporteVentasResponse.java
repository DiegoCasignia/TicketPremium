
package com.ticketpremium.cliente.servicio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para generarReporteVentasResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="generarReporteVentasResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="reporteVentas" type="{http://servicio.monster.com/}reporteVentas" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "generarReporteVentasResponse", propOrder = {
    "reporteVentas"
})
public class GenerarReporteVentasResponse {

    protected ReporteVentas reporteVentas;

    /**
     * Obtiene el valor de la propiedad reporteVentas.
     * 
     * @return
     *     possible object is
     *     {@link ReporteVentas }
     *     
     */
    public ReporteVentas getReporteVentas() {
        return reporteVentas;
    }

    /**
     * Define el valor de la propiedad reporteVentas.
     * 
     * @param value
     *     allowed object is
     *     {@link ReporteVentas }
     *     
     */
    public void setReporteVentas(ReporteVentas value) {
        this.reporteVentas = value;
    }

}
