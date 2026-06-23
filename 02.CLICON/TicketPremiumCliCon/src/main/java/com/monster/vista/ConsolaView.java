package com.monster.vista;

import com.monster.controlador.ConsolaController;
import com.monster.modelo.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ConsolaView {

    private final ConsolaController controller;
    private final Scanner scanner;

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

    public void iniciar() {
        mostrarBanner();
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1 -> mostrarPartidosDisponibles();
                case 2 -> seleccionarPartidoYComprar();
                case 3 -> mostrarReporteVentas();
                case 4 -> menuAdministracion();
                case 5 -> salir = true;
                default -> System.out.println(RED + "Opción no válida" + RESET);
            }
        }
        System.out.println("\n" + GREEN + "¡Gracias por usar TicketPremium!" + RESET);
        controller.cerrar();
    }

    private void mostrarBanner() {
        System.out.println(CYAN);
        System.out.println("==============================================");
        System.out.println("        TICKETPREMIUM - CLIENTE CONSOLA       ");
        System.out.println("        Venta de Boletos Deportivos           ");
        System.out.println("==============================================");
        System.out.println(RESET);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n" + BOLD + "--- MENU PRINCIPAL ---" + RESET);
        System.out.println("1. Ver partidos disponibles");
        System.out.println("2. Comprar boletos");
        System.out.println("3. Reporte de ventas");
        System.out.println("4. Administracion");
        System.out.println("5. Salir");
        System.out.println("-----------------------");
    }

    // ========== MENU ADMINISTRACION ==========

    private void menuAdministracion() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n" + BOLD + "--- ADMINISTRACION ---" + RESET);
            System.out.println("1. Gestionar Partidos");
            System.out.println("2. Gestionar Estadios");
            System.out.println("3. Gestionar Localidades (secciones)");
            System.out.println("4. Gestionar Asientos");
            System.out.println("5. Gestionar Usuarios");
            System.out.println("6. Volver al menu principal");
            int op = leerEntero("Seleccione: ");
            switch (op) {
                case 1 -> menuCrudPartidos();
                case 2 -> menuCrudEstadios();
                case 3 -> menuCrudLocalidades();
                case 4 -> menuCrudAsientos();
                case 5 -> menuCrudUsuarios();
                case 6 -> salir = true;
                default -> System.out.println(RED + "Opción no válida" + RESET);
            }
        }
    }

    private void menuCrudPartidos() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n" + BOLD + "--- CRUD PARTIDOS ---" + RESET);
            System.out.println("1. Listar todos los partidos");
            System.out.println("2. Buscar partido por codigo");
            System.out.println("3. Insertar partido");
            System.out.println("4. Actualizar partido");
            System.out.println("5. Eliminar partido");
            System.out.println("6. Volver");
            int op = leerEntero("Seleccione: ");
            switch (op) {
                case 1 -> {
                    List<PartidoFutbol> lista = controller.consultarTodosLosPartidos();
                    if (lista.isEmpty()) { System.out.println(YELLOW + "No hay partidos registrados." + RESET); }
                    else { for (PartidoFutbol p : lista) System.out.println("  " + p); }
                }
                case 2 -> {
                    int cod = leerEntero("Codigo de partido: ");
                    PartidoFutbol p = controller.consultarPartido(cod);
                    if (p == null) System.out.println(RED + "Partido no encontrado." + RESET);
                    else System.out.println("  " + p);
                }
                case 3 -> {
                    PartidoFutbol p = new PartidoFutbol();
                    p.setEquipoLocal(leerTexto("Equipo local: "));
                    p.setEquipoVisitante(leerTexto("Equipo visitante: "));
                    p.setFechaStr(leerTexto("Fecha (yyyy-MM-dd'T'HH:mm:ss): "));
                    p.setLugar(leerTexto("Lugar: "));
                    String eid = leerTexto("ID Estadio (opcional): ");
                    if (!eid.isEmpty()) p.setIdEstadio(Integer.parseInt(eid));
                    PartidoFutbol res = controller.insertarPartido(p);
                    System.out.println(GREEN + "Partido insertado! Codigo: " + res.getCodigo() + RESET);
                }
                case 4 -> {
                    PartidoFutbol p = new PartidoFutbol();
                    p.setCodigo(leerEntero("Codigo del partido a actualizar: "));
                    p.setEquipoLocal(leerTexto("Equipo local: "));
                    p.setEquipoVisitante(leerTexto("Equipo visitante: "));
                    p.setFechaStr(leerTexto("Fecha (yyyy-MM-dd'T'HH:mm:ss): "));
                    p.setLugar(leerTexto("Lugar: "));
                    String eid = leerTexto("ID Estadio (opcional): ");
                    if (!eid.isEmpty()) p.setIdEstadio(Integer.parseInt(eid));
                    boolean ok = controller.actualizarPartido(p);
                    System.out.println(ok ? GREEN + "Partido actualizado!" + RESET : RED + "Error al actualizar." + RESET);
                }
                case 5 -> {
                    int cod = leerEntero("Codigo del partido a eliminar: ");
                    boolean ok = controller.eliminarPartido(cod);
                    System.out.println(ok ? GREEN + "Partido eliminado!" + RESET : RED + "Error al eliminar." + RESET);
                }
                case 6 -> salir = true;
                default -> System.out.println(RED + "Opción no válida" + RESET);
            }
        }
    }

    private void menuCrudEstadios() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n" + BOLD + "--- CRUD ESTADIOS ---" + RESET);
            System.out.println("1. Listar estadios");
            System.out.println("2. Buscar estadio por ID");
            System.out.println("3. Insertar estadio");
            System.out.println("4. Actualizar estadio");
            System.out.println("5. Eliminar estadio");
            System.out.println("6. Volver");
            int op = leerEntero("Seleccione: ");
            switch (op) {
                case 1 -> {
                    List<Estadio> lista = controller.consultarEstadios();
                    if (lista.isEmpty()) System.out.println(YELLOW + "No hay estadios." + RESET);
                    else for (Estadio e : lista) {
                        System.out.printf("  [%d] %s | %s | %s | Cap: %d%n",
                            e.getIdEstadio(), e.getNombre(), e.getCiudad(), e.getDireccion(), e.getCapacidadTotal());
                    }
                }
                case 2 -> {
                    int id = leerEntero("ID del estadio: ");
                    Estadio e = controller.consultarEstadio(id);
                    if (e == null) System.out.println(RED + "Estadio no encontrado." + RESET);
                    else System.out.printf("  [%d] %s | %s | Cap: %d%n", e.getIdEstadio(), e.getNombre(), e.getCiudad(), e.getCapacidadTotal());
                }
                case 3 -> {
                    Estadio e = new Estadio();
                    e.setNombre(leerTexto("Nombre: "));
                    e.setDireccion(leerTexto("Direccion: "));
                    e.setCiudad(leerTexto("Ciudad: "));
                    e.setCapacidadTotal(leerEntero("Capacidad total: "));
                    Estadio res = controller.insertarEstadio(e);
                    System.out.println(GREEN + "Estadio insertado! ID: " + res.getIdEstadio() + RESET);
                }
                case 4 -> {
                    Estadio e = new Estadio();
                    e.setIdEstadio(leerEntero("ID del estadio: "));
                    e.setNombre(leerTexto("Nombre: "));
                    e.setDireccion(leerTexto("Direccion: "));
                    e.setCiudad(leerTexto("Ciudad: "));
                    e.setCapacidadTotal(leerEntero("Capacidad total: "));
                    boolean ok = controller.actualizarEstadio(e);
                    System.out.println(ok ? GREEN + "Estadio actualizado!" + RESET : RED + "Error." + RESET);
                }
                case 5 -> {
                    int id = leerEntero("ID del estadio a eliminar: ");
                    boolean ok = controller.eliminarEstadio(id);
                    System.out.println(ok ? GREEN + "Estadio eliminado!" + RESET : RED + "Error." + RESET);
                }
                case 6 -> salir = true;
                default -> System.out.println(RED + "Opción no válida" + RESET);
            }
        }
    }

    private void menuCrudLocalidades() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n" + BOLD + "--- CRUD LOCALIDADES (SECCIONES) ---" + RESET);
            System.out.println("1. Listar localidades por estadio");
            System.out.println("2. Insertar localidad");
            System.out.println("3. Actualizar localidad");
            System.out.println("4. Eliminar localidad");
            System.out.println("5. Volver");
            int op = leerEntero("Seleccione: ");
            switch (op) {
                case 1 -> {
                    int idEst = leerEntero("ID del estadio: ");
                    List<Localidad> lista = controller.consultarLocalidadesPorEstadio(idEst);
                    if (lista.isEmpty()) System.out.println(YELLOW + "No hay localidades." + RESET);
                    else for (Localidad l : lista) {
                        System.out.printf("  [%d] %s | Capacidad: %d%n", l.getIdLocalidad(), l.getNombre(), l.getCapacidad());
                    }
                }
                case 2 -> {
                    Localidad l = new Localidad();
                    l.setIdEstadio(leerEntero("ID del estadio: "));
                    l.setNombre(leerTexto("Nombre de la seccion (ej: PALCO, TRIBUNA): "));
                    l.setCapacidad(leerEntero("Capacidad: "));
                    Localidad res = controller.insertarLocalidad(l);
                    System.out.println(GREEN + "Localidad insertada! ID: " + res.getIdLocalidad() + RESET);
                }
                case 3 -> {
                    Localidad l = new Localidad();
                    l.setIdLocalidad(leerEntero("ID de la localidad: "));
                    l.setNombre(leerTexto("Nombre: "));
                    l.setCapacidad(leerEntero("Capacidad: "));
                    boolean ok = controller.actualizarLocalidad(l);
                    System.out.println(ok ? GREEN + "Localidad actualizada!" + RESET : RED + "Error." + RESET);
                }
                case 4 -> {
                    int id = leerEntero("ID de la localidad a eliminar: ");
                    boolean ok = controller.eliminarLocalidad(id);
                    System.out.println(ok ? GREEN + "Localidad eliminada!" + RESET : RED + "Error." + RESET);
                }
                case 5 -> salir = true;
                default -> System.out.println(RED + "Opción no válida" + RESET);
            }
        }
    }

    private void menuCrudAsientos() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n" + BOLD + "--- CRUD ASIENTOS ---" + RESET);
            System.out.println("1. Listar asientos por localidad");
            System.out.println("2. Insertar asiento");
            System.out.println("3. Eliminar asiento");
            System.out.println("4. Volver");
            int op = leerEntero("Seleccione: ");
            switch (op) {
                case 1 -> {
                    int idLoc = leerEntero("ID de la localidad: ");
                    List<Asiento> lista = controller.consultarAsientosPorLocalidad(idLoc);
                    if (lista.isEmpty()) System.out.println(YELLOW + "No hay asientos." + RESET);
                    else for (Asiento a : lista) {
                        System.out.printf("  [%d] Asiento %s%n", a.getIdAsiento(), a.getNumero());
                    }
                }
                case 2 -> {
                    Asiento a = new Asiento();
                    a.setIdLocalidad(leerEntero("ID de la localidad: "));
                    a.setNumero(leerTexto("Numero de asiento (ej: A1, B12): "));
                    Asiento res = controller.insertarAsiento(a);
                    System.out.println(GREEN + "Asiento insertado! ID: " + res.getIdAsiento() + RESET);
                }
                case 3 -> {
                    int id = leerEntero("ID del asiento a eliminar: ");
                    boolean ok = controller.eliminarAsiento(id);
                    System.out.println(ok ? GREEN + "Asiento eliminado!" + RESET : RED + "Error." + RESET);
                }
                case 4 -> salir = true;
                default -> System.out.println(RED + "Opción no válida" + RESET);
            }
        }
    }

    private void menuCrudUsuarios() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n" + BOLD + "--- CRUD USUARIOS ---" + RESET);
            System.out.println("1. Listar usuarios");
            System.out.println("2. Buscar usuario por ID");
            System.out.println("3. Insertar usuario");
            System.out.println("4. Actualizar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("6. Volver");
            int op = leerEntero("Seleccione: ");
            switch (op) {
                case 1 -> {
                    List<Usuario> lista = controller.consultarUsuarios();
                    if (lista.isEmpty()) System.out.println(YELLOW + "No hay usuarios." + RESET);
                    else for (Usuario u : lista) {
                        System.out.printf("  [%d] %s | %s | Rol: %s%n",
                            u.getIdUsuario(), u.getNombre(), u.getUsername(), u.getRol());
                    }
                }
                case 2 -> {
                    int id = leerEntero("ID del usuario: ");
                    Usuario u = controller.consultarUsuario(id);
                    if (u == null) System.out.println(RED + "Usuario no encontrado." + RESET);
                    else System.out.printf("  [%d] %s | %s | %s | Rol: %s%n",
                        u.getIdUsuario(), u.getNombre(), u.getEmail(), u.getUsername(), u.getRol());
                }
                case 3 -> {
                    Usuario u = new Usuario();
                    u.setNombre(leerTexto("Nombre completo: "));
                    u.setEmail(leerTexto("Email: "));
                    u.setTelefono(leerTexto("Telefono: "));
                    u.setUsername(leerTexto("Username: "));
                    u.setPassword(leerTexto("Password: "));
                    u.setRol(leerTexto("Rol (ADMIN/CLIENTE): "));
                    Usuario res = controller.insertarUsuario(u);
                    System.out.println(GREEN + "Usuario insertado! ID: " + res.getIdUsuario() + RESET);
                }
                case 4 -> {
                    Usuario u = new Usuario();
                    u.setIdUsuario(leerEntero("ID del usuario: "));
                    u.setNombre(leerTexto("Nombre: "));
                    u.setEmail(leerTexto("Email: "));
                    u.setTelefono(leerTexto("Telefono: "));
                    u.setUsername(leerTexto("Username: "));
                    u.setPassword(leerTexto("Password: "));
                    u.setRol(leerTexto("Rol (ADMIN/CLIENTE): "));
                    boolean ok = controller.actualizarUsuario(u);
                    System.out.println(ok ? GREEN + "Usuario actualizado!" + RESET : RED + "Error." + RESET);
                }
                case 5 -> {
                    int id = leerEntero("ID del usuario a eliminar: ");
                    boolean ok = controller.eliminarUsuario(id);
                    System.out.println(ok ? GREEN + "Usuario eliminado!" + RESET : RED + "Error." + RESET);
                }
                case 6 -> salir = true;
                default -> System.out.println(RED + "Opción no válida" + RESET);
            }
        }
    }

    // ========== OPERACIONES EXISTENTES ==========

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
                p.getFechaStr() != null ? p.getFechaStr() : "",
                acortarTexto(p.getLugar(), 24));
        }
        System.out.println("-------------------------------------------------------------------------------------------");
        System.out.printf("Total: %d partido(s)%n", partidos.size());
    }

    private void seleccionarPartidoYComprar() {
        mostrarPartidosDisponibles();
        List<PartidoFutbol> partidos = controller.cargarPartidos();
        if (partidos == null || partidos.isEmpty()) return;
        int indice = leerEntero("\nSeleccione el numero de partido: ") - 1;
        PartidoFutbol partido = controller.seleccionarPartido(indice);
        if (partido == null) {
            System.out.println(RED + "Partido no valido" + RESET);
            return;
        }
        mostrarLocalidades(partido);
        comprarBoletos();
    }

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
        System.out.println("------------------------------------------------------");
    }

    private void comprarBoletos() {
        PartidoFutbol partido = controller.getPartidoSeleccionado();
        if (partido == null) return;
        System.out.println("\n" + BOLD + "--- COMPRA DE BOLETOS ---" + RESET);
        System.out.println("Ingrese 'FIN' como localidad para terminar.");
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
                mostrarResumenCarrito();
            }
        }
        if (controller.getCompraActual().getDetalles().isEmpty()) {
            System.out.println(YELLOW + "No se agregaron boletos." + RESET);
            return;
        }
        System.out.println("\n" + CYAN + "Resumen final del carrito:" + RESET);
        mostrarResumenCarrito();
        String confirmar = leerTexto("\nConfirmar compra? (SI/NO): ");
        if (!confirmar.equalsIgnoreCase("SI")) {
            System.out.println(YELLOW + "Compra cancelada." + RESET);
            return;
        }
        Factura factura = controller.confirmarCompra();
        if (factura != null) {
            mostrarFactura(factura);
        }
    }

    private void mostrarResumenCarrito() {
        CompraRequest carrito = controller.getCompraActual();
        PartidoFutbol partido = controller.getPartidoSeleccionado();
        if (carrito.getDetalles().isEmpty()) {
            System.out.println(YELLOW + "Carrito vacio" + RESET);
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
        System.out.println("---------------------------------------------------------");
        BigDecimal total = controller.calcularTotalCarrito();
        BigDecimal iva = total.multiply(new BigDecimal("0.12"));
        System.out.printf("| Subtotal:                                 | $%8.2f |%n", total);
        System.out.printf("| IVA (12%%):                                | $%8.2f |%n", iva);
        System.out.printf("| TOTAL:                                    | $%8.2f |%n", total.add(iva));
        System.out.println("---------------------------------------------------------");
    }

    private void mostrarFactura(Factura factura) {
        System.out.println("\n" + GREEN);
        System.out.println("================================================");
        System.out.println("              FACTURA DE COMPRA                 ");
        System.out.println("================================================");
        System.out.printf(" N Factura: %-32s %n", factura.getNumeroFactura());
        System.out.printf(" Fecha:      %-32s %n", factura.getFechaEmision());
        System.out.printf(" Partido:    %-32s %n", acortarTexto(factura.getPartido(), 32));
        System.out.println("================================================");
        System.out.println("           DETALLE DE COMPRA                    ");
        System.out.println("=====================+=========+========+=======");
        System.out.println(" Localidad           | Cantidad| P. Unit| Subtot");
        System.out.println("=====================+=========+========+=======");
        for (Factura.DetalleFactura df : factura.getDetallesFactura()) {
            System.out.printf(" %-19s | %7d | $%6.2f | $%5.2f %n",
                df.getLocalidad(), df.getCantidad(), df.getPrecioUnitario(), df.getSubtotal());
        }
        System.out.println("=====================+=========+========+=======");
        System.out.printf(" Subtotal:                          $%8.2f %n", factura.getSubtotal());
        System.out.printf(" IVA (12%%):                         $%8.2f %n", factura.getIva());
        System.out.printf(" TOTAL:                             $%8.2f %n", factura.getTotal());
        System.out.println("================================================");
        System.out.println(RESET);
    }

    private void mostrarReporteVentas() {
        System.out.println("\n" + BOLD + "--- REPORTE DE VENTAS ---" + RESET);
        List<PartidoFutbol> partidos = controller.cargarPartidos();
        if (partidos == null || partidos.isEmpty()) {
            System.out.println(YELLOW + "No hay partidos para generar reporte." + RESET);
            return;
        }
        System.out.println("Partidos disponibles:");
        for (PartidoFutbol p : partidos) {
            System.out.printf("  [%d] %s vs %s - %s%n", p.getCodigo(), p.getEquipoLocal(), p.getEquipoVisitante(), p.getFechaStr());
        }
        int codigo = leerEntero("\nIngrese el codigo del partido: ");
        ReporteVentas reporte = controller.generarReporte(codigo);
        if (reporte == null) {
            System.out.println(RED + "No se pudo generar el reporte." + RESET);
            return;
        }
        System.out.println("\n" + CYAN);
        System.out.println("================================================");
        System.out.println("         RESUMEN DE VENTAS DE UN PARTIDO        ");
        System.out.println("================================================");
        System.out.printf(" Partido: %-35s %n", acortarTexto(reporte.getPartido(), 35));
        System.out.printf(" Fecha:   %-35s %n", reporte.getFecha());
        System.out.println("======================+==============+==========");
        System.out.println(" Localidad            | Vendidos     | Recaudado");
        System.out.println("======================+==============+==========");
        for (ReporteVentas.ResumenLocalidad rl : reporte.getResumenLocalidades()) {
            System.out.printf(" %-20s | %12d | $%8.2f %n",
                rl.getLocalidad(), rl.getVendidos(), rl.getTotalRecaudado());
        }
        System.out.println("======================+==============+==========");
        System.out.printf(" TOTAL VENDIDOS:    %12d %n", reporte.getTotalVendidos());
        System.out.printf(" TOTAL RECAUDADO:   $%12.2f %n", reporte.getTotalRecaudado());
        System.out.println("================================================");
        
        // Detalle por comprador
        if (reporte.getDetalleVentas() != null && !reporte.getDetalleVentas().isEmpty()) {
            System.out.println("\n" + CYAN);
            System.out.println("================================================");
            System.out.println("        DETALLE DE VENTAS POR COMPRADOR        ");
            System.out.println("================================================");
            System.out.println(" Nombre              | Teléfono    | Cédula      | Localidad | Cant | Asientos  | Subtotal");
            System.out.println("=====================+=============+=============+===========+======+===========+==========");
            for (ReporteVentas.DetalleVenta dv : reporte.getDetalleVentas()) {
                System.out.printf(" %-18s | %-11s | %-11s | %-9s | %4d | %-9s | $%6.2f %n",
                    acortarTexto(dv.getNombre(), 18),
                    dv.getTelefono() != null ? dv.getTelefono() : "-",
                    dv.getCedula() != null ? dv.getCedula() : "-",
                    dv.getLocalidad(),
                    dv.getCantidad() != null ? dv.getCantidad() : 0,
                    dv.getAsientos() != null ? dv.getAsientos() : "-",
                    dv.getSubtotal() != null ? dv.getSubtotal() : BigDecimal.ZERO);
            }
            System.out.println("================================================");
        }
        
        System.out.println(RESET);
    }

    // ========== AUXILIARES ==========

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(RED + "Ingrese un numero valido" + RESET);
            }
        }
    }

    private String acortarTexto(String texto, int maxLength) {
        if (texto == null) return "";
        if (texto.length() <= maxLength) return texto;
        return texto.substring(0, maxLength - 3) + "...";
    }
}
