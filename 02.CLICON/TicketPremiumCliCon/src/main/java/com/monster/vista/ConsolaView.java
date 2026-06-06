package com.monster.vista;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.controlador.ConsolaController;
import com.monster.modelo.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * Vista del cliente consola.
 * Maneja toda la interacción con el usuario (entrada/salida).
 */
public class ConsolaView {
    
    private final ConsolaController controller;
    private final Scanner scanner;
    
    // Colores ANSI (opcional, para consolas que lo soporten)
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String RED = "\u001B[31m";
    private static final String BOLD = "\u001B[1m";
    
    public ConsolaView() {
        this.controller = new ConsolaController();
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Inicia la aplicación
     */
    public void iniciar() {
        mostrarBanner();
        
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Seleccione una opcion: ");
            
            switch (opcion) {
                case 1:
                    mostrarPartidosDisponibles();
                    break;
                case 2:
                    seleccionarPartidoYComprar();
                    break;
                case 3:
                    mostrarReporteVentas();
                    break;
                case 4:
                    salir = true;
                    break;
                default:
                    System.out.println(RED + "✗ Opción no válida" + RESET);
            }
        }
        
        System.out.println("\n" + GREEN + "¡Gracias por usar TicketPremium!" + RESET);
        controller.cerrar();
    }
    
    /**
     * Muestra el banner de la aplicación
     */
    private void mostrarBanner() {
        System.out.println(CYAN);
        System.out.println("==============================================");
        System.out.println("        TICKETPREMIUM - CLIENTE CONSOLA       ");
        System.out.println("        Venta de Boletos Deportivos           ");
        System.out.println("==============================================");
        System.out.println(RESET);
    }
    
    /**
     * Muestra el menú principal
     */
    private void mostrarMenuPrincipal() {
        System.out.println("\n" + BOLD + "--- MENU PRINCIPAL ---" + RESET);
        System.out.println("1. Ver partidos disponibles");
        System.out.println("2. Comprar boletos");
        System.out.println("3. Reporte de ventas");
        System.out.println("4. Salir");
        System.out.println("-----------------------");
    }
    
    /**
     * Muestra la lista de partidos disponibles
     */
    private void mostrarPartidosDisponibles() {
        System.out.println("\n" + BOLD + "--- PARTIDOS DISPONIBLES ---" + RESET);
        
        List<PartidoFutbol> partidos = controller.cargarPartidos();
        
        if (partidos == null || partidos.isEmpty()) {
            System.out.println(YELLOW + "No hay partidos disponibles en este momento." + RESET);
            return;
        }
        
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.println("|  #   | Partido                        | Fecha                | Lugar                    |");
        System.out.println("-------------------------------------------------------------------------------------------");
        
        for (int i = 0; i < partidos.size(); i++) {
            PartidoFutbol p = partidos.get(i);
            System.out.printf("| %-4d | %-30s | %-20s | %-24s |%n",
                (i + 1),
                p.getEquipoLocal() + " vs " + p.getEquipoVisitante(),
                p.getFechaStr(),
                acortarTexto(p.getLugar(), 24));
        }
        
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.printf("Total: %d partido(s)%n", partidos.size());
    }
    
    /**
     * Flujo de selección de partido y compra de boletos
     */
    private void seleccionarPartidoYComprar() {
        // Primero mostrar partidos
        mostrarPartidosDisponibles();
        
        List<PartidoFutbol> partidos = controller.cargarPartidos();
        if (partidos == null || partidos.isEmpty()) return;
        
        // Seleccionar partido
        int indice = leerEntero("\nSeleccione el número de partido: ") - 1;
        PartidoFutbol partido = controller.seleccionarPartido(indice);
        
        if (partido == null) {
            System.out.println(RED + "✗ Partido no valido" + RESET);
            return;
        }
        
        // Mostrar localidades
        mostrarLocalidades(partido);
        
        // Comprar boletos
        comprarBoletos();
    }
    
