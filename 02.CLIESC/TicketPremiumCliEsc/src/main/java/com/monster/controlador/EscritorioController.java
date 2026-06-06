package com.monster.controlador;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.modelo.*;
import com.monster.servicio.TicketPremiumServiceClient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.math.BigDecimal;
import java.util.List;

/**
 * Controlador para el cliente de escritorio JavaFX.
 */
public class EscritorioController {
    
    private final TicketPremiumServiceClient serviceClient;
    
    private ObservableList<PartidoFutbol> partidosObservable;
    private ObservableList<LocalidadPartido> localidadesObservable;
    private PartidoFutbol partidoSeleccionado;
    private CompraRequest compraActual;
    
    public EscritorioController() {
        this.serviceClient = new TicketPremiumServiceClient();
        this.partidosObservable = FXCollections.observableArrayList();
        this.localidadesObservable = FXCollections.observableArrayList();
        this.compraActual = new CompraRequest();
    }
    
    /**
     * Carga los partidos disponibles desde el WS
     */
    public ObservableList<PartidoFutbol> cargarPartidos() {
        partidosObservable.clear();
        
        List<PartidoFutbol> partidos = serviceClient.consultarPartidosDisponibles();
        if (partidos != null) {
            partidosObservable.addAll(partidos);
        }
        
        return partidosObservable;
    }
    
    /**
     * Selecciona un partido y carga sus localidades
     */
    public ObservableList<LocalidadPartido> seleccionarPartido(PartidoFutbol partido) {
        this.partidoSeleccionado = partido;
        this.localidadesObservable.clear();
        this.compraActual = new CompraRequest();
        this.compraActual.setCodigoPartido(partido.getCodigo());
        
        if (partido != null) {
            List<LocalidadPartido> localidades = 
                serviceClient.consultarLocalidades(partido.getCodigo());
            if (localidades != null) {
                partido.setLocalidades(localidades);
                localidadesObservable.addAll(localidades);
            }
        }
        
        return localidadesObservable;
    }
    
    /**
     * Agrega boletos al carrito
     * @return mensaje de resultado
     */
    public String agregarBoletos(String codigoLocalidad, int cantidad) {
        if (partidoSeleccionado == null) {
            return "Error: No hay partido seleccionado";
        }
        
        LocalidadPartido localidad = partidoSeleccionado.getLocalidades().stream()
            .filter(l -> l.getCodigoLocalidad().equalsIgnoreCase(codigoLocalidad))
            .findFirst()
            .orElse(null);
        
        if (localidad == null) {
            return "Error: Localidad no encontrada";
        }
        
        if (cantidad <= 0) {
            return "Error: La cantidad debe ser mayor a 0";
        }
        
        if (cantidad > localidad.getDisponibilidad()) {
            return String.format("Error: Solo hay %d boletos disponibles", 
                localidad.getDisponibilidad());
        }
        
        CompraRequest.DetalleCompra detalle = 
            new CompraRequest.DetalleCompra(codigoLocalidad, cantidad);
        compraActual.getDetalles().add(detalle);
        
        BigDecimal subtotal = localidad.getPrecio().multiply(new BigDecimal(cantidad));
        return String.format("✓ Agregado: %d x %s = $%.2f", 
            cantidad, codigoLocalidad, subtotal);
    }
    
    /**
     * Elimina un item del carrito
     */
    public void eliminarDelCarrito(int indice) {
        if (indice >= 0 && indice < compraActual.getDetalles().size()) {
            compraActual.getDetalles().remove(indice);
        }
    }
    
    /**
     * Confirma la compra
     */
    public Factura confirmarCompra() {
        if (compraActual.getDetalles().isEmpty()) {
            return null;
        }
        
        Factura factura = serviceClient.comprarBoletos(compraActual);
        
        if (factura != null) {
            compraActual = new CompraRequest();
        }
        
        return factura;
    }
    
    /**
     * Genera reporte de ventas
     */
    public ReporteVentas generarReporte(Integer codigoPartido) {
        return serviceClient.generarReporteVentas(codigoPartido);
    }
    
    /**
     * Calcula total del carrito
     */
    public BigDecimal calcularTotalCarrito() {
        BigDecimal total = BigDecimal.ZERO;
        
        if (partidoSeleccionado != null) {
            for (CompraRequest.DetalleCompra detalle : compraActual.getDetalles()) {
                LocalidadPartido localidad = partidoSeleccionado.getLocalidades().stream()
                    .filter(l -> l.getCodigoLocalidad().equals(detalle.getCodigoLocalidad()))
                    .findFirst().orElse(null);
                
                if (localidad != null) {
                    BigDecimal subtotal = localidad.getPrecio()
                        .multiply(new BigDecimal(detalle.getCantidad()));
                    total = total.add(subtotal);
                }
            }
        }
        
        return total;
    }
    
    // Getters
    public PartidoFutbol getPartidoSeleccionado() {
        return partidoSeleccionado;
    }
    
    public CompraRequest getCompraActual() {
        return compraActual;
    }
    
    public ObservableList<PartidoFutbol> getPartidosObservable() {
        return partidosObservable;
    }
    
    public ObservableList<LocalidadPartido> getLocalidadesObservable() {
        return localidadesObservable;
    }
}
