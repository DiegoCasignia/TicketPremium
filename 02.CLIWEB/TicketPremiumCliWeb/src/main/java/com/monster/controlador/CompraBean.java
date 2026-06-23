package com.monster.controlador;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.modelo.*;
import com.monster.servicio.TicketPremiumServiceClient;
import com.monster.util.FacesUtils;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Named
@SessionScoped
public class CompraBean implements Serializable {
    
    private TicketPremiumServiceClient serviceClient;
    
    private PartidoFutbol partido;
    private List<LocalidadPartido> localidades;
    private List<ItemCarrito> itemsCarrito;
    
    // Asientos disponibles para la localidad seleccionada
    private List<Asiento> asientosDisponibles;
    private Set<Integer> asientosSeleccionados;
    private String asientosSeleccionadosStr = "";
    private Set<String> asientosOcupados = new HashSet<>();
    
    // Datos del comprador
    private String nombre;
    private String telefono;
    private String cedula;
    private Integer edad;
    
    // Opción de pago
    private String opcionPago;
    private Integer plazo;
    private List<Integer> plazosDisponibles;
    
    private Factura ultimaFactura;
    
    // Para agregar al carrito
    private String localidadSeleccionada;
    private int cantidad = 1;
    
    private Factura factura;
    private boolean mostrarFactura = false;
    
    @Inject
    private PartidosBean partidosBean;
    
    @PostConstruct
    public void init() {
        serviceClient = new TicketPremiumServiceClient();
        localidades = new ArrayList<>();
        itemsCarrito = new ArrayList<>();
        asientosDisponibles = new ArrayList<>();
        nombre = "";
        telefono = "";
        cedula = "";
        edad = null;
        opcionPago = "efectivo";
        plazo = null;
        plazosDisponibles = new ArrayList<>();
        for (int i = 3; i <= 18; i++) plazosDisponibles.add(i);
        asientosSeleccionados = new HashSet<>();
        asientosSeleccionadosStr = "";
    }
    
    public void cargarPartido() {
        Map<String, String> params = FacesContext.getCurrentInstance()
            .getExternalContext().getRequestParameterMap();
        String codigoStr = params.get("codigo");
        
        if (codigoStr != null) {
            try {
                int codigo = Integer.parseInt(codigoStr);
                
                // Buscar partido
                for (PartidoFutbol p : partidosBean.getPartidos()) {
                    if (p.getCodigo() == codigo) {
                        this.partido = p;
                        break;
                    }
                }
                
                // Si no se encontró, cargar partidos
                if (this.partido == null) {
                    partidosBean.cargarPartidos();
                    for (PartidoFutbol p : partidosBean.getPartidos()) {
                        if (p.getCodigo() == codigo) {
                            this.partido = p;
                            break;
                        }
                    }
                }
                
                // Cargar localidades
                if (this.partido != null) {
                    cargarLocalidades();
                }
                
            } catch (NumberFormatException e) {
                FacesUtils.addErrorMessage("Código de partido inválido");
            }
        }
    }
    
    public void cargarLocalidades() {
        if (partido != null) {
            localidades = serviceClient.consultarLocalidades(partido.getCodigo());
            if (localidades == null) {
                localidades = new ArrayList<>();
            }
        }
        asientosDisponibles = new ArrayList<>();
        asientosSeleccionados = new HashSet<>();
        asientosSeleccionadosStr = "";
        localidadSeleccionada = null;
    }

    public void onLocalidadChange() {
        // Leer el NUEVO valor del select directamente del request (JSF puede llamar
        // el listener antes de actualizar el modelo)
        String nuevoValor = FacesContext.getCurrentInstance()
            .getExternalContext().getRequestParameterMap()
            .get("formAgregar:localidadSelect");
        if (nuevoValor != null && !nuevoValor.isEmpty()) {
            this.localidadSeleccionada = nuevoValor;
        }
        asientosSeleccionados = new HashSet<>();
        asientosSeleccionadosStr = "";
        cargarAsientos();
    }