    /**
     * Muestra las localidades de un partido
     */
    private void mostrarLocalidades(PartidoFutbol partido) {
        System.out.println("\n" + GREEN + "Partido seleccionado: " + 
            partido.getEquipoLocal() + " vs " + partido.getEquipoVisitante() + RESET);
        System.out.println("Fecha: " + partido.getFechaStr());
        System.out.println("Lugar: " + partido.getLugar());
        
        System.out.println("\n" + BOLD + "--- LOCALIDADES DISPONIBLES ---" + RESET);
        
        if (partido.getLocalidades().isEmpty()) {
            System.out.println(YELLOW + "No hay localidades disponibles." + RESET);
            return;
        }
        
        System.out.println("------------------------------------------------------");
        System.out.println("| Localidad          | Precio        | Disponibles   |");
        System.out.println("------------------------------------------------------");
        
        for (LocalidadPartido l : partido.getLocalidades()) {
            System.out.printf("| %-18s | $%-12.2f | %-13d |%n",
                l.getCodigoLocalidad(), l.getPrecio(), l.getDisponibilidad());
        }
        
        System.out.println("└--------------------┴---------------┴---------------┘");
    }
    
    /**
     * Flujo de compra de boletos
     */
    private void comprarBoletos() {
        PartidoFutbol partido = controller.getPartidoSeleccionado();
        if (partido == null) return;
        
        System.out.println("\n" + BOLD + "--- COMPRA DE BOLETOS ---" + RESET);
        System.out.println("Ingrese 'FIN' como localidad para terminar la compra.");
        System.out.println("Ingrese 'CANCELAR' para cancelar todo.");
        
        boolean comprando = true;
        while (comprando) {
            System.out.println("\n--- Agregar boleto ---");
            String codigo = leerTexto("Localidad (ej: GENERAL, TRIBUNA, PALCO): ");
            
            if (codigo.equalsIgnoreCase("FIN")) {
                comprando = false;
            } else if (codigo.equalsIgnoreCase("CANCELAR")) {
                System.out.println(YELLOW + "Compra cancelada." + RESET);
                return;
            } else {
                int cantidad = leerEntero("Cantidad de boletos: ");
                controller.agregarBoletos(codigo.toUpperCase(), cantidad);
                
                // Mostrar resumen del carrito
                mostrarResumenCarrito();
            }
        }
        
        // Confirmar compra
        if (controller.getCompraActual().getDetalles().isEmpty()) {
            System.out.println(YELLOW + "No se agregaron boletos. Compra cancelada." + RESET);
            return;
        }
        
        System.out.println("\n" + CYAN + "Resumen final del carrito:" + RESET);
        mostrarResumenCarrito();
        
        String confirmar = leerTexto("\n¿Confirmar compra? (SI/NO): ");
        if (!confirmar.equalsIgnoreCase("SI")) {
            System.out.println(YELLOW + "Compra cancelada por el usuario." + RESET);
            return;
        }
        
        // Procesar compra
        Factura factura = controller.confirmarCompra();
        if (factura != null) {
            mostrarFactura(factura);
        }
    }
    
    /**
     * Muestra el resumen del carrito de compras
     */
    private void mostrarResumenCarrito() {
        CompraRequest carrito = controller.getCompraActual();
        PartidoFutbol partido = controller.getPartidoSeleccionado();
        
        if (carrito.getDetalles().isEmpty()) {
            System.out.println(YELLOW + "Carrito vacío" + RESET);
            return;
        }
        
        System.out.println("\n---------------------------------------------------------");
        System.out.println("| Localidad          | Cantidad | P. Unit.  | Subtotal  |");
        System.out.println("---------------------------------------------------------");
        
        for (CompraRequest.DetalleCompra d : carrito.getDetalles()) {
            LocalidadPartido l = partido.getLocalidades().stream()
                .filter(loc -> loc.getCodigoLocalidad().equals(d.getCodigoLocalidad()))
                .findFirst().orElse(null);
            
            if (l != null) {
                BigDecimal subtotal = l.getPrecio().multiply(new BigDecimal(d.getCantidad()));
                System.out.printf("| %-18s | %8d | $%8.2f | $%8.2f |%n",
                    d.getCodigoLocalidad(), d.getCantidad(), l.getPrecio(), subtotal);
            }
        }
        
        System.out.println("---------------------┴----------┴------------------------");
        
        BigDecimal total = controller.calcularTotalCarrito();
        BigDecimal iva = total.multiply(new BigDecimal("0.12"));
        BigDecimal totalConIva = total.add(iva);
        
        System.out.printf("| Subtotal:                                 | $%8.2f |%n", total);
        System.out.printf("| IVA (12%%):                                | $%8.2f |%n", iva);
        System.out.printf("| TOTAL:                                    | $%8.2f |%n", totalConIva);
        System.out.println("---------------------------------------------------------");
    }
    
