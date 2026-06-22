package com.monster.cliente;

/**
 *
 * @author DiegoCasignia
 */
import com.monster.cliente.FederacionService;
import com.monster.cliente.FederacionService_Service;
import com.monster.cliente.LocalidadNoDisponibleException;
import com.monster.cliente.LocalidadPartido;
import com.monster.cliente.PartidoFutbol;
import com.monster.cliente.PartidoNoEncontradoException;
import com.monster.cliente.SinDisponibilidadException;
import jakarta.xml.ws.BindingProvider;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.datatype.XMLGregorianCalendar;

/**
 * Cliente SOAP para consumir el Web Service de la Federación de Fútbol. Utiliza
 * las clases generadas por wsimport en el paquete com.monster.cliente.
 */
public class FederacionServiceClient {

    private static final Logger LOGGER = Logger.getLogger(FederacionServiceClient.class.getName());

    // URL del WSDL de la Federación
    private static final String FEDERACION_WSDL_URL
            = "http://localhost:8080/FederacionFutbolWS/FederacionService?wsdl";

    // Endpoint del servicio
    private static final String ENDPOINT_ADDRESS
            = "http://localhost:8080/FederacionFutbolWS/FederacionService";

    // Timeout de conexión en milisegundos
    private static final int CONNECTION_TIMEOUT = 10000;
    private static final int REQUEST_TIMEOUT = 15000;

    // Proxy del servicio web de Federación
    private FederacionService federacionService;

    // Formateador de fechas
    private static final DateTimeFormatter FORMATTER
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public FederacionServiceClient() {
        inicializarCliente();
    }

    /**
     * Inicializa el cliente SOAP usando las clases generadas por wsimport
     */
    private void inicializarCliente() {
        try {
            LOGGER.info("Inicializando cliente SOAP para Federación...");

            // Crear el servicio desde el WSDL
            URL wsdlURL = new URL(FEDERACION_WSDL_URL);
            FederacionService_Service service = new FederacionService_Service(wsdlURL);

            // Obtener el puerto del servicio
            federacionService = service.getFederacionServicePort();

            // Configurar timeouts y endpoint
            BindingProvider bindingProvider = (BindingProvider) federacionService;
            bindingProvider.getRequestContext().put(
                    BindingProvider.ENDPOINT_ADDRESS_PROPERTY,
                    ENDPOINT_ADDRESS
            );

            // Configurar timeouts
            bindingProvider.getRequestContext().put(
                    "com.sun.xml.ws.connect.timeout", CONNECTION_TIMEOUT);
            bindingProvider.getRequestContext().put(
                    "com.sun.xml.ws.request.timeout", REQUEST_TIMEOUT);
            bindingProvider.getRequestContext().put(
                    "com.sun.xml.internal.ws.connect.timeout", CONNECTION_TIMEOUT);
            bindingProvider.getRequestContext().put(
                    "com.sun.xml.internal.ws.request.timeout", REQUEST_TIMEOUT);

            LOGGER.info("Cliente SOAP de Federación inicializado correctamente");

        } catch (MalformedURLException e) {
            LOGGER.log(Level.SEVERE, "URL del WSDL inválida: " + FEDERACION_WSDL_URL, e);
            throw new RuntimeException("Error al inicializar cliente SOAP: URL inválida", e);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al inicializar cliente SOAP", e);
            throw new RuntimeException("Error al inicializar cliente SOAP: " + e.getMessage(), e);
        }
    }

    /**
     * Consulta los partidos disponibles desde la Federación. Convierte los
     * objetos del WS de Federación a objetos del modelo de TicketPremium.
     */
    public List<com.monster.modelo.PartidoFutbol> consultarPartidosDisponibles() {
        LOGGER.info("Solicitando partidos disponibles a la Federación...");

        List<com.monster.modelo.PartidoFutbol> partidosTicket = new ArrayList<>();

        try {
            // Llamada real al Web Service de Federación
            List<PartidoFutbol> partidosWS = federacionService.consultarPartidosDisponibles();

            if (partidosWS != null) {
                // Convertir cada partido del WS al modelo de TicketPremium
                for (PartidoFutbol partidoWS : partidosWS) {
                    com.monster.modelo.PartidoFutbol partido = convertirPartido(partidoWS);

                    // Obtener localidades para este partido
                    try {
                        List<com.monster.modelo.LocalidadPartido> localidades
                                = consultarLocalidadesInterno(partido.getCodigo());
                        partido.setLocalidades(localidades);
                    } catch (Exception e) {
                        LOGGER.log(Level.WARNING,
                                "No se pudieron obtener localidades para partido " + partido.getCodigo(), e);
                        partido.setLocalidades(new ArrayList<>());
                    }

                    partidosTicket.add(partido);
                }
            }

            LOGGER.log(Level.INFO, "Partidos obtenidos exitosamente: {0}", partidosTicket.size());

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al consultar partidos a la Federación", e);
            throw new RuntimeException("Error de comunicación con Federación: " + e.getMessage(), e);
        }

        return partidosTicket;
    }

    /**
     * Consulta las localidades disponibles para un partido específico. Método
     * público que utiliza el modelo de TicketPremium.
     */
    public List<com.monster.modelo.LocalidadPartido> consultarLocalidades(Integer codigoPartido) {
        LOGGER.log(Level.INFO, "Solicitando localidades para partido {0}", codigoPartido);
        return consultarLocalidadesInterno(codigoPartido);
    }

