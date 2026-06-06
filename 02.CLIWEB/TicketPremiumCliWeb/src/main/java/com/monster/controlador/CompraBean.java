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
import java.util.List;
import java.util.Map;

@Named
@SessionScoped
public class CompraBean implements Serializable {
    
    private TicketPremiumServiceClient serviceClient;
    
    private PartidoFutbol partido;
    private List<LocalidadPartido> localidades;
    private List<ItemCarrito> itemsCarrito;
    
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
    }
    
    public void agregarAlCarrito() {
        if (localidadSeleccionada == null || localidadSeleccionada.isEmpty()) {
            FacesUtils.addErrorMessage("Seleccione una localidad");
            return;
        }
        
        if (cantidad <= 0) {
            FacesUtils.addErrorMessage("La cantidad debe ser mayor a 0");
            return;
        }
        
        LocalidadPartido localidad = localidades.stream()
            .filter(l -> l.getCodigoLocalidad().equals(localidadSeleccionada))
            .findFirst().orElse(null);
        
        if (localidad == null) {
            FacesUtils.addErrorMessage("Localidad no encontrada");
            return;
        }
        
        if (cantidad > localidad.getDisponibilidad()) {
            FacesUtils.addErrorMessage("Solo hay " + localidad.getDisponibilidad() + " disponibles");
            return;
        }
        
        // Verificar si ya existe en el carrito
        for (ItemCarrito item : itemsCarrito) {
            if (item.getLocalidad().equals(localidadSeleccionada)) {
                item.setCantidad(item.getCantidad() + cantidad);
                actualizarTotales();
                FacesUtils.addInfoMessage("Cantidad actualizada en el carrito");
                return;
            }
        }
        
        ItemCarrito item = new ItemCarrito(localidadSeleccionada, cantidad, localidad.getPrecio());
        itemsCarrito.add(item);
        actualizarTotales();
        
        FacesUtils.addInfoMessage("Agregado al carrito: " + cantidad + " x " + localidadSeleccionada);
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
        
        CompraRequest request = new CompraRequest();
        request.setCodigoPartido(partido.getCodigo());
        
        for (ItemCarrito item : itemsCarrito) {
            CompraRequest.DetalleCompra detalle = new CompraRequest.DetalleCompra(
                item.getLocalidad(), item.getCantidad());
            request.getDetalles().add(detalle);
        }
        
        try {
            factura = serviceClient.comprarBoletos(request);
            if (factura != null) {
                mostrarFactura = true;
                itemsCarrito.clear();
                FacesUtils.addInfoMessage("✓ Compra exitosa!");
                return "/factura.xhtml?faces-redirect=true";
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
    
    // Clase interna para items del carrito
    public static class ItemCarrito implements Serializable {
        private String localidad;
        private int cantidad;
        private BigDecimal precioUnitario;
        
        public ItemCarrito() {
        }
        
        public ItemCarrito(String localidad, int cantidad, BigDecimal precioUnitario) {
            this.localidad = localidad;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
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
    }
}