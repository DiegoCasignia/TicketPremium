package com.monster.controlador;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.modelo.*;
import com.monster.servicio.TicketPremiumServiceClient;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * Controlador principal del cliente consola.
 * Maneja la lógica de negocio y la interacción con el servicio.
 */
public class ConsolaController {
    
    private final TicketPremiumServiceClient serviceClient;
    private final Scanner scanner;
    
    private List<PartidoFutbol> partidosDisponibles;
    private PartidoFutbol partidoSeleccionado;
    private CompraRequest compraActual;
    
    public ConsolaController() {
        this.serviceClient = new TicketPremiumServiceClient();
        this.scanner = new Scanner(System.in);
        this.compraActual = new CompraRequest();
    }
    
    /**
     * Carga los partidos disponibles desde el WS
     */
    public List<PartidoFutbol> cargarPartidos() {
        partidosDisponibles = serviceClient.consultarPartidosDisponibles();
        return partidosDisponibles;
    }
    
    /**
     * Selecciona un partido y carga sus localidades
     */
    public PartidoFutbol seleccionarPartido(int indice) {
        if (partidosDisponibles == null || indice < 0 || indice >= partidosDisponibles.size()) {
            return null;
        }
        
        partidoSeleccionado = partidosDisponibles.get(indice);
        compraActual.setCodigoPartido(partidoSeleccionado.getCodigo());
        compraActual.getDetalles().clear();
        
        // Cargar localidades desde el WS
        List<LocalidadPartido> localidades = 
            serviceClient.consultarLocalidades(partidoSeleccionado.getCodigo());
        partidoSeleccionado.setLocalidades(localidades);
        
        return partidoSeleccionado;
    }
    
    /**
     * Agrega boletos al carrito de compra
     */
    public boolean agregarBoletos(String codigoLocalidad, int cantidad) {
        // Validar disponibilidad
        LocalidadPartido localidad = partidoSeleccionado.getLocalidades().stream()
            .filter(l -> l.getCodigoLocalidad().equalsIgnoreCase(codigoLocalidad))
            .findFirst()
            .orElse(null);
        
        if (localidad == null) {
            System.out.println("✗ Localidad no encontrada: " + codigoLocalidad);
            return false;
        }
        
        if (cantidad <= 0) {
            System.out.println("✗ La cantidad debe ser mayor a 0");
            return false;
        }
        
        if (cantidad > localidad.getDisponibilidad()) {
            System.out.printf("✗ No hay suficientes boletos. Disponibles: %d, Solicitados: %d%n",
                localidad.getDisponibilidad(), cantidad);
            return false;
        }
        
        // Agregar al carrito
        CompraRequest.DetalleCompra detalle = new CompraRequest.DetalleCompra(codigoLocalidad, cantidad);
        compraActual.getDetalles().add(detalle);
        
        BigDecimal subtotal = localidad.getPrecio().multiply(new BigDecimal(cantidad));
        System.out.printf("✓ Agregado: %d boleto(s) %s - Subtotal: $%.2f%n",
            cantidad, codigoLocalidad, subtotal);
        
        return true;
    }
    
    /**
     * Confirma la compra y obtiene la factura
     */
    public Factura confirmarCompra() {
        if (compraActual.getDetalles().isEmpty()) {
            System.out.println("✗ No hay boletos en el carrito");
            return null;
        }
        
        Factura factura = serviceClient.comprarBoletos(compraActual);
        
        if (factura != null) {
            // Limpiar carrito
            compraActual = new CompraRequest();
        }
        
        return factura;
    }
    
    /**
     * Genera reporte de ventas para un partido
     */
    public ReporteVentas generarReporte(Integer codigoPartido) {
        return serviceClient.generarReporteVentas(codigoPartido);
    }
    
    /**
     * Obtiene el partido seleccionado actualmente
     */
    public PartidoFutbol getPartidoSeleccionado() {
        return partidoSeleccionado;
    }
    
    /**
     * Obtiene el carrito de compra actual
     */
    public CompraRequest getCompraActual() {
        return compraActual;
    }
    
    /**
     * Calcula el total provisional del carrito
     */
    public BigDecimal calcularTotalCarrito() {
        BigDecimal total = BigDecimal.ZERO;
        
        if (partidoSeleccionado != null) {
            for (CompraRequest.DetalleCompra detalle : compraActual.getDetalles()) {
                LocalidadPartido localidad = partidoSeleccionado.getLocalidades().stream()
                    .filter(l -> l.getCodigoLocalidad().equals(detalle.getCodigoLocalidad()))
                    .findFirst()
                    .orElse(null);
                
                if (localidad != null) {
                    BigDecimal subtotal = localidad.getPrecio()
                        .multiply(new BigDecimal(detalle.getCantidad()));
                    total = total.add(subtotal);
                }
            }
        }
        
        return total;
    }
    
    /**
     * Cierra el scanner
     */
    public void cerrar() {
        scanner.close();
    }
}
