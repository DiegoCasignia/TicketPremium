package com.monster.cliente;

import com.monster.modelo.Asiento;
import com.monster.modelo.Estadio;
import com.monster.modelo.Localidad;
import com.monster.modelo.PartidoFutbol;
import com.monster.modelo.Usuario;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.ws.BindingProvider;
import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.soap.SOAPBinding;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.namespace.QName;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;

public class FederacionCrudClient {

    private static final Logger LOGGER = Logger.getLogger(FederacionCrudClient.class.getName());

    private static final String NAMESPACE = "http://servicio.monster.com/";
    private static final String WSDL_URL = "http://localhost:8080/FederacionFutbolWS/FederacionService?wsdl";
    private static final String SERVICE_NAME = "FederacionService";
    private static final String PORT_NAME = "FederacionServicePort";
    private static final String ENDPOINT = "http://localhost:8080/FederacionFutbolWS/FederacionService";

    private final Dispatch<SOAPMessage> dispatch;

    public FederacionCrudClient() {
        try {
            URL wsdl = new URL(WSDL_URL);
            QName serviceQName = new QName(NAMESPACE, SERVICE_NAME);
            QName portQName = new QName(NAMESPACE, PORT_NAME);
            Service service = Service.create(wsdl, serviceQName);
            this.dispatch = service.createDispatch(portQName, SOAPMessage.class, Service.Mode.MESSAGE);
            ((BindingProvider) this.dispatch).getRequestContext().put(
                BindingProvider.ENDPOINT_ADDRESS_PROPERTY, ENDPOINT);
            LOGGER.info("FederacionCrudClient inicializado");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al inicializar FederacionCrudClient", e);
            throw new RuntimeException("Error al inicializar cliente CRUD", e);
        }
    }

    // ========== PARTIDOS ==========

    public List<PartidoFutbol> consultarTodosLosPartidos() {
        try {
            String request = "<consultarTodosLosPartidos xmlns=\"" + NAMESPACE + "\"/>";
            String responseXml = invokeSoap(request);
            return parseListResponse(responseXml, "partido", "codigo");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarTodosLosPartidos", e);
            return new ArrayList<>();
        }
    }

    public PartidoFutbol consultarPartido(Integer codigo) {
        try {
            String request = "<consultarPartido xmlns=\"" + NAMESPACE + "\">"
                + "<codigoPartido>" + codigo + "</codigoPartido>"
                + "</consultarPartido>";
            String responseXml = invokeSoap(request);
            return parsePartidoFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarPartido", e);
            return null;
        }
    }

    public PartidoFutbol insertarPartido(PartidoFutbol partido) {
        try {
            String xml = partidoToXml(partido);
            String request = "<insertarPartido xmlns=\"" + NAMESPACE + "\">"
                + "<partido>" + xml + "</partido>"
                + "</insertarPartido>";
            String responseXml = invokeSoap(request);
            return parsePartidoFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en insertarPartido", e);
            throw new RuntimeException("Error al insertar partido", e);
        }
    }

