package com.monster.servicio;

import com.monster.modelo.*;
import jakarta.xml.ws.BindingProvider;
import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.namespace.QName;
import javax.xml.transform.Source;

public class TicketPremiumCrudClient {

    private static final Logger LOGGER = Logger.getLogger(TicketPremiumCrudClient.class.getName());

    private static final String NAMESPACE = "http://servicio.monster.com/";
    private static final String WSDL_URL = "http://localhost:8080/TicketPremiumWS/TicketPremiumService?wsdl";
    private static final String SERVICE_NAME = "TicketPremiumService";
    private static final String PORT_NAME = "TicketPremiumServicePort";
    private static final String ENDPOINT = "http://localhost:8080/TicketPremiumWS/TicketPremiumService";

    private final Dispatch<jakarta.xml.soap.SOAPMessage> dispatch;

    public TicketPremiumCrudClient() {
        try {
            URL wsdl = new URL(WSDL_URL);
            QName serviceQName = new QName(NAMESPACE, SERVICE_NAME);
            QName portQName = new QName(NAMESPACE, PORT_NAME);
            Service service = Service.create(wsdl, serviceQName);
            this.dispatch = service.createDispatch(portQName, jakarta.xml.soap.SOAPMessage.class, Service.Mode.MESSAGE);
            ((BindingProvider) dispatch).getRequestContext().put(
                BindingProvider.ENDPOINT_ADDRESS_PROPERTY, ENDPOINT);
            LOGGER.info("TicketPremiumCrudClient inicializado");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al inicializar TicketPremiumCrudClient", e);
            throw new RuntimeException("Error al inicializar cliente CRUD", e);
        }
    }

    // ========== PARTIDOS ==========

    public List<PartidoFutbol> consultarTodosLosPartidos() {
        try {
            String responseXml = invoke("<consultarTodosLosPartidos xmlns=\"" + NAMESPACE + "\"/>");
            return parsePartidosFromXml(responseXml);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en consultarTodosLosPartidos", e);
            return new ArrayList<>();
        }
    }

    public PartidoFutbol consultarPartido(Integer codigo) {
        try {
            String xml = invoke("<consultarPartido xmlns=\"" + NAMESPACE + "\">"
                + "<codigoPartido>" + codigo + "</codigoPartido></consultarPartido>");
            return parsePartidoFromXml(xml);
        } catch (Exception e) {
            return null;
        }
    }

    public PartidoFutbol insertarPartido(PartidoFutbol p) {
        try {
            String xml = invoke("<insertarPartido xmlns=\"" + NAMESPACE + "\"><partido>"
                + partidoToXml(p) + "</partido></insertarPartido>");
            return parsePartidoFromXml(xml);
        } catch (Exception e) {
            throw new RuntimeException("Error al insertar partido", e);
        }
    }