    /**
     * Método interno para consultar localidades desde el WS
     */
    private List<com.monster.modelo.LocalidadPartido> consultarLocalidadesInterno(
            Integer codigoPartido) {

        List<com.monster.modelo.LocalidadPartido> localidadesTicket = new ArrayList<>();

        try {
            List<LocalidadPartido> localidadesWS
                    = federacionService.consultarLocalidades(codigoPartido);

            if (localidadesWS != null) {
                for (LocalidadPartido localidadWS : localidadesWS) {
                    com.monster.modelo.LocalidadPartido localidad
                            = convertirLocalidad(localidadWS);
                    localidadesTicket.add(localidad);
                }
            }

            LOGGER.log(Level.FINE, "Localidades obtenidas para partido {0}: {1}",
                    new Object[]{codigoPartido, localidadesTicket.size()});

        } catch (PartidoNoEncontradoException e) {
            LOGGER.log(Level.WARNING, "Partido no encontrado: " + codigoPartido);
            LOGGER.log(Level.WARNING, "Mensaje de fallo: " + e.getFaultInfo());
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al consultar localidades para partido " + codigoPartido, e);
            throw new RuntimeException("Error al consultar localidades: " + e.getMessage(), e);
        }

        return localidadesTicket;
    }

    /**
     * Solicita decrementar la disponibilidad de boletos en la Federación.
     *
     * @param codigoPartido Código del partido
     * @param codigoLocalidad Código de la localidad
     * @param cantidad Cantidad de boletos a decrementar
     * @return true si se decrementó correctamente
     * @throws RuntimeException con mensaje específico si hay error
     */
    public boolean decrementarDisponibilidad(Integer codigoPartido,
            String codigoLocalidad,
            int cantidad) {
        LOGGER.log(Level.INFO,
                "Solicitando decrementar: Partido={0}, Localidad={1}, Cantidad={2}",
                new Object[]{codigoPartido, codigoLocalidad, cantidad});

        try {
            boolean resultado = federacionService.decrementarDisponibilidad(
                    codigoPartido, codigoLocalidad, cantidad);

            LOGGER.log(Level.INFO, "Resultado decremento: {0}", resultado);
            return resultado;

        } catch (PartidoNoEncontradoException e) {
            String mensaje = e.getFaultInfo() != null
                    ? e.getFaultInfo() : "Partido no encontrado";
            LOGGER.log(Level.SEVERE, mensaje + ": " + codigoPartido, e);
            throw new RuntimeException(mensaje, e);

        } catch (LocalidadNoDisponibleException e) {
            String mensaje = e.getFaultInfo() != null
                    ? e.getFaultInfo() : "Localidad no disponible";
            LOGGER.log(Level.SEVERE, mensaje + ": " + codigoLocalidad, e);
            throw new RuntimeException(mensaje, e);

        } catch (SinDisponibilidadException e) {
            String mensaje = e.getFaultInfo() != null
                    ? e.getFaultInfo() : "Sin disponibilidad suficiente";
            LOGGER.log(Level.SEVERE, mensaje, e);
            throw new RuntimeException(mensaje, e);

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error inesperado al decrementar disponibilidad", e);
            throw new RuntimeException("Error al decrementar disponibilidad: " + e.getMessage(), e);
        }
    }

    /**
     * Reconecta el cliente SOAP (útil si hay problemas de conexión)
     */
    public void reconectar() {
        LOGGER.info("Reconectando cliente SOAP...");
        inicializarCliente();
    }

    // ==================== MÉTODOS DE CONVERSIÓN ====================
    /**
     * Convierte un objeto PartidoFutbol del WS
     * (com.monster.cliente.PartidoFutbol) al modelo de TicketPremium
     * (com.ticketpremium.modelo.PartidoFutbol)
     */
    private com.monster.modelo.PartidoFutbol convertirPartido(PartidoFutbol partidoWS) {
        com.monster.modelo.PartidoFutbol partido
                = new com.monster.modelo.PartidoFutbol();

        partido.setCodigo(partidoWS.getCodigo());
        partido.setEquipoLocal(partidoWS.getEquipoLocal());
        partido.setEquipoVisitante(partidoWS.getEquipoVisitante());
        partido.setLugar(partidoWS.getLugar());

        // Convertir fecha desde String
        if (partidoWS.getFechaStr() != null && !partidoWS.getFechaStr().isEmpty()) {
            try {
                java.time.LocalDateTime fecha = java.time.LocalDateTime.parse(
                        partidoWS.getFechaStr(),
                        java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
                );
                partido.setFecha(fecha);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Error al parsear fecha: " + partidoWS.getFechaStr(), e);
                partido.setFecha(java.time.LocalDateTime.now());
            }
        } else {
            partido.setFecha(java.time.LocalDateTime.now());
        }

        return partido;
    }

    /**
     * Convierte un objeto LocalidadPartido del WS
     * (com.monster.cliente.LocalidadPartido) al modelo de TicketPremium
     * (com.ticketpremium.modelo.LocalidadPartido)
     */
    private com.monster.modelo.LocalidadPartido convertirLocalidad(
            LocalidadPartido localidadWS) {

        com.monster.modelo.LocalidadPartido localidad
                = new com.monster.modelo.LocalidadPartido();

        localidad.setCodigoLocalidad(localidadWS.getCodigoLocalidad());
        localidad.setIdLocalidad(localidadWS.getIdLocalidad());
        localidad.setDisponibilidad(localidadWS.getDisponibilidad());
        localidad.setPrecio(localidadWS.getPrecio());

        return localidad;
    }
}
