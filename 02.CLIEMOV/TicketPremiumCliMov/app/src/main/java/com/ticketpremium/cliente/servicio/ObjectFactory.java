
package com.ticketpremium.cliente.servicio;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.ticketpremium.cliente.servicio package. 
 * <p>An ObjectFactory allows you to programatically 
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

    private final static QName _CompraException_QNAME = new QName("http://servicio.monster.com/", "CompraException");
    private final static QName _PartidoNoEncontrado_QNAME = new QName("http://servicio.monster.com/", "PartidoNoEncontrado");
    private final static QName _SinDisponibilidad_QNAME = new QName("http://servicio.monster.com/", "SinDisponibilidad");
    private final static QName _Compra_QNAME = new QName("http://servicio.monster.com/", "compra");
    private final static QName _CompraRequest_QNAME = new QName("http://servicio.monster.com/", "compraRequest");
    private final static QName _ComprarBoletos_QNAME = new QName("http://servicio.monster.com/", "comprarBoletos");
    private final static QName _ComprarBoletosResponse_QNAME = new QName("http://servicio.monster.com/", "comprarBoletosResponse");
    private final static QName _ConsultarHistorialCompras_QNAME = new QName("http://servicio.monster.com/", "consultarHistorialCompras");
    private final static QName _ConsultarHistorialComprasResponse_QNAME = new QName("http://servicio.monster.com/", "consultarHistorialComprasResponse");
    private final static QName _ConsultarLocalidades_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidades");
    private final static QName _ConsultarLocalidadesResponse_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidadesResponse");
    private final static QName _ConsultarPartidosDisponibles_QNAME = new QName("http://servicio.monster.com/", "consultarPartidosDisponibles");
    private final static QName _ConsultarPartidosDisponiblesResponse_QNAME = new QName("http://servicio.monster.com/", "consultarPartidosDisponiblesResponse");
    private final static QName _DetalleCompra_QNAME = new QName("http://servicio.monster.com/", "detalleCompra");
    private final static QName _Factura_QNAME = new QName("http://servicio.monster.com/", "factura");
    private final static QName _GenerarReporteVentas_QNAME = new QName("http://servicio.monster.com/", "generarReporteVentas");
    private final static QName _GenerarReporteVentasResponse_QNAME = new QName("http://servicio.monster.com/", "generarReporteVentasResponse");
    private final static QName _LocalidadPartido_QNAME = new QName("http://servicio.monster.com/", "localidadPartido");
    private final static QName _PartidoFutbol_QNAME = new QName("http://servicio.monster.com/", "partidoFutbol");
    private final static QName _ReporteVentas_QNAME = new QName("http://servicio.monster.com/", "reporteVentas");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ticketpremium.cliente.servicio
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Compra }
     * 
     */
    public Compra createCompra() {
        return new Compra();
    }

    /**
     * Create an instance of {@link CompraRequest }
     * 
     */
    public CompraRequest createCompraRequest() {
        return new CompraRequest();
    }

    /**
     * Create an instance of {@link ComprarBoletos }
     * 
     */
    public ComprarBoletos createComprarBoletos() {
        return new ComprarBoletos();
    }

    /**
     * Create an instance of {@link ComprarBoletosResponse }
     * 
     */
    public ComprarBoletosResponse createComprarBoletosResponse() {
        return new ComprarBoletosResponse();
    }

    /**
     * Create an instance of {@link ConsultarHistorialCompras }
     * 
     */
    public ConsultarHistorialCompras createConsultarHistorialCompras() {
        return new ConsultarHistorialCompras();
    }

    /**
     * Create an instance of {@link ConsultarHistorialComprasResponse }
     * 
     */
    public ConsultarHistorialComprasResponse createConsultarHistorialComprasResponse() {
        return new ConsultarHistorialComprasResponse();
    }

    /**
     * Create an instance of {@link ConsultarLocalidades }
     * 
     */
    public ConsultarLocalidades createConsultarLocalidades() {
        return new ConsultarLocalidades();
    }

    /**
     * Create an instance of {@link ConsultarLocalidadesResponse }
     * 
     */
    public ConsultarLocalidadesResponse createConsultarLocalidadesResponse() {
        return new ConsultarLocalidadesResponse();
    }

    /**
     * Create an instance of {@link ConsultarPartidosDisponibles }
     * 
     */
    public ConsultarPartidosDisponibles createConsultarPartidosDisponibles() {
        return new ConsultarPartidosDisponibles();
    }

    /**
     * Create an instance of {@link ConsultarPartidosDisponiblesResponse }
     * 
     */
    public ConsultarPartidosDisponiblesResponse createConsultarPartidosDisponiblesResponse() {
        return new ConsultarPartidosDisponiblesResponse();
    }

    /**
     * Create an instance of {@link DetalleCompra }
     * 
     */
    public DetalleCompra createDetalleCompra() {
        return new DetalleCompra();
    }

    /**
     * Create an instance of {@link Factura }
     * 
     */
    public Factura createFactura() {
        return new Factura();
    }

    /**
     * Create an instance of {@link GenerarReporteVentas }
     * 
     */
    public GenerarReporteVentas createGenerarReporteVentas() {
        return new GenerarReporteVentas();
    }

    /**
     * Create an instance of {@link GenerarReporteVentasResponse }
     * 
     */
    public GenerarReporteVentasResponse createGenerarReporteVentasResponse() {
        return new GenerarReporteVentasResponse();
    }

    /**
     * Create an instance of {@link LocalidadPartido }
     * 
     */
    public LocalidadPartido createLocalidadPartido() {
        return new LocalidadPartido();
    }

    /**
     * Create an instance of {@link PartidoFutbol }
     * 
     */
    public PartidoFutbol createPartidoFutbol() {
        return new PartidoFutbol();
    }

    /**
     * Create an instance of {@link ReporteVentas }
     * 
     */
    public ReporteVentas createReporteVentas() {
        return new ReporteVentas();
    }

    /**
     * Create an instance of {@link LocalDateTime }
     * 
     */
    public LocalDateTime createLocalDateTime() {
        return new LocalDateTime();
    }

    /**
     * Create an instance of {@link ResumenLocalidad }
     * 
     */
    public ResumenLocalidad createResumenLocalidad() {
        return new ResumenLocalidad();
    }

    /**
     * Create an instance of {@link DetalleVenta }
     * 
     */
    public DetalleVenta createDetalleVenta() {
        return new DetalleVenta();
    }

    /**
     * Create an instance of {@link DetalleCompraRequest }
     * 
     */
    public DetalleCompraRequest createDetalleCompraRequest() {
        return new DetalleCompraRequest();
    }

    /**
     * Create an instance of {@link DetalleFactura }
     * 
     */
    public DetalleFactura createDetalleFactura() {
        return new DetalleFactura();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "CompraException")
    public JAXBElement<String> createCompraException(String value) {
        return new JAXBElement<String>(_CompraException_QNAME, String.class, null, value);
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
        return new JAXBElement<String>(_PartidoNoEncontrado_QNAME, String.class, null, value);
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
        return new JAXBElement<String>(_SinDisponibilidad_QNAME, String.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Compra }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Compra }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "compra")
    public JAXBElement<Compra> createCompra(Compra value) {
        return new JAXBElement<Compra>(_Compra_QNAME, Compra.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CompraRequest }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CompraRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "compraRequest")
    public JAXBElement<CompraRequest> createCompraRequest(CompraRequest value) {
        return new JAXBElement<CompraRequest>(_CompraRequest_QNAME, CompraRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ComprarBoletos }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ComprarBoletos }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "comprarBoletos")
    public JAXBElement<ComprarBoletos> createComprarBoletos(ComprarBoletos value) {
        return new JAXBElement<ComprarBoletos>(_ComprarBoletos_QNAME, ComprarBoletos.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ComprarBoletosResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ComprarBoletosResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "comprarBoletosResponse")
    public JAXBElement<ComprarBoletosResponse> createComprarBoletosResponse(ComprarBoletosResponse value) {
        return new JAXBElement<ComprarBoletosResponse>(_ComprarBoletosResponse_QNAME, ComprarBoletosResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarHistorialCompras }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarHistorialCompras }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarHistorialCompras")
    public JAXBElement<ConsultarHistorialCompras> createConsultarHistorialCompras(ConsultarHistorialCompras value) {
        return new JAXBElement<ConsultarHistorialCompras>(_ConsultarHistorialCompras_QNAME, ConsultarHistorialCompras.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarHistorialComprasResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarHistorialComprasResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarHistorialComprasResponse")
    public JAXBElement<ConsultarHistorialComprasResponse> createConsultarHistorialComprasResponse(ConsultarHistorialComprasResponse value) {
        return new JAXBElement<ConsultarHistorialComprasResponse>(_ConsultarHistorialComprasResponse_QNAME, ConsultarHistorialComprasResponse.class, null, value);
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
        return new JAXBElement<ConsultarLocalidades>(_ConsultarLocalidades_QNAME, ConsultarLocalidades.class, null, value);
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
        return new JAXBElement<ConsultarLocalidadesResponse>(_ConsultarLocalidadesResponse_QNAME, ConsultarLocalidadesResponse.class, null, value);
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
        return new JAXBElement<ConsultarPartidosDisponibles>(_ConsultarPartidosDisponibles_QNAME, ConsultarPartidosDisponibles.class, null, value);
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
        return new JAXBElement<ConsultarPartidosDisponiblesResponse>(_ConsultarPartidosDisponiblesResponse_QNAME, ConsultarPartidosDisponiblesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DetalleCompra }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DetalleCompra }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "detalleCompra")
    public JAXBElement<DetalleCompra> createDetalleCompra(DetalleCompra value) {
        return new JAXBElement<DetalleCompra>(_DetalleCompra_QNAME, DetalleCompra.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Factura }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Factura }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "factura")
    public JAXBElement<Factura> createFactura(Factura value) {
        return new JAXBElement<Factura>(_Factura_QNAME, Factura.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GenerarReporteVentas }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GenerarReporteVentas }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "generarReporteVentas")
    public JAXBElement<GenerarReporteVentas> createGenerarReporteVentas(GenerarReporteVentas value) {
        return new JAXBElement<GenerarReporteVentas>(_GenerarReporteVentas_QNAME, GenerarReporteVentas.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GenerarReporteVentasResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GenerarReporteVentasResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "generarReporteVentasResponse")
    public JAXBElement<GenerarReporteVentasResponse> createGenerarReporteVentasResponse(GenerarReporteVentasResponse value) {
        return new JAXBElement<GenerarReporteVentasResponse>(_GenerarReporteVentasResponse_QNAME, GenerarReporteVentasResponse.class, null, value);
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
        return new JAXBElement<LocalidadPartido>(_LocalidadPartido_QNAME, LocalidadPartido.class, null, value);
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
        return new JAXBElement<PartidoFutbol>(_PartidoFutbol_QNAME, PartidoFutbol.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ReporteVentas }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ReporteVentas }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "reporteVentas")
    public JAXBElement<ReporteVentas> createReporteVentas(ReporteVentas value) {
        return new JAXBElement<ReporteVentas>(_ReporteVentas_QNAME, ReporteVentas.class, null, value);
    }

}
