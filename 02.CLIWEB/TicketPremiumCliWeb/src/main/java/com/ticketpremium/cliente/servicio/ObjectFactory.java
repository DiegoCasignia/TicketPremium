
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
    private final static QName _ActualizarEstadio_QNAME = new QName("http://servicio.monster.com/", "actualizarEstadio");
    private final static QName _ActualizarEstadioResponse_QNAME = new QName("http://servicio.monster.com/", "actualizarEstadioResponse");
    private final static QName _ActualizarLocalidad_QNAME = new QName("http://servicio.monster.com/", "actualizarLocalidad");
    private final static QName _ActualizarLocalidadResponse_QNAME = new QName("http://servicio.monster.com/", "actualizarLocalidadResponse");
    private final static QName _ActualizarPartido_QNAME = new QName("http://servicio.monster.com/", "actualizarPartido");
    private final static QName _ActualizarPartidoResponse_QNAME = new QName("http://servicio.monster.com/", "actualizarPartidoResponse");
    private final static QName _ActualizarUsuario_QNAME = new QName("http://servicio.monster.com/", "actualizarUsuario");
    private final static QName _ActualizarUsuarioResponse_QNAME = new QName("http://servicio.monster.com/", "actualizarUsuarioResponse");
    private final static QName _Asiento_QNAME = new QName("http://servicio.monster.com/", "asiento");
    private final static QName _Compra_QNAME = new QName("http://servicio.monster.com/", "compra");
    private final static QName _CompraRequest_QNAME = new QName("http://servicio.monster.com/", "compraRequest");
    private final static QName _ComprarBoletos_QNAME = new QName("http://servicio.monster.com/", "comprarBoletos");
    private final static QName _ComprarBoletosResponse_QNAME = new QName("http://servicio.monster.com/", "comprarBoletosResponse");
    private final static QName _ConsultarAsientosOcupados_QNAME = new QName("http://servicio.monster.com/", "consultarAsientosOcupados");
    private final static QName _ConsultarAsientosOcupadosResponse_QNAME = new QName("http://servicio.monster.com/", "consultarAsientosOcupadosResponse");
    private final static QName _ConsultarAsientosPorLocalidad_QNAME = new QName("http://servicio.monster.com/", "consultarAsientosPorLocalidad");
    private final static QName _ConsultarAsientosPorLocalidadResponse_QNAME = new QName("http://servicio.monster.com/", "consultarAsientosPorLocalidadResponse");
    private final static QName _ConsultarEstadio_QNAME = new QName("http://servicio.monster.com/", "consultarEstadio");
    private final static QName _ConsultarEstadioResponse_QNAME = new QName("http://servicio.monster.com/", "consultarEstadioResponse");
    private final static QName _ConsultarEstadios_QNAME = new QName("http://servicio.monster.com/", "consultarEstadios");
    private final static QName _ConsultarEstadiosResponse_QNAME = new QName("http://servicio.monster.com/", "consultarEstadiosResponse");
    private final static QName _ConsultarHistorialCompras_QNAME = new QName("http://servicio.monster.com/", "consultarHistorialCompras");
    private final static QName _ConsultarHistorialComprasResponse_QNAME = new QName("http://servicio.monster.com/", "consultarHistorialComprasResponse");
    private final static QName _ConsultarLocalidades_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidades");
    private final static QName _ConsultarLocalidadesPorEstadio_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidadesPorEstadio");
    private final static QName _ConsultarLocalidadesPorEstadioResponse_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidadesPorEstadioResponse");
    private final static QName _ConsultarLocalidadesResponse_QNAME = new QName("http://servicio.monster.com/", "consultarLocalidadesResponse");
    private final static QName _ConsultarPartido_QNAME = new QName("http://servicio.monster.com/", "consultarPartido");
    private final static QName _ConsultarPartidoResponse_QNAME = new QName("http://servicio.monster.com/", "consultarPartidoResponse");
    private final static QName _ConsultarPartidosDisponibles_QNAME = new QName("http://servicio.monster.com/", "consultarPartidosDisponibles");
    private final static QName _ConsultarPartidosDisponiblesResponse_QNAME = new QName("http://servicio.monster.com/", "consultarPartidosDisponiblesResponse");
    private final static QName _ConsultarTodosLosPartidos_QNAME = new QName("http://servicio.monster.com/", "consultarTodosLosPartidos");
    private final static QName _ConsultarTodosLosPartidosResponse_QNAME = new QName("http://servicio.monster.com/", "consultarTodosLosPartidosResponse");
    private final static QName _ConsultarUsuario_QNAME = new QName("http://servicio.monster.com/", "consultarUsuario");
    private final static QName _ConsultarUsuarioResponse_QNAME = new QName("http://servicio.monster.com/", "consultarUsuarioResponse");
    private final static QName _ConsultarUsuarios_QNAME = new QName("http://servicio.monster.com/", "consultarUsuarios");
    private final static QName _ConsultarUsuariosResponse_QNAME = new QName("http://servicio.monster.com/", "consultarUsuariosResponse");
    private final static QName _DetalleCompra_QNAME = new QName("http://servicio.monster.com/", "detalleCompra");
    private final static QName _EliminarAsiento_QNAME = new QName("http://servicio.monster.com/", "eliminarAsiento");
    private final static QName _EliminarAsientoResponse_QNAME = new QName("http://servicio.monster.com/", "eliminarAsientoResponse");
    private final static QName _EliminarEstadio_QNAME = new QName("http://servicio.monster.com/", "eliminarEstadio");
    private final static QName _EliminarEstadioResponse_QNAME = new QName("http://servicio.monster.com/", "eliminarEstadioResponse");
    private final static QName _EliminarLocalidad_QNAME = new QName("http://servicio.monster.com/", "eliminarLocalidad");
    private final static QName _EliminarLocalidadResponse_QNAME = new QName("http://servicio.monster.com/", "eliminarLocalidadResponse");
    private final static QName _EliminarPartido_QNAME = new QName("http://servicio.monster.com/", "eliminarPartido");
    private final static QName _EliminarPartidoResponse_QNAME = new QName("http://servicio.monster.com/", "eliminarPartidoResponse");
    private final static QName _EliminarUsuario_QNAME = new QName("http://servicio.monster.com/", "eliminarUsuario");
    private final static QName _EliminarUsuarioResponse_QNAME = new QName("http://servicio.monster.com/", "eliminarUsuarioResponse");
    private final static QName _Estadio_QNAME = new QName("http://servicio.monster.com/", "estadio");
    private final static QName _Factura_QNAME = new QName("http://servicio.monster.com/", "factura");
    private final static QName _GenerarReporteVentas_QNAME = new QName("http://servicio.monster.com/", "generarReporteVentas");
    private final static QName _GenerarReporteVentasResponse_QNAME = new QName("http://servicio.monster.com/", "generarReporteVentasResponse");
    private final static QName _InsertarAsiento_QNAME = new QName("http://servicio.monster.com/", "insertarAsiento");
    private final static QName _InsertarAsientoResponse_QNAME = new QName("http://servicio.monster.com/", "insertarAsientoResponse");
    private final static QName _InsertarEstadio_QNAME = new QName("http://servicio.monster.com/", "insertarEstadio");
    private final static QName _InsertarEstadioResponse_QNAME = new QName("http://servicio.monster.com/", "insertarEstadioResponse");
    private final static QName _InsertarLocalidad_QNAME = new QName("http://servicio.monster.com/", "insertarLocalidad");
    private final static QName _InsertarLocalidadResponse_QNAME = new QName("http://servicio.monster.com/", "insertarLocalidadResponse");
    private final static QName _InsertarPartido_QNAME = new QName("http://servicio.monster.com/", "insertarPartido");
    private final static QName _InsertarPartidoResponse_QNAME = new QName("http://servicio.monster.com/", "insertarPartidoResponse");
    private final static QName _InsertarUsuario_QNAME = new QName("http://servicio.monster.com/", "insertarUsuario");
    private final static QName _InsertarUsuarioResponse_QNAME = new QName("http://servicio.monster.com/", "insertarUsuarioResponse");
    private final static QName _Localidad_QNAME = new QName("http://servicio.monster.com/", "localidad");
    private final static QName _LocalidadPartido_QNAME = new QName("http://servicio.monster.com/", "localidadPartido");
    private final static QName _PartidoFutbol_QNAME = new QName("http://servicio.monster.com/", "partidoFutbol");
    private final static QName _ReporteVentas_QNAME = new QName("http://servicio.monster.com/", "reporteVentas");
    private final static QName _Usuario_QNAME = new QName("http://servicio.monster.com/", "usuario");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.ticketpremium.cliente.servicio
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ActualizarEstadio }
     * 
     */
    public ActualizarEstadio createActualizarEstadio() {
        return new ActualizarEstadio();
    }

    /**
     * Create an instance of {@link ActualizarEstadioResponse }
     * 
     */
    public ActualizarEstadioResponse createActualizarEstadioResponse() {
        return new ActualizarEstadioResponse();
    }

    /**
     * Create an instance of {@link ActualizarLocalidad }
     * 
     */
    public ActualizarLocalidad createActualizarLocalidad() {
        return new ActualizarLocalidad();
    }

    /**
     * Create an instance of {@link ActualizarLocalidadResponse }
     * 
     */
    public ActualizarLocalidadResponse createActualizarLocalidadResponse() {
        return new ActualizarLocalidadResponse();
    }

    /**
     * Create an instance of {@link ActualizarPartido }
     * 
     */
    public ActualizarPartido createActualizarPartido() {
        return new ActualizarPartido();
    }

    /**
     * Create an instance of {@link ActualizarPartidoResponse }
     * 
     */
    public ActualizarPartidoResponse createActualizarPartidoResponse() {
        return new ActualizarPartidoResponse();
    }

    /**
     * Create an instance of {@link ActualizarUsuario }
     * 
     */
    public ActualizarUsuario createActualizarUsuario() {
        return new ActualizarUsuario();
    }

    /**
     * Create an instance of {@link ActualizarUsuarioResponse }
     * 
     */
    public ActualizarUsuarioResponse createActualizarUsuarioResponse() {
        return new ActualizarUsuarioResponse();
    }

    /**
     * Create an instance of {@link Asiento }
     * 
     */
    public Asiento createAsiento() {
        return new Asiento();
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
     * Create an instance of {@link ConsultarAsientosOcupados }
     * 
     */
    public ConsultarAsientosOcupados createConsultarAsientosOcupados() {
        return new ConsultarAsientosOcupados();
    }

    /**
     * Create an instance of {@link ConsultarAsientosOcupadosResponse }
     * 
     */
    public ConsultarAsientosOcupadosResponse createConsultarAsientosOcupadosResponse() {
        return new ConsultarAsientosOcupadosResponse();
    }

    /**
     * Create an instance of {@link ConsultarAsientosPorLocalidad }
     * 
     */
    public ConsultarAsientosPorLocalidad createConsultarAsientosPorLocalidad() {
        return new ConsultarAsientosPorLocalidad();
    }

    /**
     * Create an instance of {@link ConsultarAsientosPorLocalidadResponse }
     * 
     */
    public ConsultarAsientosPorLocalidadResponse createConsultarAsientosPorLocalidadResponse() {
        return new ConsultarAsientosPorLocalidadResponse();
    }

    /**
     * Create an instance of {@link ConsultarEstadio }
     * 
     */
    public ConsultarEstadio createConsultarEstadio() {
        return new ConsultarEstadio();
    }

    /**
     * Create an instance of {@link ConsultarEstadioResponse }
     * 
     */
    public ConsultarEstadioResponse createConsultarEstadioResponse() {
        return new ConsultarEstadioResponse();
    }

    /**
     * Create an instance of {@link ConsultarEstadios }
     * 
     */
    public ConsultarEstadios createConsultarEstadios() {
        return new ConsultarEstadios();
    }

    /**
     * Create an instance of {@link ConsultarEstadiosResponse }
     * 
     */
    public ConsultarEstadiosResponse createConsultarEstadiosResponse() {
        return new ConsultarEstadiosResponse();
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
     * Create an instance of {@link ConsultarLocalidadesPorEstadio }
     * 
     */
    public ConsultarLocalidadesPorEstadio createConsultarLocalidadesPorEstadio() {
        return new ConsultarLocalidadesPorEstadio();
    }

    /**
     * Create an instance of {@link ConsultarLocalidadesPorEstadioResponse }
     * 
     */
    public ConsultarLocalidadesPorEstadioResponse createConsultarLocalidadesPorEstadioResponse() {
        return new ConsultarLocalidadesPorEstadioResponse();
    }

    /**
     * Create an instance of {@link ConsultarLocalidadesResponse }
     * 
     */
    public ConsultarLocalidadesResponse createConsultarLocalidadesResponse() {
        return new ConsultarLocalidadesResponse();
    }

    /**
     * Create an instance of {@link ConsultarPartido }
     * 
     */
    public ConsultarPartido createConsultarPartido() {
        return new ConsultarPartido();
    }

    /**
     * Create an instance of {@link ConsultarPartidoResponse }
     * 
     */
    public ConsultarPartidoResponse createConsultarPartidoResponse() {
        return new ConsultarPartidoResponse();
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
     * Create an instance of {@link ConsultarTodosLosPartidos }
     * 
     */
    public ConsultarTodosLosPartidos createConsultarTodosLosPartidos() {
        return new ConsultarTodosLosPartidos();
    }

    /**
     * Create an instance of {@link ConsultarTodosLosPartidosResponse }
     * 
     */
    public ConsultarTodosLosPartidosResponse createConsultarTodosLosPartidosResponse() {
        return new ConsultarTodosLosPartidosResponse();
    }

    /**
     * Create an instance of {@link ConsultarUsuario }
     * 
     */
    public ConsultarUsuario createConsultarUsuario() {
        return new ConsultarUsuario();
    }

    /**
     * Create an instance of {@link ConsultarUsuarioResponse }
     * 
     */
    public ConsultarUsuarioResponse createConsultarUsuarioResponse() {
        return new ConsultarUsuarioResponse();
    }

    /**
     * Create an instance of {@link ConsultarUsuarios }
     * 
     */
    public ConsultarUsuarios createConsultarUsuarios() {
        return new ConsultarUsuarios();
    }

    /**
     * Create an instance of {@link ConsultarUsuariosResponse }
     * 
     */
    public ConsultarUsuariosResponse createConsultarUsuariosResponse() {
        return new ConsultarUsuariosResponse();
    }

    /**
     * Create an instance of {@link DetalleCompra }
     * 
     */
    public DetalleCompra createDetalleCompra() {
        return new DetalleCompra();
    }

    /**
     * Create an instance of {@link EliminarAsiento }
     * 
     */
    public EliminarAsiento createEliminarAsiento() {
        return new EliminarAsiento();
    }

    /**
     * Create an instance of {@link EliminarAsientoResponse }
     * 
     */
    public EliminarAsientoResponse createEliminarAsientoResponse() {
        return new EliminarAsientoResponse();
    }

    /**
     * Create an instance of {@link EliminarEstadio }
     * 
     */
    public EliminarEstadio createEliminarEstadio() {
        return new EliminarEstadio();
    }

    /**
     * Create an instance of {@link EliminarEstadioResponse }
     * 
     */
    public EliminarEstadioResponse createEliminarEstadioResponse() {
        return new EliminarEstadioResponse();
    }

    /**
     * Create an instance of {@link EliminarLocalidad }
     * 
     */
    public EliminarLocalidad createEliminarLocalidad() {
        return new EliminarLocalidad();
    }

    /**
     * Create an instance of {@link EliminarLocalidadResponse }
     * 
     */
    public EliminarLocalidadResponse createEliminarLocalidadResponse() {
        return new EliminarLocalidadResponse();
    }

    /**
     * Create an instance of {@link EliminarPartido }
     * 
     */
    public EliminarPartido createEliminarPartido() {
        return new EliminarPartido();
    }

    /**
     * Create an instance of {@link EliminarPartidoResponse }
     * 
     */
    public EliminarPartidoResponse createEliminarPartidoResponse() {
        return new EliminarPartidoResponse();
    }

    /**
     * Create an instance of {@link EliminarUsuario }
     * 
     */
    public EliminarUsuario createEliminarUsuario() {
        return new EliminarUsuario();
    }

    /**
     * Create an instance of {@link EliminarUsuarioResponse }
     * 
     */
    public EliminarUsuarioResponse createEliminarUsuarioResponse() {
        return new EliminarUsuarioResponse();
    }

    /**
     * Create an instance of {@link Estadio }
     * 
     */
    public Estadio createEstadio() {
        return new Estadio();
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
     * Create an instance of {@link InsertarAsiento }
     * 
     */
    public InsertarAsiento createInsertarAsiento() {
        return new InsertarAsiento();
    }

    /**
     * Create an instance of {@link InsertarAsientoResponse }
     * 
     */
    public InsertarAsientoResponse createInsertarAsientoResponse() {
        return new InsertarAsientoResponse();
    }

    /**
     * Create an instance of {@link InsertarEstadio }
     * 
     */
    public InsertarEstadio createInsertarEstadio() {
        return new InsertarEstadio();
    }

    /**
     * Create an instance of {@link InsertarEstadioResponse }
     * 
     */
    public InsertarEstadioResponse createInsertarEstadioResponse() {
        return new InsertarEstadioResponse();
    }

    /**
     * Create an instance of {@link InsertarLocalidad }
     * 
     */
    public InsertarLocalidad createInsertarLocalidad() {
        return new InsertarLocalidad();
    }

    /**
     * Create an instance of {@link InsertarLocalidadResponse }
     * 
     */
    public InsertarLocalidadResponse createInsertarLocalidadResponse() {
        return new InsertarLocalidadResponse();
    }

    /**
     * Create an instance of {@link InsertarPartido }
     * 
     */
    public InsertarPartido createInsertarPartido() {
        return new InsertarPartido();
    }

    /**
     * Create an instance of {@link InsertarPartidoResponse }
     * 
     */
    public InsertarPartidoResponse createInsertarPartidoResponse() {
        return new InsertarPartidoResponse();
    }

    /**
     * Create an instance of {@link InsertarUsuario }
     * 
     */
    public InsertarUsuario createInsertarUsuario() {
        return new InsertarUsuario();
    }

    /**
     * Create an instance of {@link InsertarUsuarioResponse }
     * 
     */
    public InsertarUsuarioResponse createInsertarUsuarioResponse() {
        return new InsertarUsuarioResponse();
    }

    /**
     * Create an instance of {@link Localidad }
     * 
     */
    public Localidad createLocalidad() {
        return new Localidad();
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
     * Create an instance of {@link Usuario }
     * 
     */
    public Usuario createUsuario() {
        return new Usuario();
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
     * Create an instance of {@link Amortizacion }
     * 
     */
    public Amortizacion createAmortizacion() {
        return new Amortizacion();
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
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarEstadio }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarEstadio }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarEstadio")
    public JAXBElement<ActualizarEstadio> createActualizarEstadio(ActualizarEstadio value) {
        return new JAXBElement<ActualizarEstadio>(_ActualizarEstadio_QNAME, ActualizarEstadio.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarEstadioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarEstadioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarEstadioResponse")
    public JAXBElement<ActualizarEstadioResponse> createActualizarEstadioResponse(ActualizarEstadioResponse value) {
        return new JAXBElement<ActualizarEstadioResponse>(_ActualizarEstadioResponse_QNAME, ActualizarEstadioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarLocalidad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarLocalidad }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarLocalidad")
    public JAXBElement<ActualizarLocalidad> createActualizarLocalidad(ActualizarLocalidad value) {
        return new JAXBElement<ActualizarLocalidad>(_ActualizarLocalidad_QNAME, ActualizarLocalidad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarLocalidadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarLocalidadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarLocalidadResponse")
    public JAXBElement<ActualizarLocalidadResponse> createActualizarLocalidadResponse(ActualizarLocalidadResponse value) {
        return new JAXBElement<ActualizarLocalidadResponse>(_ActualizarLocalidadResponse_QNAME, ActualizarLocalidadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarPartido }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarPartido }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarPartido")
    public JAXBElement<ActualizarPartido> createActualizarPartido(ActualizarPartido value) {
        return new JAXBElement<ActualizarPartido>(_ActualizarPartido_QNAME, ActualizarPartido.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarPartidoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarPartidoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarPartidoResponse")
    public JAXBElement<ActualizarPartidoResponse> createActualizarPartidoResponse(ActualizarPartidoResponse value) {
        return new JAXBElement<ActualizarPartidoResponse>(_ActualizarPartidoResponse_QNAME, ActualizarPartidoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarUsuario }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarUsuario }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarUsuario")
    public JAXBElement<ActualizarUsuario> createActualizarUsuario(ActualizarUsuario value) {
        return new JAXBElement<ActualizarUsuario>(_ActualizarUsuario_QNAME, ActualizarUsuario.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarUsuarioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarUsuarioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "actualizarUsuarioResponse")
    public JAXBElement<ActualizarUsuarioResponse> createActualizarUsuarioResponse(ActualizarUsuarioResponse value) {
        return new JAXBElement<ActualizarUsuarioResponse>(_ActualizarUsuarioResponse_QNAME, ActualizarUsuarioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Asiento }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Asiento }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "asiento")
    public JAXBElement<Asiento> createAsiento(Asiento value) {
        return new JAXBElement<Asiento>(_Asiento_QNAME, Asiento.class, null, value);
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
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosOcupados }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosOcupados }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarAsientosOcupados")
    public JAXBElement<ConsultarAsientosOcupados> createConsultarAsientosOcupados(ConsultarAsientosOcupados value) {
        return new JAXBElement<ConsultarAsientosOcupados>(_ConsultarAsientosOcupados_QNAME, ConsultarAsientosOcupados.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosOcupadosResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosOcupadosResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarAsientosOcupadosResponse")
    public JAXBElement<ConsultarAsientosOcupadosResponse> createConsultarAsientosOcupadosResponse(ConsultarAsientosOcupadosResponse value) {
        return new JAXBElement<ConsultarAsientosOcupadosResponse>(_ConsultarAsientosOcupadosResponse_QNAME, ConsultarAsientosOcupadosResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosPorLocalidad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosPorLocalidad }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarAsientosPorLocalidad")
    public JAXBElement<ConsultarAsientosPorLocalidad> createConsultarAsientosPorLocalidad(ConsultarAsientosPorLocalidad value) {
        return new JAXBElement<ConsultarAsientosPorLocalidad>(_ConsultarAsientosPorLocalidad_QNAME, ConsultarAsientosPorLocalidad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosPorLocalidadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarAsientosPorLocalidadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarAsientosPorLocalidadResponse")
    public JAXBElement<ConsultarAsientosPorLocalidadResponse> createConsultarAsientosPorLocalidadResponse(ConsultarAsientosPorLocalidadResponse value) {
        return new JAXBElement<ConsultarAsientosPorLocalidadResponse>(_ConsultarAsientosPorLocalidadResponse_QNAME, ConsultarAsientosPorLocalidadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarEstadio }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarEstadio }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarEstadio")
    public JAXBElement<ConsultarEstadio> createConsultarEstadio(ConsultarEstadio value) {
        return new JAXBElement<ConsultarEstadio>(_ConsultarEstadio_QNAME, ConsultarEstadio.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarEstadioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarEstadioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarEstadioResponse")
    public JAXBElement<ConsultarEstadioResponse> createConsultarEstadioResponse(ConsultarEstadioResponse value) {
        return new JAXBElement<ConsultarEstadioResponse>(_ConsultarEstadioResponse_QNAME, ConsultarEstadioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarEstadios }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarEstadios }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarEstadios")
    public JAXBElement<ConsultarEstadios> createConsultarEstadios(ConsultarEstadios value) {
        return new JAXBElement<ConsultarEstadios>(_ConsultarEstadios_QNAME, ConsultarEstadios.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarEstadiosResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarEstadiosResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarEstadiosResponse")
    public JAXBElement<ConsultarEstadiosResponse> createConsultarEstadiosResponse(ConsultarEstadiosResponse value) {
        return new JAXBElement<ConsultarEstadiosResponse>(_ConsultarEstadiosResponse_QNAME, ConsultarEstadiosResponse.class, null, value);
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
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidadesPorEstadio }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidadesPorEstadio }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarLocalidadesPorEstadio")
    public JAXBElement<ConsultarLocalidadesPorEstadio> createConsultarLocalidadesPorEstadio(ConsultarLocalidadesPorEstadio value) {
        return new JAXBElement<ConsultarLocalidadesPorEstadio>(_ConsultarLocalidadesPorEstadio_QNAME, ConsultarLocalidadesPorEstadio.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidadesPorEstadioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarLocalidadesPorEstadioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarLocalidadesPorEstadioResponse")
    public JAXBElement<ConsultarLocalidadesPorEstadioResponse> createConsultarLocalidadesPorEstadioResponse(ConsultarLocalidadesPorEstadioResponse value) {
        return new JAXBElement<ConsultarLocalidadesPorEstadioResponse>(_ConsultarLocalidadesPorEstadioResponse_QNAME, ConsultarLocalidadesPorEstadioResponse.class, null, value);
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
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarPartido }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarPartido }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarPartido")
    public JAXBElement<ConsultarPartido> createConsultarPartido(ConsultarPartido value) {
        return new JAXBElement<ConsultarPartido>(_ConsultarPartido_QNAME, ConsultarPartido.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarPartidoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarPartidoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarPartidoResponse")
    public JAXBElement<ConsultarPartidoResponse> createConsultarPartidoResponse(ConsultarPartidoResponse value) {
        return new JAXBElement<ConsultarPartidoResponse>(_ConsultarPartidoResponse_QNAME, ConsultarPartidoResponse.class, null, value);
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
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarTodosLosPartidos }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarTodosLosPartidos }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarTodosLosPartidos")
    public JAXBElement<ConsultarTodosLosPartidos> createConsultarTodosLosPartidos(ConsultarTodosLosPartidos value) {
        return new JAXBElement<ConsultarTodosLosPartidos>(_ConsultarTodosLosPartidos_QNAME, ConsultarTodosLosPartidos.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarTodosLosPartidosResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarTodosLosPartidosResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarTodosLosPartidosResponse")
    public JAXBElement<ConsultarTodosLosPartidosResponse> createConsultarTodosLosPartidosResponse(ConsultarTodosLosPartidosResponse value) {
        return new JAXBElement<ConsultarTodosLosPartidosResponse>(_ConsultarTodosLosPartidosResponse_QNAME, ConsultarTodosLosPartidosResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarUsuario }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarUsuario }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarUsuario")
    public JAXBElement<ConsultarUsuario> createConsultarUsuario(ConsultarUsuario value) {
        return new JAXBElement<ConsultarUsuario>(_ConsultarUsuario_QNAME, ConsultarUsuario.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarUsuarioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarUsuarioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarUsuarioResponse")
    public JAXBElement<ConsultarUsuarioResponse> createConsultarUsuarioResponse(ConsultarUsuarioResponse value) {
        return new JAXBElement<ConsultarUsuarioResponse>(_ConsultarUsuarioResponse_QNAME, ConsultarUsuarioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarUsuarios }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarUsuarios }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarUsuarios")
    public JAXBElement<ConsultarUsuarios> createConsultarUsuarios(ConsultarUsuarios value) {
        return new JAXBElement<ConsultarUsuarios>(_ConsultarUsuarios_QNAME, ConsultarUsuarios.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultarUsuariosResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultarUsuariosResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "consultarUsuariosResponse")
    public JAXBElement<ConsultarUsuariosResponse> createConsultarUsuariosResponse(ConsultarUsuariosResponse value) {
        return new JAXBElement<ConsultarUsuariosResponse>(_ConsultarUsuariosResponse_QNAME, ConsultarUsuariosResponse.class, null, value);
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
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarAsiento }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarAsiento }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarAsiento")
    public JAXBElement<EliminarAsiento> createEliminarAsiento(EliminarAsiento value) {
        return new JAXBElement<EliminarAsiento>(_EliminarAsiento_QNAME, EliminarAsiento.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarAsientoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarAsientoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarAsientoResponse")
    public JAXBElement<EliminarAsientoResponse> createEliminarAsientoResponse(EliminarAsientoResponse value) {
        return new JAXBElement<EliminarAsientoResponse>(_EliminarAsientoResponse_QNAME, EliminarAsientoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarEstadio }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarEstadio }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarEstadio")
    public JAXBElement<EliminarEstadio> createEliminarEstadio(EliminarEstadio value) {
        return new JAXBElement<EliminarEstadio>(_EliminarEstadio_QNAME, EliminarEstadio.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarEstadioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarEstadioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarEstadioResponse")
    public JAXBElement<EliminarEstadioResponse> createEliminarEstadioResponse(EliminarEstadioResponse value) {
        return new JAXBElement<EliminarEstadioResponse>(_EliminarEstadioResponse_QNAME, EliminarEstadioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarLocalidad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarLocalidad }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarLocalidad")
    public JAXBElement<EliminarLocalidad> createEliminarLocalidad(EliminarLocalidad value) {
        return new JAXBElement<EliminarLocalidad>(_EliminarLocalidad_QNAME, EliminarLocalidad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarLocalidadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarLocalidadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarLocalidadResponse")
    public JAXBElement<EliminarLocalidadResponse> createEliminarLocalidadResponse(EliminarLocalidadResponse value) {
        return new JAXBElement<EliminarLocalidadResponse>(_EliminarLocalidadResponse_QNAME, EliminarLocalidadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarPartido }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarPartido }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarPartido")
    public JAXBElement<EliminarPartido> createEliminarPartido(EliminarPartido value) {
        return new JAXBElement<EliminarPartido>(_EliminarPartido_QNAME, EliminarPartido.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarPartidoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarPartidoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarPartidoResponse")
    public JAXBElement<EliminarPartidoResponse> createEliminarPartidoResponse(EliminarPartidoResponse value) {
        return new JAXBElement<EliminarPartidoResponse>(_EliminarPartidoResponse_QNAME, EliminarPartidoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarUsuario }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarUsuario }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarUsuario")
    public JAXBElement<EliminarUsuario> createEliminarUsuario(EliminarUsuario value) {
        return new JAXBElement<EliminarUsuario>(_EliminarUsuario_QNAME, EliminarUsuario.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarUsuarioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarUsuarioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "eliminarUsuarioResponse")
    public JAXBElement<EliminarUsuarioResponse> createEliminarUsuarioResponse(EliminarUsuarioResponse value) {
        return new JAXBElement<EliminarUsuarioResponse>(_EliminarUsuarioResponse_QNAME, EliminarUsuarioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Estadio }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Estadio }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "estadio")
    public JAXBElement<Estadio> createEstadio(Estadio value) {
        return new JAXBElement<Estadio>(_Estadio_QNAME, Estadio.class, null, value);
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
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarAsiento }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarAsiento }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarAsiento")
    public JAXBElement<InsertarAsiento> createInsertarAsiento(InsertarAsiento value) {
        return new JAXBElement<InsertarAsiento>(_InsertarAsiento_QNAME, InsertarAsiento.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarAsientoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarAsientoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarAsientoResponse")
    public JAXBElement<InsertarAsientoResponse> createInsertarAsientoResponse(InsertarAsientoResponse value) {
        return new JAXBElement<InsertarAsientoResponse>(_InsertarAsientoResponse_QNAME, InsertarAsientoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarEstadio }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarEstadio }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarEstadio")
    public JAXBElement<InsertarEstadio> createInsertarEstadio(InsertarEstadio value) {
        return new JAXBElement<InsertarEstadio>(_InsertarEstadio_QNAME, InsertarEstadio.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarEstadioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarEstadioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarEstadioResponse")
    public JAXBElement<InsertarEstadioResponse> createInsertarEstadioResponse(InsertarEstadioResponse value) {
        return new JAXBElement<InsertarEstadioResponse>(_InsertarEstadioResponse_QNAME, InsertarEstadioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarLocalidad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarLocalidad }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarLocalidad")
    public JAXBElement<InsertarLocalidad> createInsertarLocalidad(InsertarLocalidad value) {
        return new JAXBElement<InsertarLocalidad>(_InsertarLocalidad_QNAME, InsertarLocalidad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarLocalidadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarLocalidadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarLocalidadResponse")
    public JAXBElement<InsertarLocalidadResponse> createInsertarLocalidadResponse(InsertarLocalidadResponse value) {
        return new JAXBElement<InsertarLocalidadResponse>(_InsertarLocalidadResponse_QNAME, InsertarLocalidadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarPartido }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarPartido }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarPartido")
    public JAXBElement<InsertarPartido> createInsertarPartido(InsertarPartido value) {
        return new JAXBElement<InsertarPartido>(_InsertarPartido_QNAME, InsertarPartido.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarPartidoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarPartidoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarPartidoResponse")
    public JAXBElement<InsertarPartidoResponse> createInsertarPartidoResponse(InsertarPartidoResponse value) {
        return new JAXBElement<InsertarPartidoResponse>(_InsertarPartidoResponse_QNAME, InsertarPartidoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarUsuario }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarUsuario }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarUsuario")
    public JAXBElement<InsertarUsuario> createInsertarUsuario(InsertarUsuario value) {
        return new JAXBElement<InsertarUsuario>(_InsertarUsuario_QNAME, InsertarUsuario.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InsertarUsuarioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InsertarUsuarioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "insertarUsuarioResponse")
    public JAXBElement<InsertarUsuarioResponse> createInsertarUsuarioResponse(InsertarUsuarioResponse value) {
        return new JAXBElement<InsertarUsuarioResponse>(_InsertarUsuarioResponse_QNAME, InsertarUsuarioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Localidad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Localidad }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "localidad")
    public JAXBElement<Localidad> createLocalidad(Localidad value) {
        return new JAXBElement<Localidad>(_Localidad_QNAME, Localidad.class, null, value);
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

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Usuario }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Usuario }{@code >}
     */
    @XmlElementDecl(namespace = "http://servicio.monster.com/", name = "usuario")
    public JAXBElement<Usuario> createUsuario(Usuario value) {
        return new JAXBElement<Usuario>(_Usuario_QNAME, Usuario.class, null, value);
    }

}
