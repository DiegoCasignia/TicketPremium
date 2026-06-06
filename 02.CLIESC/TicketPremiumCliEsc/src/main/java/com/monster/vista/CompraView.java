package com.monster.vista;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.controlador.EscritorioController;
import com.monster.modelo.*;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import java.math.BigDecimal;

/**
 * Vista de compra de boletos.
 */
public class CompraView extends BorderPane {
    
    private final EscritorioController controller;
    
    // Selector de partido
    private ComboBox<PartidoFutbol> comboPartidos;
    private TableView<LocalidadPartido> tablaLocalidades;
    
    // Compra
    private ComboBox<LocalidadPartido> comboLocalidad;
    private Spinner<Integer> spinnerCantidad;
    private Text lblMensaje;
    
    // Carrito
    private ListView<String> listaCarrito;
    private Text lblSubtotal;
    private Text lblIva;
    private Text lblTotal;
    
    public CompraView(EscritorioController controller) {
        this.controller = controller;
        construirInterfaz();
    }
    
    private void construirInterfaz() {
        setPadding(new Insets(15));
        
        // Panel izquierdo: Selección
        VBox panelIzquierdo = crearPanelSeleccion();
        
        // Panel derecho: Carrito
        VBox panelDerecho = crearPanelCarrito();
        
        // Split pane
        SplitPane splitPane = new SplitPane(panelIzquierdo, panelDerecho);
        splitPane.setDividerPositions(0.5);
        
        setCenter(splitPane);
    }
    
    private VBox crearPanelSeleccion() {
        VBox panel = new VBox(12);
        panel.setPadding(new Insets(10));
        panel.setStyle("-fx-border-color: #ccc; -fx-border-radius: 5px;");
        
        Text titulo = new Text("1. Seleccionar Partido");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        comboPartidos = new ComboBox<>();
        comboPartidos.setPromptText("Seleccione un partido...");
        comboPartidos.setMaxWidth(Double.MAX_VALUE);
        comboPartidos.setOnAction(e -> seleccionarPartido());
        
        // Botón cargar partidos
        Button btnCargar = new Button("Cargar Partidos");
        btnCargar.setOnAction(e -> cargarPartidos());
        
        HBox boxPartido = new HBox(10, comboPartidos, btnCargar);
        
        // Tabla de localidades
        Text tituloLocalidades = new Text("2. Localidades Disponibles");
        tituloLocalidades.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        tablaLocalidades = new TableView<>();
        tablaLocalidades.setPrefHeight(150);
        tablaLocalidades.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        TableColumn<LocalidadPartido, String> colLoc = new TableColumn<>("Localidad");
        colLoc.setCellValueFactory(new PropertyValueFactory<>("codigoLocalidad"));
        
        TableColumn<LocalidadPartido, BigDecimal> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPrecio.setStyle("-fx-alignment: CENTER-RIGHT;");
        
        TableColumn<LocalidadPartido, Integer> colDisp = new TableColumn<>("Disponibles");
        colDisp.setCellValueFactory(new PropertyValueFactory<>("disponibilidad"));
        colDisp.setStyle("-fx-alignment: CENTER;");
        
        tablaLocalidades.getColumns().addAll(colLoc, colPrecio, colDisp);
        
        // Agregar al carrito
        Text tituloAgregar = new Text("3. Agregar al Carrito");
        tituloAgregar.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        comboLocalidad = new ComboBox<>();
        comboLocalidad.setPromptText("Localidad");
        comboLocalidad.setMaxWidth(Double.MAX_VALUE);
        
        spinnerCantidad = new Spinner<>(1, 100, 1);
        spinnerCantidad.setEditable(true);
        spinnerCantidad.setMaxWidth(100);
        
        Button btnAgregar = new Button("Agregar →");
        btnAgregar.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white;");
        btnAgregar.setOnAction(e -> agregarAlCarrito());
        
        HBox boxAgregar = new HBox(10, comboLocalidad, new Label("Cant:"), 
            spinnerCantidad, btnAgregar);
        boxAgregar.setAlignment(Pos.CENTER_LEFT);
        
        lblMensaje = new Text("");
        lblMensaje.setFont(Font.font("Arial", 12));
        
        panel.getChildren().addAll(titulo, boxPartido, 
            tituloLocalidades, tablaLocalidades,
            tituloAgregar, boxAgregar, lblMensaje);
        
        return panel;
    }
    