    public void cargarAsientos() {
        asientosDisponibles = new ArrayList<>();
        System.out.println("===== DEBUG cargarAsientos INICIO =====");
        System.out.println("localidadSeleccionada='" + localidadSeleccionada + "'");
        if (localidadSeleccionada != null && !localidadSeleccionada.isEmpty()) {
            LocalidadPartido loc = localidades.stream()
                .filter(l -> l.getCodigoLocalidad().equals(localidadSeleccionada))
                .findFirst().orElse(null);
            System.out.println("localidad encontrada en stream=" + (loc != null));
            if (loc != null) {
                System.out.println("loc.idLocalidad=" + loc.getIdLocalidad());
                System.out.println("loc.codigoLocalidad=" + loc.getCodigoLocalidad());
            }
            if (loc != null && loc.getIdLocalidad() != null) {
                System.out.println("LLAMANDO serviceClient.consultarAsientosPorLocalidad(" + loc.getIdLocalidad() + ")");
                try {
                    asientosDisponibles = serviceClient.consultarAsientosPorLocalidad(loc.getIdLocalidad());
                    System.out.println("asientos cargados=" + (asientosDisponibles != null ? asientosDisponibles.size() : "null"));
                    // Marcar asientos ya comprados (se mantienen visibles pero deshabilitados)
                    asientosOcupados = new HashSet<>();
                    if (partido != null && localidadSeleccionada != null) {
                        List<String> ocupados = serviceClient.consultarAsientosOcupados(
                            partido.getCodigo(), localidadSeleccionada);
                        if (!ocupados.isEmpty()) {
                            System.out.println("asientos ocupados: " + ocupados);
                            asientosOcupados.addAll(ocupados);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("EXCEPCION al consultar asientos: " + e.getClass().getName() + " - " + e.getMessage());
                    e.printStackTrace();
                }
                if (asientosDisponibles == null) {
                    asientosDisponibles = new ArrayList<>();
                }
            } else {
                System.out.println("NO SE CUMPLE condicion: loc=" + (loc != null) + " idLocalidad=" + (loc != null ? loc.getIdLocalidad() : "N/A"));
            }
        } else {
            System.out.println("localidadSeleccionada vacia o null");
        }
        System.out.println("asientosDisponibles final size=" + asientosDisponibles.size());
        System.out.println("===== DEBUG cargarAsientos FIN =====");
    }

    public String getAsientosSeleccionadosStr() {
        return asientosSeleccionadosStr;
    }

    public void setAsientosSeleccionadosStr(String s) {
        this.asientosSeleccionadosStr = s;
        asientosSeleccionados = new HashSet<>();
        if (s != null && !s.isEmpty()) {
            for (String id : s.split(",")) {
                try {
                    asientosSeleccionados.add(Integer.valueOf(id.trim()));
                } catch (NumberFormatException e) {
                    // ignore
                }
            }
        }
    }
    
    public void agregarAlCarrito() {
        try {
            // Leer asientos seleccionados DIRECTAMENTE del request parameter (hidden HTML)
            String selectedStr = FacesContext.getCurrentInstance()
                .getExternalContext().getRequestParameterMap().get("asientosSelected");
            
            if (selectedStr != null && !selectedStr.isEmpty()) {
                asientosSeleccionados = new HashSet<>();
                asientosSeleccionadosStr = selectedStr;
                for (String id : selectedStr.split(",")) {
                    try {
                        asientosSeleccionados.add(Integer.valueOf(id.trim()));
                    } catch (NumberFormatException e) { }
                }
            }
            
            if (localidadSeleccionada == null || localidadSeleccionada.isEmpty()) {
                FacesUtils.addErrorMessage("Seleccione una localidad");
                return;
            }
            
            if (asientosSeleccionados.isEmpty()) {
                FacesUtils.addErrorMessage("Seleccione al menos un asiento");
                return;
            }
            
            LocalidadPartido localidad = localidades.stream()
                .filter(l -> l.getCodigoLocalidad().equals(localidadSeleccionada))
                .findFirst().orElse(null);
            
            if (localidad == null) {
                FacesUtils.addErrorMessage("Localidad no encontrada");
                return;
            }
            
            if (asientosSeleccionados.size() > localidad.getDisponibilidad()) {
                FacesUtils.addErrorMessage("Solo hay " + localidad.getDisponibilidad() + " disponibles");
                return;
            }
            
            // Agregar cada asiento seleccionado como un item individual
            int agregados = 0;
            for (Asiento asiento : asientosDisponibles) {
                if (asientosSeleccionados.contains(asiento.getIdAsiento())) {
                    boolean yaExiste = false;
                    for (ItemCarrito item : itemsCarrito) {
                        if (item.getLocalidad().equals(localidadSeleccionada) 
                            && asiento.getNumero() != null 
                            && asiento.getNumero().equals(item.getAsientoNumero())) {
                            yaExiste = true;
                            break;
                        }
                    }
                    if (!yaExiste) {
                        itemsCarrito.add(new ItemCarrito(localidadSeleccionada, 1, localidad.getPrecio(), asiento.getNumero()));
                        agregados++;
                    }
                }
            }
            
            if (agregados > 0) {
                asientosSeleccionados = new HashSet<>();
                asientosSeleccionadosStr = "";
                actualizarTotales();
                FacesUtils.addInfoMessage(agregados + " asiento(s) agregado(s) al carrito");
            } else {
                FacesUtils.addInfoMessage("Los asientos seleccionados ya estan en el carrito");
            }
        } catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage("Excepcion: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }
    
    public void eliminarDelCarrito(ItemCarrito item) {
        itemsCarrito.remove(item);
        actualizarTotales();
        FacesUtils.addInfoMessage("Item eliminado del carrito");
    }
    
    public String confirmarCompra() {
        if (itemsCarrito.isEmpty()) {
            FacesUtils.addErrorMessage("El carrito está vacío");
            return null;
        }
        
        if (nombre == null || nombre.trim().isEmpty()) {
            FacesUtils.addErrorMessage("Debe ingresar su nombre");
            return null;
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            FacesUtils.addErrorMessage("Debe ingresar su teléfono");
            return null;
        }
        if (cedula == null || cedula.trim().isEmpty()) {
            FacesUtils.addErrorMessage("Debe ingresar su cédula");
            return null;
        }
        
        if ("credito".equals(opcionPago)) {
            if (edad == null || edad <= 14) {
                FacesUtils.addErrorMessage("Para crédito directo debe ser mayor a 14 años");
                return null;
            }
            if (plazo == null || plazo < 3 || plazo > 18) {
                FacesUtils.addErrorMessage("El plazo debe ser entre 3 y 18 meses");
                return null;
            }
        }
        
        CompraRequest request = new CompraRequest();
        request.setCodigoPartido(partido.getCodigo());
        request.setNombre(nombre.trim());
        request.setTelefono(telefono.trim());
        request.setCedula(cedula.trim());
        request.setOpcionPago(opcionPago);
        request.setPlazo(plazo);
        request.setEdad(edad);
        
        // Enviar un DetalleCompra por cada asiento con cantidad=1
        for (ItemCarrito item : itemsCarrito) {
            CompraRequest.DetalleCompra detalle = new CompraRequest.DetalleCompra(
                item.getLocalidad(), item.getCantidad(), item.getAsientoNumero());
            request.getDetalles().add(detalle);
        }
        
        try {
            ultimaFactura = serviceClient.comprarBoletos(request);
            if (ultimaFactura != null) {
                factura = ultimaFactura;
                // Enriquecer factura con números de asiento del carrito
                List<Factura.DetalleFactura> detallesEnriquecidos = new ArrayList<>();
                int idx = 0;
                for (ItemCarrito item : itemsCarrito) {
                    Factura.DetalleFactura df;
                    if (idx < factura.getDetallesFactura().size()) {
                        df = factura.getDetallesFactura().get(idx);
                        df.setAsientos(item.getAsientoNumero());
                    } else {
                        df = new Factura.DetalleFactura();
                        df.setLocalidad(item.getLocalidad());
                        df.setCantidad(item.getCantidad());
                        df.setPrecioUnitario(item.getPrecioUnitario());
                        df.setSubtotal(item.getSubtotal());
                        df.setAsientos(item.getAsientoNumero());
                    }
                    detallesEnriquecidos.add(df);
                    idx++;
                }
                factura.setDetallesFactura(detallesEnriquecidos);
                
                mostrarFactura = true;
                itemsCarrito.clear();
                asientosDisponibles = new ArrayList<>();
                asientosSeleccionados = new HashSet<>();
                asientosSeleccionadosStr = "";
                localidadSeleccionada = null;
                FacesUtils.addInfoMessage("✓ Compra exitosa!");
                return "/factura.xhtml?faces-redirect=true";
            } else {
                FacesUtils.addErrorMessage("La compra no se pudo completar (respuesta vacía del servidor)");
            }
        } catch (Exception e) {
            FacesUtils.addErrorMessage("Error en la compra: " + e.getMessage());
        }
        
        return null;
    }
    
    private void actualizarTotales() {
        // Los totales se calculan dinámicamente en getSubtotal(), getIva(), getTotal()
    }
    
    // Totales calculados
    public BigDecimal getSubtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCarrito item : itemsCarrito) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
    
    public BigDecimal getIva() {
        return getSubtotal().multiply(new BigDecimal("0.12"));
    }
    
    public BigDecimal getTotal() {
        return getSubtotal().add(getIva());
    }
    
    public int getTotalBoletos() {
        int total = 0;
        for (ItemCarrito item : itemsCarrito) {
            total += item.getCantidad();
        }
        return total;
    }
    
    // Getters y Setters
    public PartidoFutbol getPartido() {
        return partido;
    }
    
    public void setPartido(PartidoFutbol partido) {
        this.partido = partido;
    }
    
    public List<LocalidadPartido> getLocalidades() {
        return localidades;
    }
    
    public List<ItemCarrito> getItemsCarrito() {
        return itemsCarrito;
    }
    
    public String getLocalidadSeleccionada() {
        return localidadSeleccionada;
    }
    
    public void setLocalidadSeleccionada(String localidadSeleccionada) {
        this.localidadSeleccionada = localidadSeleccionada;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getCedula() {
        return cedula;
    }
    
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public Factura getFactura() {
        return factura;
    }
    
    public boolean isMostrarFactura() {
        return mostrarFactura;
    }
    
    public List<Asiento> getAsientosDisponibles() {
        return asientosDisponibles;
    }
    
    public Set<Integer> getAsientosSeleccionados() {
        return asientosSeleccionados;
    }
    
    public boolean isAsientoSeleccionado(Asiento asiento) {
        return asiento != null && asientosSeleccionados.contains(asiento.getIdAsiento());
    }

    public boolean asientoOcupado(Asiento asiento) {
        return asiento != null && asientosOcupados.contains(asiento.getNumero());
    }

    public Set<String> getAsientosOcupados() {
        return asientosOcupados;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getOpcionPago() {
        return opcionPago;
    }

    public void setOpcionPago(String opcionPago) {
        this.opcionPago = opcionPago;
    }

    public Integer getPlazo() {
        return plazo;
    }

    public void setPlazo(Integer plazo) {
        this.plazo = plazo;
    }

    public List<Integer> getPlazosDisponibles() {
        return plazosDisponibles;
    }

    public Factura getUltimaFactura() {
        return ultimaFactura;
    }

    public void setUltimaFactura(Factura ultimaFactura) {
        this.ultimaFactura = ultimaFactura;
    }
    
    // Clase interna para items del carrito
    public static class ItemCarrito implements Serializable {
        private String localidad;
        private int cantidad;
        private BigDecimal precioUnitario;
        private String asientoNumero;
        
        public ItemCarrito() {
        }
        
        public ItemCarrito(String localidad, int cantidad, BigDecimal precioUnitario) {
            this.localidad = localidad;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
        }
        
        public ItemCarrito(String localidad, int cantidad, BigDecimal precioUnitario, String asientoNumero) {
            this.localidad = localidad;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
            this.asientoNumero = asientoNumero;
        }
        
        public BigDecimal getSubtotal() {
            return precioUnitario.multiply(new BigDecimal(cantidad));
        }
        
        public String getLocalidad() {
            return localidad;
        }
        
        public void setLocalidad(String localidad) {
            this.localidad = localidad;
        }
        
        public int getCantidad() {
            return cantidad;
        }
        
        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }
        
        public BigDecimal getPrecioUnitario() {
            return precioUnitario;
        }
        
        public void setPrecioUnitario(BigDecimal precioUnitario) {
            this.precioUnitario = precioUnitario;
        }
        
        public String getAsientoNumero() {
            return asientoNumero;
        }
        
        public void setAsientoNumero(String asientoNumero) {
            this.asientoNumero = asientoNumero;
        }
    }
}