    /**
     * Muestra la factura generada
     */
    private void mostrarFactura(Factura factura) {
        System.out.println("\n" + GREEN);
        System.out.println("╔==============================================╗");
        System.out.println("║              FACTURA DE COMPRA               ║");
        System.out.println("╠==============================================╣");
        System.out.printf("║ Nº Factura: %-32s ║%n", factura.getNumeroFactura());
        System.out.printf("║ Fecha:      %-32s ║%n", factura.getFechaEmision());
        System.out.printf("║ Partido:    %-32s ║%n", acortarTexto(factura.getPartido(), 32));
        System.out.println("╠==============================================╣");
        System.out.println("║            DETALLE DE COMPRA                 ║");
        System.out.println("╠===============╦==========╦==========╦========╣");
        System.out.println("║ Localidad     ║ Cantidad ║ P. Unit  ║ Subtot ║");
        System.out.println("╠===============╬==========╬==========╬========╣");
        
        for (Factura.DetalleFactura df : factura.getDetallesFactura()) {
            System.out.printf("║ %-13s ║ %8d ║ $%7.2f ║ $%5.2f ║%n",
                df.getLocalidad(), df.getCantidad(), 
                df.getPrecioUnitario(), df.getSubtotal());
        }
        
        System.out.println("╠===============╩==========╩==========╩========╣");
        System.out.printf("║ Subtotal:                         $%8.2f ║%n", factura.getSubtotal());
        System.out.printf("║ IVA (12%%):                        $%8.2f ║%n", factura.getIva());
        System.out.printf("║ TOTAL:                            $%8.2f ║%n", factura.getTotal());
        System.out.println("╚==============================================╝");
        System.out.println(RESET);
    }
    
    /**
     * Muestra el reporte de ventas
     */
    private void mostrarReporteVentas() {
        System.out.println("\n" + BOLD + "--- REPORTE DE VENTAS ---" + RESET);
        
        // Mostrar partidos disponibles
        List<PartidoFutbol> partidos = controller.cargarPartidos();
        if (partidos == null || partidos.isEmpty()) {
            System.out.println(YELLOW + "No hay partidos para generar reporte." + RESET);
            return;
        }
        
        System.out.println("Partidos disponibles para reporte:");
        for (int i = 0; i < partidos.size(); i++) {
            PartidoFutbol p = partidos.get(i);
            System.out.printf("  %d. %s vs %s - %s%n", 
                p.getCodigo(), p.getEquipoLocal(), p.getEquipoVisitante(), p.getFechaStr());
        }
        
        int codigo = leerEntero("\nIngrese el código del partido: ");
        
        ReporteVentas reporte = controller.generarReporte(codigo);
        
        if (reporte == null) {
            System.out.println(RED + "✗ No se pudo generar el reporte." + RESET);
            return;
        }
        
        // Mostrar reporte
        System.out.println("\n" + CYAN);
        System.out.println("╔==============================================╗");
        System.out.println("║         RESUMEN DE VENTAS DE UN PARTIDO      ║");
        System.out.println("╠==============================================╣");
        System.out.printf("║ Partido: %-35s ║%n", acortarTexto(reporte.getPartido(), 35));
        System.out.printf("║ Fecha:   %-35s ║%n", reporte.getFecha());
        System.out.println("╠===============╦==============╦===============╣");
        System.out.println("║ Localidad     ║ Vendidos     ║ Recaudado     ║");
        System.out.println("╠===============╬==============╬===============╣");
        
        for (ReporteVentas.ResumenLocalidad rl : reporte.getResumenLocalidades()) {
            System.out.printf("║ %-13s ║ %12d ║ $%12.2f ║%n",
                rl.getLocalidad(), rl.getVendidos(), rl.getTotalRecaudado());
        }
        
        System.out.println("╠===============╩==============╩===============╣");
        System.out.printf("║ TOTAL VENDIDOS:    %12d                ║%n", reporte.getTotalVendidos());
        System.out.printf("║ TOTAL RECAUDADO:   $%12.2f                ║%n", reporte.getTotalRecaudado());
        System.out.println("╚==============================================╝");
        System.out.println(RESET);
    }
    
    // ==================== MÉTODOS AUXILIARES ====================
    
    /**
     * Lee un texto del usuario
     */
    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
    
    /**
     * Lee un número entero del usuario
     */
    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(RED + "✗ Ingrese un número válido" + RESET);
            }
        }
    }
    
    /**
     * Acorta un texto a una longitud máxima
     */
    private String acortarTexto(String texto, int maxLength) {
        if (texto == null) return "";
        if (texto.length() <= maxLength) return texto;
        return texto.substring(0, maxLength - 3) + "...";
    }
}