    private VBox crearPanelCarrito() {
        VBox panel = new VBox(12);
        panel.setPadding(new Insets(10));
        panel.setStyle("-fx-border-color: #ccc; -fx-border-radius: 5px;");
        
        Text titulo = new Text("Carrito de Compras");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        listaCarrito = new ListView<>();
        listaCarrito.setPrefHeight(250);
        
        // Totales
        GridPane gridTotales = new GridPane();
        gridTotales.setHgap(10);
        gridTotales.setVgap(5);
        gridTotales.setPadding(new Insets(10));
        
        gridTotales.add(new Label("Subtotal:"), 0, 0);
        lblSubtotal = new Text("$0.00");
        gridTotales.add(lblSubtotal, 1, 0);
        
        gridTotales.add(new Label("IVA (12%):"), 0, 1);
        lblIva = new Text("$0.00");
        gridTotales.add(lblIva, 1, 1);
        
        gridTotales.add(new Label("TOTAL:"), 0, 2);
        lblTotal = new Text("$0.00");
        lblTotal.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        gridTotales.add(lblTotal, 1, 2);
        
        // Separador
        Separator sep = new Separator();
        
        // Botones
        Button btnEliminar = new Button("✕ Eliminar seleccionado");
        btnEliminar.setStyle("-fx-background-color: #c62828; -fx-text-fill: white;");
        btnEliminar.setOnAction(e -> eliminarDelCarrito());
        
        Button btnConfirmar = new Button("✓ CONFIRMAR COMPRA");
        btnConfirmar.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        btnConfirmar.setMaxWidth(Double.MAX_VALUE);
        btnConfirmar.setPrefHeight(40);
        btnConfirmar.setOnAction(e -> confirmarCompra());
        
        Button btnLimpiar = new Button("Limpiar Carrito");
        btnLimpiar.setOnAction(e -> limpiarCarrito());
        
        HBox botones = new HBox(10, btnEliminar, btnLimpiar);
        
        panel.getChildren().addAll(titulo, listaCarrito, sep, gridTotales, 
            botones, btnConfirmar);
        
        return panel;
    }
    
    private void cargarPartidos() {
        ObservableList<PartidoFutbol> partidos = controller.cargarPartidos();
        comboPartidos.setItems(partidos);
        
        if (partidos.isEmpty()) {
            lblMensaje.setText("No hay partidos disponibles");
        } else {
            lblMensaje.setText("Partidos cargados: " + partidos.size());
        }
    }
    
    private void seleccionarPartido() {
        PartidoFutbol partido = comboPartidos.getValue();
        if (partido != null) {
            ObservableList<LocalidadPartido> localidades = controller.seleccionarPartido(partido);
            tablaLocalidades.setItems(localidades);
            comboLocalidad.setItems(localidades);
            lblMensaje.setText("Partido seleccionado: " + 
                partido.getEquipoLocal() + " vs " + partido.getEquipoVisitante());
            actualizarCarrito();
        }
    }
    
    private void agregarAlCarrito() {
        LocalidadPartido localidad = comboLocalidad.getValue();
        int cantidad = spinnerCantidad.getValue();
        
        if (localidad == null) {
            lblMensaje.setText("Seleccione una localidad");
            lblMensaje.setFill(Color.RED);
            return;
        }
        
        String resultado = controller.agregarBoletos(localidad.getCodigoLocalidad(), cantidad);
        lblMensaje.setText(resultado);
        
        if (resultado.startsWith("✓")) {
            lblMensaje.setFill(Color.GREEN);
            // Recargar localidades para actualizar disponibilidad
            seleccionarPartido();
        } else {
            lblMensaje.setFill(Color.RED);
        }
        
        actualizarCarrito();
    }
    