    public boolean actualizarPartido(PartidoFutbol partido) {
        try {
            String xml = partidoToXml(partido);
            String request = "<actualizarPartido xmlns=\"" + NAMESPACE + "\">"
                + "<partido>" + xml + "</partido>"
                + "</actualizarPartido>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en actualizarPartido", e);
            return false;
        }
    }

    public boolean eliminarPartido(Integer codigo) {
        try {
            String request = "<eliminarPartido xmlns=\"" + NAMESPACE + "\">"
                + "<codigoPartido>" + codigo + "</codigoPartido>"
                + "</eliminarPartido>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en eliminarPartido", e);
            return false;
        }
    }

    // ========== ESTADIOS ==========

    public List<Estadio> consultarEstadios() {
        try {
            String request = "<consultarEstadios xmlns=\"" + NAMESPACE + "\"/>";
            String responseXml = invokeSoap(request);
            return parseEstadiosFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarEstadios", e);
            return new ArrayList<>();
        }
    }

    public Estadio consultarEstadio(Integer id) {
        try {
            String request = "<consultarEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<idEstadio>" + id + "</idEstadio>"
                + "</consultarEstadio>";
            String responseXml = invokeSoap(request);
            return parseEstadioFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarEstadio", e);
            return null;
        }
    }

    public Estadio insertarEstadio(Estadio estadio) {
        try {
            String xml = estadioToXml(estadio);
            String request = "<insertarEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<estadio>" + xml + "</estadio>"
                + "</insertarEstadio>";
            String responseXml = invokeSoap(request);
            return parseEstadioFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en insertarEstadio", e);
            throw new RuntimeException("Error al insertar estadio", e);
        }
    }

    public boolean actualizarEstadio(Estadio estadio) {
        try {
            String xml = estadioToXml(estadio);
            String request = "<actualizarEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<estadio>" + xml + "</estadio>"
                + "</actualizarEstadio>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en actualizarEstadio", e);
            return false;
        }
    }

    public boolean eliminarEstadio(Integer id) {
        try {
            String request = "<eliminarEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<idEstadio>" + id + "</idEstadio>"
                + "</eliminarEstadio>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en eliminarEstadio", e);
            return false;
        }
    }

    // ========== LOCALIDADES (SECCIONES) ==========

    public List<Localidad> consultarLocalidadesPorEstadio(Integer idEstadio) {
        try {
            String request = "<consultarLocalidadesPorEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<idEstadio>" + idEstadio + "</idEstadio>"
                + "</consultarLocalidadesPorEstadio>";
            String responseXml = invokeSoap(request);
            return parseLocalidadesFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarLocalidadesPorEstadio", e);
            return new ArrayList<>();
        }
    }

    public Localidad insertarLocalidad(Localidad localidad) {
        try {
            String xml = localidadToXml(localidad);
            String request = "<insertarLocalidad xmlns=\"" + NAMESPACE + "\">"
                + "<localidad>" + xml + "</localidad>"
                + "</insertarLocalidad>";
            String responseXml = invokeSoap(request);
            return parseLocalidadFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en insertarLocalidad", e);
            throw new RuntimeException("Error al insertar localidad", e);
        }
    }

    public boolean actualizarLocalidad(Localidad localidad) {
        try {
            String xml = localidadToXml(localidad);
            String request = "<actualizarLocalidad xmlns=\"" + NAMESPACE + "\">"
                + "<localidad>" + xml + "</localidad>"
                + "</actualizarLocalidad>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en actualizarLocalidad", e);
            return false;
        }
    }

    public boolean eliminarLocalidad(Integer id) {
        try {
            String request = "<eliminarLocalidad xmlns=\"" + NAMESPACE + "\">"
                + "<idLocalidad>" + id + "</idLocalidad>"
                + "</eliminarLocalidad>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en eliminarLocalidad", e);
            return false;
        }
    }

    // ========== ASIENTOS ==========

    public List<Asiento> consultarAsientosPorLocalidad(Integer idLocalidad) {
        try {
            String request = "<ns1:consultarAsientosPorLocalidad xmlns:ns1=\"" + NAMESPACE + "\">"
                + "<idLocalidad>" + idLocalidad + "</idLocalidad>"
                + "</ns1:consultarAsientosPorLocalidad>";
            String responseXml = invokeSoap(request);
            return parseAsientosFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarAsientosPorLocalidad", e);
            return new ArrayList<>();
        }
    }

    public Asiento insertarAsiento(Asiento asiento) {
        try {
            String xml = asientoToXml(asiento);
            String request = "<insertarAsiento xmlns=\"" + NAMESPACE + "\">"
                + "<asiento>" + xml + "</asiento>"
                + "</insertarAsiento>";
            String responseXml = invokeSoap(request);
            return parseAsientoFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en insertarAsiento", e);
            throw new RuntimeException("Error al insertar asiento", e);
        }
    }

    public boolean eliminarAsiento(Integer id) {
        try {
            String request = "<eliminarAsiento xmlns=\"" + NAMESPACE + "\">"
                + "<idAsiento>" + id + "</idAsiento>"
                + "</eliminarAsiento>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en eliminarAsiento", e);
            return false;
        }
    }

    // ========== USUARIOS ==========

    public List<Usuario> consultarUsuarios() {
        try {
            String request = "<consultarUsuarios xmlns=\"" + NAMESPACE + "\"/>";
            String responseXml = invokeSoap(request);
            return parseUsuariosFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarUsuarios", e);
            return new ArrayList<>();
        }
    }

    public Usuario consultarUsuario(Integer id) {
        try {
            String request = "<consultarUsuario xmlns=\"" + NAMESPACE + "\">"
                + "<idUsuario>" + id + "</idUsuario>"
                + "</consultarUsuario>";
            String responseXml = invokeSoap(request);
            return parseUsuarioFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarUsuario", e);
            return null;
        }
    }

    public Usuario insertarUsuario(Usuario usuario) {
        try {
            String xml = usuarioToXml(usuario);
            String request = "<insertarUsuario xmlns=\"" + NAMESPACE + "\">"
                + "<usuario>" + xml + "</usuario>"
                + "</insertarUsuario>";
            String responseXml = invokeSoap(request);
            return parseUsuarioFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en insertarUsuario", e);
            throw new RuntimeException("Error al insertar usuario", e);
        }
    }

    public boolean actualizarUsuario(Usuario usuario) {
        try {
            String xml = usuarioToXml(usuario);
            String request = "<actualizarUsuario xmlns=\"" + NAMESPACE + "\">"
                + "<usuario>" + xml + "</usuario>"
                + "</actualizarUsuario>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en actualizarUsuario", e);
            return false;
        }
    }

    public boolean eliminarUsuario(Integer id) {
        try {
            String request = "<eliminarUsuario xmlns=\"" + NAMESPACE + "\">"
                + "<idUsuario>" + id + "</idUsuario>"
                + "</eliminarUsuario>";
            String responseXml = invokeSoap(request);
            return responseXml.contains(">true<");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en eliminarUsuario", e);
            return false;
        }
    }

    // ========== MÉTODOS PRIVADOS ==========

    private String invokeSoap(String requestBodyXml) {
        try {
            MessageFactory mf = MessageFactory.newInstance();
            SOAPMessage msg = mf.createMessage();
            SOAPPart sp = msg.getSOAPPart();
            SOAPEnvelope env = sp.getEnvelope();
            SOAPBody body = env.getBody();
            javax.xml.parsers.DocumentBuilderFactory dbf = javax.xml.parsers.DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            body.addDocument(
                dbf.newDocumentBuilder()
                    .parse(new ByteArrayInputStream(requestBodyXml.getBytes("UTF-8")))
            );
            msg.saveChanges();
            SOAPMessage response = dispatch.invoke(msg);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            response.writeTo(baos);
            return baos.toString("UTF-8");
        } catch (Exception e) {
            throw new RuntimeException("Error en invocación SOAP", e);
        }
    }

    private List<PartidoFutbol> parseListResponse(String xml, String elementName, String idField) {
        List<PartidoFutbol> list = new ArrayList<>();
        try {
            String[] parts = xml.split("<" + elementName + ">");
            for (int i = 1; i < parts.length; i++) {
                String partXml = "<" + elementName + ">" + parts[i];
                PartidoFutbol p = parsePartidoFromXml(partXml);
                if (p != null) list.add(p);
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error parseando respuesta", e);
        }
        return list;
    }

    private PartidoFutbol parsePartidoFromXml(String xml) {
        try {
            PartidoFutbol p = new PartidoFutbol();
            p.setCodigo(extractInt(xml, "codigo"));
            p.setEquipoLocal(extractString(xml, "equipoLocal"));
            p.setEquipoVisitante(extractString(xml, "equipoVisitante"));
            String fs = extractString(xml, "fechaStr");
            if (fs != null && !fs.isEmpty()) {
                p.setFecha(java.time.LocalDateTime.parse(fs,
                    java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")));
            }
            p.setLugar(extractString(xml, "lugar"));
            p.setIdEstadio(extractInt(xml, "idEstadio"));
            return p;
        } catch (Exception e) {
            return null;
        }
    }

    private String partidoToXml(PartidoFutbol p) {
        StringBuilder sb = new StringBuilder();
        sb.append("<partido>");
        sb.append("<codigo>").append(p.getCodigo() != null ? p.getCodigo() : 0).append("</codigo>");
        sb.append("<equipoLocal>").append(escapeXml(p.getEquipoLocal())).append("</equipoLocal>");
        sb.append("<equipoVisitante>").append(escapeXml(p.getEquipoVisitante())).append("</equipoVisitante>");
        sb.append("<fechaStr>").append(p.getFecha() != null ? p.getFecha().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")) : "").append("</fechaStr>");
        sb.append("<lugar>").append(escapeXml(p.getLugar())).append("</lugar>");
        sb.append("<idEstadio>").append(p.getIdEstadio() != null ? p.getIdEstadio() : 0).append("</idEstadio>");
        sb.append("</partido>");
        return sb.toString();
    }

    private List<Estadio> parseEstadiosFromXml(String xml) {
        List<Estadio> list = new ArrayList<>();
        try {
            String[] parts = xml.split("<estadio>");
            for (int i = 1; i < parts.length; i++) {
                String eXml = "<estadio>" + parts[i].split("</estadio>")[0] + "</estadio>";
                list.add(parseEstadioFromXml(eXml));
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error parseando estadios", e);
        }
        return list;
    }

    private Estadio parseEstadioFromXml(String xml) {
        try {
            Estadio e = new Estadio();
            e.setIdEstadio(extractInt(xml, "idEstadio"));
            e.setNombre(extractString(xml, "nombre"));
            e.setDireccion(extractString(xml, "direccion"));
            e.setCiudad(extractString(xml, "ciudad"));
            e.setCapacidadTotal(extractInt(xml, "capacidadTotal"));
            return e;
        } catch (Exception ex) {
            return null;
        }
    }

    private String estadioToXml(Estadio e) {
        StringBuilder sb = new StringBuilder();
        sb.append("<estadio>");
        sb.append("<idEstadio>").append(e.getIdEstadio() != null ? e.getIdEstadio() : 0).append("</idEstadio>");
        sb.append("<nombre>").append(escapeXml(e.getNombre())).append("</nombre>");
        sb.append("<direccion>").append(escapeXml(e.getDireccion())).append("</direccion>");
        sb.append("<ciudad>").append(escapeXml(e.getCiudad())).append("</ciudad>");
        sb.append("<capacidadTotal>").append(e.getCapacidadTotal() != null ? e.getCapacidadTotal() : 0).append("</capacidadTotal>");
        sb.append("</estadio>");
        return sb.toString();
    }

    private List<Localidad> parseLocalidadesFromXml(String xml) {
        List<Localidad> list = new ArrayList<>();
        try {
            String[] parts = xml.split("<localidad>");
            for (int i = 1; i < parts.length; i++) {
                String lXml = "<localidad>" + parts[i].split("</localidad>")[0] + "</localidad>";
                list.add(parseLocalidadFromXml(lXml));
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error parseando localidades", e);
        }
        return list;
    }

    private Localidad parseLocalidadFromXml(String xml) {
        try {
            Localidad l = new Localidad();
            l.setIdLocalidad(extractInt(xml, "idLocalidad"));
            l.setNombre(extractString(xml, "nombre"));
            l.setCapacidad(extractInt(xml, "capacidad"));
            return l;
        } catch (Exception e) {
            return null;
        }
    }

    private String localidadToXml(Localidad l) {
        StringBuilder sb = new StringBuilder();
        sb.append("<localidad>");
        sb.append("<idLocalidad>").append(l.getIdLocalidad() != null ? l.getIdLocalidad() : 0).append("</idLocalidad>");
        sb.append("<nombre>").append(escapeXml(l.getNombre())).append("</nombre>");
        sb.append("<capacidad>").append(l.getCapacidad() != null ? l.getCapacidad() : 0).append("</capacidad>");
        sb.append("</localidad>");
        return sb.toString();
    }

    private List<Asiento> parseAsientosFromXml(String xml) {
        List<Asiento> list = new ArrayList<>();
        try {
            String[] parts = xml.split("<asiento>");
            for (int i = 1; i < parts.length; i++) {
                String aXml = "<asiento>" + parts[i].split("</asiento>")[0] + "</asiento>";
                list.add(parseAsientoFromXml(aXml));
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error parseando asientos", e);
        }
        return list;
    }

    private Asiento parseAsientoFromXml(String xml) {
        try {
            Asiento a = new Asiento();
            a.setIdAsiento(extractInt(xml, "idAsiento"));
            a.setNumero(extractString(xml, "numero"));
            return a;
        } catch (Exception e) {
            return null;
        }
    }

    private String asientoToXml(Asiento a) {
        StringBuilder sb = new StringBuilder();
        sb.append("<asiento>");
        sb.append("<idAsiento>").append(a.getIdAsiento() != null ? a.getIdAsiento() : 0).append("</idAsiento>");
        sb.append("<numero>").append(escapeXml(a.getNumero())).append("</numero>");
        sb.append("</asiento>");
        return sb.toString();
    }

    private List<Usuario> parseUsuariosFromXml(String xml) {
        List<Usuario> list = new ArrayList<>();
        try {
            String[] parts = xml.split("<usuario>");
            for (int i = 1; i < parts.length; i++) {
                String uXml = "<usuario>" + parts[i].split("</usuario>")[0] + "</usuario>";
                list.add(parseUsuarioFromXml(uXml));
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error parseando usuarios", e);
        }
        return list;
    }

    private Usuario parseUsuarioFromXml(String xml) {
        try {
            Usuario u = new Usuario();
            u.setIdUsuario(extractInt(xml, "idUsuario"));
            u.setNombre(extractString(xml, "nombre"));
            u.setEmail(extractString(xml, "email"));
            u.setTelefono(extractString(xml, "telefono"));
            u.setUsername(extractString(xml, "username"));
            u.setPassword(extractString(xml, "password"));
            u.setRol(extractString(xml, "rol"));
            return u;
        } catch (Exception e) {
            return null;
        }
    }

    private String usuarioToXml(Usuario u) {
        StringBuilder sb = new StringBuilder();
        sb.append("<usuario>");
        sb.append("<idUsuario>").append(u.getIdUsuario() != null ? u.getIdUsuario() : 0).append("</idUsuario>");
        sb.append("<nombre>").append(escapeXml(u.getNombre())).append("</nombre>");
        sb.append("<email>").append(escapeXml(u.getEmail())).append("</email>");
        sb.append("<telefono>").append(escapeXml(u.getTelefono())).append("</telefono>");
        sb.append("<username>").append(escapeXml(u.getUsername())).append("</username>");
        sb.append("<password>").append(escapeXml(u.getPassword())).append("</password>");
        sb.append("<rol>").append(escapeXml(u.getRol())).append("</rol>");
        sb.append("</usuario>");
        return sb.toString();
    }

    private String extractString(String xml, String tag) {
        try {
            String open = "<" + tag + ">";
            String close = "</" + tag + ">";
            int start = xml.indexOf(open);
            if (start == -1) return null;
            start += open.length();
            int end = xml.indexOf(close, start);
            if (end == -1) return null;
            String val = xml.substring(start, end);
            return val.isEmpty() || val.equals("0") ? null : val;
        } catch (Exception e) {
            return null;
        }
    }

    private Integer extractInt(String xml, String tag) {
        String val = extractString(xml, tag);
        if (val == null) return null;
        try {
            int v = Integer.parseInt(val);
            return v == 0 ? null : v;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String escapeXml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&apos;");
    }
}
