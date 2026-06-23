package com.monster.controlador;

import com.monster.modelo.*;
import com.monster.servicio.TicketPremiumServiceClient;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CompraController {
    
    private final TicketPremiumServiceClient serviceClient;
    private PartidoFutbol partido;
    private List<LocalidadPartido> localidades;
    private List<ItemCarrito> itemsCarrito;
    private Factura factura;
    
    public CompraController() {
        this.serviceClient = new TicketPremiumServiceClient();
        this.localidades = new ArrayList<>();
        this.itemsCarrito = new ArrayList<>();
    }
    
    public void setPartido(PartidoFutbol partido) {
        this.partido = partido;
    }
    
    public PartidoFutbol getPartido() {
        return partido;
    }
    
    public List<LocalidadPartido> cargarLocalidades() {
        if (partido != null) {
            localidades = serviceClient.consultarLocalidades(partido.getCodigo());
            if (localidades == null) {
                localidades = new ArrayList<>();
            }
        }
        return localidades;
    }
    
    public String agregarAlCarrito(String codigoLocalidad, int cantidad) {
        LocalidadPartido localidad = localidades.stream()
            .filter(l -> l.getCodigoLocalidad().equals(codigoLocalidad))
            .findFirst().orElse(null);
        
        if (localidad == null) {
            return "Localidad no encontrada";
        }
        
        if (cantidad > localidad.getDisponibilidad()) {
            return "Solo hay " + localidad.getDisponibilidad() + " disponibles";
        }
        
        // Verificar si ya existe
        for (ItemCarrito item : itemsCarrito) {
            if (item.getCodigoLocalidad().equals(codigoLocalidad)) {
                item.setCantidad(item.getCantidad() + cantidad);
                return "Cantidad actualizada";
            }
        }
        
        itemsCarrito.add(new ItemCarrito(codigoLocalidad, cantidad, localidad.getPrecio()));
        return "Agregado al carrito";
    }
    
    public void eliminarDelCarrito(int posicion) {
        if (posicion >= 0 && posicion < itemsCarrito.size()) {
            itemsCarrito.remove(posicion);
        }
    }
    
    public void limpiarCarrito() {
        itemsCarrito.clear();
    }
    
    public Factura confirmarCompra() {
        if (itemsCarrito.isEmpty()) {
            return null;
        }
        
        CompraRequest request = new CompraRequest();
        request.setCodigoPartido(partido.getCodigo());
        
        for (ItemCarrito item : itemsCarrito) {
            CompraRequest.DetalleCompra detalle = new CompraRequest.DetalleCompra(
                item.getCodigoLocalidad(), item.getCantidad());
            request.getDetalles().add(detalle);
        }
        
        factura = serviceClient.comprarBoletos(request);
        if (factura != null) {
            itemsCarrito.clear();
        }
        
        return factura;
    }
    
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
    
    public List<LocalidadPartido> getLocalidades() {
        return localidades;
    }
    
    public List<ItemCarrito> getItemsCarrito() {
        return itemsCarrito;
    }
    
    public Factura getFactura() {
        return factura;
    }
    
    /**
     * Clase interna para items del carrito
     */
    public static class ItemCarrito {
        private String codigoLocalidad;
        private int cantidad;
        private BigDecimal precioUnitario;
        
        public ItemCarrito() {}
        
        public ItemCarrito(String codigoLocalidad, int cantidad, BigDecimal precioUnitario) {
            this.codigoLocalidad = codigoLocalidad;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
        }
        
        public BigDecimal getSubtotal() {
            return precioUnitario.multiply(new BigDecimal(cantidad));
        }
        
        public String getCodigoLocalidad() { return codigoLocalidad; }
        public void setCodigoLocalidad(String codigoLocalidad) { this.codigoLocalidad = codigoLocalidad; }
        public int getCantidad() { return cantidad; }
        public void setCantidad(int cantidad) { this.cantidad = cantidad; }
        public BigDecimal getPrecioUnitario() { return precioUnitario; }
        public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
    }
}