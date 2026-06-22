package com.monster.controlador;

import com.monster.modelo.*;
import com.monster.servicio.TicketPremiumCrudClient;
import com.monster.servicio.TicketPremiumServiceClient;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsolaController {

    private final TicketPremiumServiceClient serviceClient;
    private final TicketPremiumCrudClient crudClient;
    private final Scanner scanner;

    private List<PartidoFutbol> partidosDisponibles;
    private PartidoFutbol partidoSeleccionado;
    private CompraRequest compraActual;

    public ConsolaController() {
        this.serviceClient = new TicketPremiumServiceClient();
        this.crudClient = new TicketPremiumCrudClient();
        this.scanner = new Scanner(System.in);
        this.compraActual = new CompraRequest();
    }

    // ========== OPERACIONES EXISTENTES ==========

    public List<PartidoFutbol> cargarPartidos() {
        partidosDisponibles = serviceClient.consultarPartidosDisponibles();
        return partidosDisponibles;
    }

    public PartidoFutbol seleccionarPartido(int indice) {
        if (partidosDisponibles == null || indice < 0 || indice >= partidosDisponibles.size()) {
            return null;
        }
        partidoSeleccionado = partidosDisponibles.get(indice);
        compraActual.setCodigoPartido(partidoSeleccionado.getCodigo());
        compraActual.getDetalles().clear();
        List<LocalidadPartido> localidades = 
            serviceClient.consultarLocalidades(partidoSeleccionado.getCodigo());
        partidoSeleccionado.setLocalidades(localidades);
        return partidoSeleccionado;
    }

    public boolean agregarBoletos(String codigoLocalidad, int cantidad) {
        LocalidadPartido localidad = partidoSeleccionado.getLocalidades().stream()
            .filter(l -> l.getCodigoLocalidad().equalsIgnoreCase(codigoLocalidad))
            .findFirst().orElse(null);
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
        CompraRequest.DetalleCompra detalle = new CompraRequest.DetalleCompra(codigoLocalidad, cantidad);
        compraActual.getDetalles().add(detalle);
        BigDecimal subtotal = localidad.getPrecio().multiply(new BigDecimal(cantidad));
        System.out.printf("✓ Agregado: %d boleto(s) %s - Subtotal: $%.2f%n",
            cantidad, codigoLocalidad, subtotal);
        return true;
    }

    public Factura confirmarCompra() {
        if (compraActual.getDetalles().isEmpty()) {
            System.out.println("✗ No hay boletos en el carrito");
            return null;
        }
        Factura factura = serviceClient.comprarBoletos(compraActual);
        if (factura != null) {
            compraActual = new CompraRequest();
        }
        return factura;
    }

    public ReporteVentas generarReporte(Integer codigoPartido) {
        return serviceClient.generarReporteVentas(codigoPartido);
    }

    public PartidoFutbol getPartidoSeleccionado() { return partidoSeleccionado; }
    public CompraRequest getCompraActual() { return compraActual; }

    public BigDecimal calcularTotalCarrito() {
        BigDecimal total = BigDecimal.ZERO;
        if (partidoSeleccionado != null) {
            for (CompraRequest.DetalleCompra detalle : compraActual.getDetalles()) {
                LocalidadPartido localidad = partidoSeleccionado.getLocalidades().stream()
                    .filter(l -> l.getCodigoLocalidad().equals(detalle.getCodigoLocalidad()))
                    .findFirst().orElse(null);
                if (localidad != null) {
                    total = total.add(localidad.getPrecio().multiply(new BigDecimal(detalle.getCantidad())));
                }
            }
        }
        return total;
    }

    // ========== CRUD PARTIDOS ==========

    public List<PartidoFutbol> consultarTodosLosPartidos() {
        return crudClient.consultarTodosLosPartidos();
    }

    public PartidoFutbol consultarPartido(Integer codigo) {
        return crudClient.consultarPartido(codigo);
    }

    public PartidoFutbol insertarPartido(PartidoFutbol p) {
        return crudClient.insertarPartido(p);
    }

    public boolean actualizarPartido(PartidoFutbol p) {
        return crudClient.actualizarPartido(p);
    }

    public boolean eliminarPartido(Integer codigo) {
        return crudClient.eliminarPartido(codigo);
    }

    // ========== CRUD ESTADIOS ==========

    public List<Estadio> consultarEstadios() {
        return crudClient.consultarEstadios();
    }

    public Estadio consultarEstadio(Integer id) {
        return crudClient.consultarEstadio(id);
    }

    public Estadio insertarEstadio(Estadio e) {
        return crudClient.insertarEstadio(e);
    }

    public boolean actualizarEstadio(Estadio e) {
        return crudClient.actualizarEstadio(e);
    }

    public boolean eliminarEstadio(Integer id) {
        return crudClient.eliminarEstadio(id);
    }

    // ========== CRUD LOCALIDADES (SECCIONES) ==========

    public List<Localidad> consultarLocalidadesPorEstadio(Integer idEstadio) {
        return crudClient.consultarLocalidadesPorEstadio(idEstadio);
    }

    public Localidad insertarLocalidad(Localidad l) {
        return crudClient.insertarLocalidad(l);
    }

    public boolean actualizarLocalidad(Localidad l) {
        return crudClient.actualizarLocalidad(l);
    }

    public boolean eliminarLocalidad(Integer id) {
        return crudClient.eliminarLocalidad(id);
    }

    // ========== CRUD ASIENTOS ==========

    public List<Asiento> consultarAsientosPorLocalidad(Integer idLocalidad) {
        return crudClient.consultarAsientosPorLocalidad(idLocalidad);
    }

    public Asiento insertarAsiento(Asiento a) {
        return crudClient.insertarAsiento(a);
    }

    public boolean eliminarAsiento(Integer id) {
        return crudClient.eliminarAsiento(id);
    }

    // ========== CRUD USUARIOS ==========

    public List<Usuario> consultarUsuarios() {
        return crudClient.consultarUsuarios();
    }

    public Usuario consultarUsuario(Integer id) {
        return crudClient.consultarUsuario(id);
    }

    public Usuario insertarUsuario(Usuario u) {
        return crudClient.insertarUsuario(u);
    }

    public boolean actualizarUsuario(Usuario u) {
        return crudClient.actualizarUsuario(u);
    }

    public boolean eliminarUsuario(Integer id) {
        return crudClient.eliminarUsuario(id);
    }

    public void cerrar() {
        scanner.close();
    }
}
