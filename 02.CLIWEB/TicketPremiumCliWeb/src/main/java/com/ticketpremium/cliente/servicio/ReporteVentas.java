
package com.ticketpremium.cliente.servicio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para reporteVentas complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="reporteVentas"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="partido" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fecha" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="resumenLocalidades" type="{http://servicio.monster.com/}resumenLocalidad" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="detalleVentas" type="{http://servicio.monster.com/}detalleVenta" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="totalVendidos" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="totalRecaudado" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "reporteVentas", propOrder = {
    "partido",
    "fecha",
    "resumenLocalidades",
    "detalleVentas",
    "totalVendidos",
    "totalRecaudado"
})
public class ReporteVentas {

    protected String partido;
    protected String fecha;
    @XmlElement(nillable = true)
    protected List<ResumenLocalidad> resumenLocalidades;
    @XmlElement(nillable = true)
    protected List<DetalleVenta> detalleVentas;
    protected Integer totalVendidos;
    protected BigDecimal totalRecaudado;

    /**
     * Obtiene el valor de la propiedad partido.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartido() {
        return partido;
    }

    /**
     * Define el valor de la propiedad partido.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartido(String value) {
        this.partido = value;
    }

    /**
     * Obtiene el valor de la propiedad fecha.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Define el valor de la propiedad fecha.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFecha(String value) {
        this.fecha = value;
    }

    /**
     * Gets the value of the resumenLocalidades property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the resumenLocalidades property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getResumenLocalidades().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ResumenLocalidad }
     * 
     * 
     */
    public List<ResumenLocalidad> getResumenLocalidades() {
        if (resumenLocalidades == null) {
            resumenLocalidades = new ArrayList<ResumenLocalidad>();
        }
        return this.resumenLocalidades;
    }

    /**
     * Gets the value of the detalleVentas property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the detalleVentas property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDetalleVentas().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DetalleVenta }
     * 
     * 
     */
    public List<DetalleVenta> getDetalleVentas() {
        if (detalleVentas == null) {
            detalleVentas = new ArrayList<DetalleVenta>();
        }
        return this.detalleVentas;
    }

    /**
     * Obtiene el valor de la propiedad totalVendidos.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getTotalVendidos() {
        return totalVendidos;
    }

    /**
     * Define el valor de la propiedad totalVendidos.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setTotalVendidos(Integer value) {
        this.totalVendidos = value;
    }

    /**
     * Obtiene el valor de la propiedad totalRecaudado.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalRecaudado() {
        return totalRecaudado;
    }

    /**
     * Define el valor de la propiedad totalRecaudado.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalRecaudado(BigDecimal value) {
        this.totalRecaudado = value;
    }

}