    private void actualizarCarrito() {
        listaCarrito.getItems().clear();
        CompraRequest carrito = controller.getCompraActual();
        PartidoFutbol partido = controller.getPartidoSeleccionado();
        
        if (carrito != null && partido != null) {
            for (CompraRequest.DetalleCompra d : carrito.getDetalles()) {
                LocalidadPartido l = partido.getLocalidades().stream()
                    .filter(loc -> loc.getCodigoLocalidad().equals(d.getCodigoLocalidad()))
                    .findFirst().orElse(null);
                
                if (l != null) {
                    BigDecimal subtotal = l.getPrecio().multiply(new BigDecimal(d.getCantidad()));
                    listaCarrito.getItems().add(String.format("%s | %d x $%.2f = $%.2f",
                        d.getCodigoLocalidad(), d.getCantidad(), l.getPrecio(), subtotal));
                }
            }
        }
        
        // Actualizar totales
        BigDecimal subtotal = controller.calcularTotalCarrito();
        BigDecimal iva = subtotal.multiply(new BigDecimal("0.12"));
        BigDecimal total = subtotal.add(iva);
        
        lblSubtotal.setText(String.format("$%.2f", subtotal));
        lblIva.setText(String.format("$%.2f", iva));
        lblTotal.setText(String.format("$%.2f", total));
    }
    
    private void eliminarDelCarrito() {
        int index = listaCarrito.getSelectionModel().getSelectedIndex();
        if (index >= 0) {
            controller.eliminarDelCarrito(index);
            actualizarCarrito();
            lblMensaje.setText("Item eliminado del carrito");
            lblMensaje.setFill(Color.ORANGE);
        }
    }
    
    private void limpiarCarrito() {
        controller.getCompraActual().getDetalles().clear();
        actualizarCarrito();
        lblMensaje.setText("Carrito limpiado");
        lblMensaje.setFill(Color.ORANGE);
    }
    
    private void confirmarCompra() {
        Factura factura = controller.confirmarCompra();
        
        if (factura != null) {
            actualizarCarrito();
            mostrarFactura(factura);
            lblMensaje.setText("✓ Compra exitosa! Factura: " + factura.getNumeroFactura());
            lblMensaje.setFill(Color.GREEN);
        } else {
            lblMensaje.setText("Error: No hay items en el carrito");
            lblMensaje.setFill(Color.RED);
        }
    }
    
    private void mostrarFactura(Factura factura) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Factura de Compra");
        alert.setHeaderText("Factura Nº: " + factura.getNumeroFactura());
        
        StringBuilder contenido = new StringBuilder();
        contenido.append("Partido: ").append(factura.getPartido()).append("\n");
        contenido.append("Fecha: ").append(factura.getFechaEmision()).append("\n\n");
        contenido.append("DETALLE:\n");
        contenido.append("──────────────────────────────────\n");
        
        for (Factura.DetalleFactura df : factura.getDetallesFactura()) {
            contenido.append(String.format("%-15s %3d x $%8.2f = $%8.2f\n",
                df.getLocalidad(), df.getCantidad(), 
                df.getPrecioUnitario(), df.getSubtotal()));
        }
        
        contenido.append("──────────────────────────────────\n");
        contenido.append(String.format("Subtotal:        $%8.2f\n", factura.getSubtotal()));
        contenido.append(String.format("IVA (12%%):       $%8.2f\n", factura.getIva()));
        contenido.append(String.format("TOTAL:           $%8.2f\n", factura.getTotal()));
        
        alert.setContentText(contenido.toString());
        alert.showAndWait();
    }
}