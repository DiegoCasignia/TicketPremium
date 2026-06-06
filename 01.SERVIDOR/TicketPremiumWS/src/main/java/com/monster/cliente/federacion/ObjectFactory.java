
package com.monster.cliente;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.monster.cliente package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _LocalidadNoDisponible_QNAME = new QName("http://servicio.monster.com/", "LocalidadNoDisponible");
    private static final QName _PartidoNoEncontrado_QNAME = new QName("http://servicio.monster.com/", "PartidoNoEncontrado");
    private static final QName _SinDisponibilidad_QNAME = new QName("http://servicio.monster.com/", "SinDisponibilidad");
    private static final QName _ConsultarLocalidades_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidades");
    private static final QName _ConsultarLocalidadesResponse_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidadesResponse");
    private static final QName _ConsultarPartidosDisponibles_QNAME = new QName("http://servicio.monster.com/", "consultarPartidosDisponibles");
    private static final QName _ConsultarPartidosDisponiblesResponse_QNAME = new QName("http://servicio.monster.com/", "consultarPartidosDisponiblesResponse");
    private static final QName _DecrementarDisponibilidad_QNAME = new QName("http://servicio.monster.com/", "decrementarDisponibilidad");
    private static final QName _DecrementarDisponibilidadResponse_QNAME = new QName("http://servicio.monster.com/", "decrementarDisponibilidadResponse");
    private static final QName _LocalidadPartido_QNAME = new QName("http://servicio.monster.com/", "localidadPartido");
    private static final QName _PartidoFutbol_QNAME = new QName("http://servicio.monster.com/", "partidoFutbol");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.monster.cliente
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConsultarLocalidades }
     * 
     * @return
     *     the new instance of {@link ConsultarLocalidades }
     */
    public ConsultarLocalidades createConsultarLocalidades() {
        return new ConsultarLocalidades();
    }

    /**
     * Create an instance of {@link ConsultarLocalidadesResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarLocalidadesResponse }
     */
    public ConsultarLocalidadesResponse createConsultarLocalidadesResponse() {
        return new ConsultarLocalidadesResponse();
    }

    /**
     * Create an instance of {@link ConsultarPartidosDisponibles }
     * 
     * @return
     *     the new instance of {@link ConsultarPartidosDisponibles }
     */
    public ConsultarPartidosDisponibles createConsultarPartidosDisponibles() {
        return new ConsultarPartidosDisponibles();
    }

    /**
     * Create an instance of {@link ConsultarPartidosDisponiblesResponse }
     * 
     * @return
     *     the new instance of {@link ConsultarPartidosDisponiblesResponse }
     */
    public ConsultarPartidosDisponiblesResponse createConsultarPartidosDisponiblesResponse() {
        return new ConsultarPartidosDisponiblesResponse();
    }

    /**
     * Create an instance of {@link DecrementarDisponibilidad }
     * 
     * @return
     *     the new instance of {@link DecrementarDisponibilidad }
     */
    public DecrementarDisponibilidad createDecrementarDisponibilidad() {
        return new DecrementarDisponibilidad();
    }

    /**
     * Create an instance of {@link DecrementarDisponibilidadResponse }
     * 
     * @return
     *     the new instance of {@link DecrementarDisponibilidadResponse }
     */
    public DecrementarDisponibilidadResponse createDecrementarDisponibilidadResponse() {
        return new DecrementarDisponibilidadResponse();
    }

    /**
     * Create an instance of {@link LocalidadPartido }
     * 
     * @return
     *     the new instance of {@link LocalidadPartido }
     */
    public LocalidadPartido createLocalidadPartido() {
        return new LocalidadPartido();
    }

    /**
     * Create an instance of {@link PartidoFutbol }
     * 
     * @return
     *     the new instance of {@link PartidoFutbol }
     */
    public PartidoFutbol createPartidoFutbol() {
        return new PartidoFutbol();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "LocalidadNoDisponible")
    public JAXBElement<String> createLocalidadNoDisponible(String value) {
        return new JAXBElement<>(_LocalidadNoDisponible_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "PartidoNoEncontrado")
    public JAXBElement<String> createPartidoNoEncontrado(String value) {
        return new JAXBElement<>(_PartidoNoEncontrado_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "SinDisponibilidad")
    public JAXBElement<String> createSinDisponibilidad(String value) {
        return new JAXBElement<>(_SinDisponibilidad_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidades }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidades }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarLocalidades")
    public JAXBElement<ConsultarLocalidades> createConsultarLocalidades(ConsultarLocalidades value) {
        return new JAXBElement<>(_ConsultarLocalidades_QNAME, ConsultarLocalidades.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidadesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidadesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarLocalidadesResponse")
    public JAXBElement<ConsultarLocalidadesResponse> createConsultarLocalidadesResponse(ConsultarLocalidadesResponse value) {
        return new JAXBElement<>(_ConsultarLocalidadesResponse_QNAME, ConsultarLocalidadesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarPartidosDisponibles }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarPartidosDisponibles }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarPartidosDisponibles")
    public JAXBElement<ConsultarPartidosDisponibles> createConsultarPartidosDisponibles(ConsultarPartidosDisponibles value) {
        return new JAXBElement<>(_ConsultarPartidosDisponibles_QNAME, ConsultarPartidosDisponibles.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarPartidosDisponiblesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarPartidosDisponiblesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarPartidosDisponiblesResponse")
    public JAXBElement<ConsultarPartidosDisponiblesResponse> createConsultarPartidosDisponiblesResponse(ConsultarPartidosDisponiblesResponse value) {
        return new JAXBElement<>(_ConsultarPartidosDisponiblesResponse_QNAME, ConsultarPartidosDisponiblesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DecrementarDisponibilidad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DecrementarDisponibilidad }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "decrementarDisponibilidad")
    public JAXBElement<DecrementarDisponibilidad> createDecrementarDisponibilidad(DecrementarDisponibilidad value) {
        return new JAXBElement<>(_DecrementarDisponibilidad_QNAME, DecrementarDisponibilidad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DecrementarDisponibilidadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DecrementarDisponibilidadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "decrementarDisponibilidadResponse")
    public JAXBElement<DecrementarDisponibilidadResponse> createDecrementarDisponibilidadResponse(DecrementarDisponibilidadResponse value) {
        return new JAXBElement<>(_DecrementarDisponibilidadResponse_QNAME, DecrementarDisponibilidadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LocalidadPartido }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LocalidadPartido }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "localidadPartido")
    public JAXBElement<LocalidadPartido> createLocalidadPartido(LocalidadPartido value) {
        return new JAXBElement<>(_LocalidadPartido_QNAME, LocalidadPartido.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PartidoFutbol }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PartidoFutbol }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "partidoFutbol")
    public JAXBElement<PartidoFutbol> createPartidoFutbol(PartidoFutbol value) {
        return new JAXBElement<>(_PartidoFutbol_QNAME, PartidoFutbol.class, null, value);
    }

}