    public boolean actualizarPartido(PartidoFutbol p) {
        try {
            String xml = invoke("<actualizarPartido xmlns=\"" + NAMESPACE + "\"><partido>"
                + partidoToXml(p) + "</partido></actualizarPartido>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean eliminarPartido(Integer codigo) {
        try {
            String xml = invoke("<eliminarPartido xmlns=\"" + NAMESPACE + "\">"
                + "<codigoPartido>" + codigo + "</codigoPartido></eliminarPartido>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    // ========== ESTADIOS ==========

    public List<Estadio> consultarEstadios() {
        try {
            String xml = invoke("<consultarEstadios xmlns=\"" + NAMESPACE + "\"/>");
            return parseEstadiosFromXml(xml);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Estadio consultarEstadio(Integer id) {
        try {
            String xml = invoke("<consultarEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<idEstadio>" + id + "</idEstadio></consultarEstadio>");
            return parseEstadioFromXml(xml);
        } catch (Exception e) {
            return null;
        }
    }

    public Estadio insertarEstadio(Estadio e) {
        try {
            String xml = invoke("<insertarEstadio xmlns=\"" + NAMESPACE + "\"><estadio>"
                + estadioToXml(e) + "</estadio></insertarEstadio>");
            return parseEstadioFromXml(xml);
        } catch (Exception ex) {
            throw new RuntimeException("Error al insertar estadio", ex);
        }
    }

    public boolean actualizarEstadio(Estadio e) {
        try {
            String xml = invoke("<actualizarEstadio xmlns=\"" + NAMESPACE + "\"><estadio>"
                + estadioToXml(e) + "</estadio></actualizarEstadio>");
            return xml.contains(">true<");
        } catch (Exception ex) {
            return false;
        }
    }

    public boolean eliminarEstadio(Integer id) {
        try {
            String xml = invoke("<eliminarEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<idEstadio>" + id + "</idEstadio></eliminarEstadio>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    // ========== LOCALIDADES (SECCIONES) ==========

    public List<Localidad> consultarLocalidadesPorEstadio(Integer idEstadio) {
        try {
            String xml = invoke("<consultarLocalidadesPorEstadio xmlns=\"" + NAMESPACE + "\">"
                + "<idEstadio>" + idEstadio + "</idEstadio></consultarLocalidadesPorEstadio>");
            return parseLocalidadesFromXml(xml);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Localidad insertarLocalidad(Localidad l) {
        try {
            String xml = invoke("<insertarLocalidad xmlns=\"" + NAMESPACE + "\"><localidad>"
                + localidadToXml(l) + "</localidad></insertarLocalidad>");
            return parseLocalidadFromXml(xml);
        } catch (Exception e) {
            throw new RuntimeException("Error al insertar localidad", e);
        }
    }

    public boolean actualizarLocalidad(Localidad l) {
        try {
            String xml = invoke("<actualizarLocalidad xmlns=\"" + NAMESPACE + "\"><localidad>"
                + localidadToXml(l) + "</localidad></actualizarLocalidad>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean eliminarLocalidad(Integer id) {
        try {
            String xml = invoke("<eliminarLocalidad xmlns=\"" + NAMESPACE + "\">"
                + "<idLocalidad>" + id + "</idLocalidad></eliminarLocalidad>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    // ========== ASIENTOS ==========

    public List<Asiento> consultarAsientosPorLocalidad(Integer idLocalidad) {
        try {
            String xml = invoke("<consultarAsientosPorLocalidad xmlns=\"" + NAMESPACE + "\">"
                + "<idLocalidad>" + idLocalidad + "</idLocalidad></consultarAsientosPorLocalidad>");
            return parseAsientosFromXml(xml);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Asiento insertarAsiento(Asiento a) {
        try {
            String xml = invoke("<insertarAsiento xmlns=\"" + NAMESPACE + "\"><asiento>"
                + asientoToXml(a) + "</asiento></insertarAsiento>");
            return parseAsientoFromXml(xml);
        } catch (Exception e) {
            throw new RuntimeException("Error al insertar asiento", e);
        }
    }

    public boolean eliminarAsiento(Integer id) {
        try {
            String xml = invoke("<eliminarAsiento xmlns=\"" + NAMESPACE + "\">"
                + "<idAsiento>" + id + "</idAsiento></eliminarAsiento>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    // ========== USUARIOS ==========

    public List<Usuario> consultarUsuarios() {
        try {
            String xml = invoke("<consultarUsuarios xmlns=\"" + NAMESPACE + "\"/>");
            return parseUsuariosFromXml(xml);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public Usuario consultarUsuario(Integer id) {
        try {
            String xml = invoke("<consultarUsuario xmlns=\"" + NAMESPACE + "\">"
                + "<idUsuario>" + id + "</idUsuario></consultarUsuario>");
            return parseUsuarioFromXml(xml);
        } catch (Exception e) {
            return null;
        }
    }

    public Usuario insertarUsuario(Usuario u) {
        try {
            String xml = invoke("<insertarUsuario xmlns=\"" + NAMESPACE + "\"><usuario>"
                + usuarioToXml(u) + "</usuario></insertarUsuario>");
            return parseUsuarioFromXml(xml);
        } catch (Exception e) {
            throw new RuntimeException("Error al insertar usuario", e);
        }
    }

    public boolean actualizarUsuario(Usuario u) {
        try {
            String xml = invoke("<actualizarUsuario xmlns=\"" + NAMESPACE + "\"><usuario>"
                + usuarioToXml(u) + "</usuario></actualizarUsuario>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean eliminarUsuario(Integer id) {
        try {
            String xml = invoke("<eliminarUsuario xmlns=\"" + NAMESPACE + "\">"
                + "<idUsuario>" + id + "</idUsuario></eliminarUsuario>");
            return xml.contains(">true<");
        } catch (Exception e) {
            return false;
        }
    }

    // ========== MÉTODOS PRIVADOS ==========

    private String invoke(String bodyContent) {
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
                    .parse(new ByteArrayInputStream(bodyContent.getBytes("UTF-8")))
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

    // ========== PARSERS ==========

    private List<PartidoFutbol> parsePartidosFromXml(String xml) {
        List<PartidoFutbol> list = new ArrayList<>();
        try {
            String[] parts = xml.split("<partido>");
            for (int i = 1; i < parts.length; i++) {
                String pXml = "<partido>" + parts[i].split("</partido>")[0] + "</partido>";
                PartidoFutbol p = parsePartidoFromXml(pXml);
                if (p != null) list.add(p);
            }
        } catch (Exception e) { LOGGER.log(Level.WARNING, "Error parseando partidos", e); }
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
                p.setFechaStr(fs);
            }
            p.setLugar(extractString(xml, "lugar"));
            p.setIdEstadio(extractInt(xml, "idEstadio"));
            return p;
        } catch (Exception e) { return null; }
    }

    private String partidoToXml(PartidoFutbol p) {
        StringBuilder sb = new StringBuilder();
        sb.append("<codigo>").append(p.getCodigo() != null ? p.getCodigo() : 0).append("</codigo>");
        sb.append("<equipoLocal>").append(esc(p.getEquipoLocal())).append("</equipoLocal>");
        sb.append("<equipoVisitante>").append(esc(p.getEquipoVisitante())).append("</equipoVisitante>");
        sb.append("<fechaStr>").append(p.getFechaStr() != null ? p.getFechaStr() : "").append("</fechaStr>");
        sb.append("<lugar>").append(esc(p.getLugar())).append("</lugar>");
        sb.append("<idEstadio>").append(p.getIdEstadio() != null ? p.getIdEstadio() : 0).append("</idEstadio>");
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
        } catch (Exception e) { LOGGER.log(Level.WARNING, "Error parseando estadios", e); }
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
        } catch (Exception ex) { return null; }
    }

    private String estadioToXml(Estadio e) {
        StringBuilder sb = new StringBuilder();
        sb.append("<idEstadio>").append(e.getIdEstadio() != null ? e.getIdEstadio() : 0).append("</idEstadio>");
        sb.append("<nombre>").append(esc(e.getNombre())).append("</nombre>");
        sb.append("<direccion>").append(esc(e.getDireccion())).append("</direccion>");
        sb.append("<ciudad>").append(esc(e.getCiudad())).append("</ciudad>");
        sb.append("<capacidadTotal>").append(e.getCapacidadTotal() != null ? e.getCapacidadTotal() : 0).append("</capacidadTotal>");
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
        } catch (Exception e) { LOGGER.log(Level.WARNING, "Error parseando localidades", e); }
        return list;
    }

    private Localidad parseLocalidadFromXml(String xml) {
        try {
            Localidad l = new Localidad();
            l.setIdLocalidad(extractInt(xml, "idLocalidad"));
            l.setNombre(extractString(xml, "nombre"));
            l.setCapacidad(extractInt(xml, "capacidad"));
            return l;
        } catch (Exception e) { return null; }
    }

    private String localidadToXml(Localidad l) {
        StringBuilder sb = new StringBuilder();
        sb.append("<idLocalidad>").append(l.getIdLocalidad() != null ? l.getIdLocalidad() : 0).append("</idLocalidad>");
        sb.append("<nombre>").append(esc(l.getNombre())).append("</nombre>");
        sb.append("<capacidad>").append(l.getCapacidad() != null ? l.getCapacidad() : 0).append("</capacidad>");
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
        } catch (Exception e) { LOGGER.log(Level.WARNING, "Error parseando asientos", e); }
        return list;
    }

    private Asiento parseAsientoFromXml(String xml) {
        try {
            Asiento a = new Asiento();
            a.setIdAsiento(extractInt(xml, "idAsiento"));
            a.setNumero(extractString(xml, "numero"));
            return a;
        } catch (Exception e) { return null; }
    }

    private String asientoToXml(Asiento a) {
        StringBuilder sb = new StringBuilder();
        sb.append("<idAsiento>").append(a.getIdAsiento() != null ? a.getIdAsiento() : 0).append("</idAsiento>");
        sb.append("<numero>").append(esc(a.getNumero())).append("</numero>");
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
        } catch (Exception e) { LOGGER.log(Level.WARNING, "Error parseando usuarios", e); }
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
        } catch (Exception e) { return null; }
    }

    private String usuarioToXml(Usuario u) {
        StringBuilder sb = new StringBuilder();
        sb.append("<idUsuario>").append(u.getIdUsuario() != null ? u.getIdUsuario() : 0).append("</idUsuario>");
        sb.append("<nombre>").append(esc(u.getNombre())).append("</nombre>");
        sb.append("<email>").append(esc(u.getEmail())).append("</email>");
        sb.append("<telefono>").append(esc(u.getTelefono())).append("</telefono>");
        sb.append("<username>").append(esc(u.getUsername())).append("</username>");
        sb.append("<password>").append(esc(u.getPassword())).append("</password>");
        sb.append("<rol>").append(esc(u.getRol())).append("</rol>");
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
        } catch (Exception e) { return null; }
    }

    private Integer extractInt(String xml, String tag) {
        String val = extractString(xml, tag);
        if (val == null) return null;
        try { int v = Integer.parseInt(val); return v == 0 ? null : v; }
        catch (NumberFormatException e) { return null; }
    }

    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&apos;");
    }
}
