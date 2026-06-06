package com.monster.vista;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.controlador.EscritorioController;
import com.monster.modelo.*;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import java.math.BigDecimal;

/**
 * Vista de reporte de ventas.
 */
public class ReporteView extends BorderPane {
    
    private final EscritorioController controller;
    private TextField txtCodigoPartido;
    private Text lblPartido;
    private Text lblFecha;
    private TableView<ReporteVentas.ResumenLocalidad> tablaResumen;
    private Text lblTotalVendidos;
    private Text lblTotalRecaudado;
    
    public ReporteView(EscritorioController controller) {
        this.controller = controller;
        construirInterfaz();
    }
    
    private void construirInterfaz() {
        setPadding(new Insets(15));
        
        VBox contenido = new VBox(15);
        
        // Título
        Text titulo = new Text("Reporte de Ventas por Partido");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        // Selección de partido
        HBox boxSeleccion = new HBox(10);
        boxSeleccion.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        
        Label lblCodigo = new Label("Código del Partido:");
        txtCodigoPartido = new TextField();
        txtCodigoPartido.setPromptText("Ingrese el código");
        txtCodigoPartido.setPrefWidth(150);
        
        Button btnGenerar = new Button("Generar Reporte");
        btnGenerar.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white;");
        btnGenerar.setOnAction(e -> generarReporte());
        
        boxSeleccion.getChildren().addAll(lblCodigo, txtCodigoPartido, btnGenerar);
        
        // Información del partido
        GridPane gridInfo = new GridPane();
        gridInfo.setHgap(20);
        gridInfo.setVgap(5);
        
        gridInfo.add(new Label("Partido:"), 0, 0);
        lblPartido = new Text("-");
        lblPartido.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        gridInfo.add(lblPartido, 1, 0);
        
        gridInfo.add(new Label("Fecha:"), 0, 1);
        lblFecha = new Text("-");
        gridInfo.add(lblFecha, 1, 1);
        
        // Tabla resumen
        tablaResumen = new TableView<>();
        tablaResumen.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        TableColumn<ReporteVentas.ResumenLocalidad, String> colLocalidad = 
            new TableColumn<>("Localidad");
        colLocalidad.setCellValueFactory(new PropertyValueFactory<>("localidad"));
        
        TableColumn<ReporteVentas.ResumenLocalidad, Integer> colVendidos = 
            new TableColumn<>("Vendidos");
        colVendidos.setCellValueFactory(new PropertyValueFactory<>("vendidos"));
        colVendidos.setStyle("-fx-alignment: CENTER;");
        
        TableColumn<ReporteVentas.ResumenLocalidad, BigDecimal> colRecaudado = 
            new TableColumn<>("Total Recaudado");
        colRecaudado.setCellValueFactory(new PropertyValueFactory<>("totalRecaudado"));
        colRecaudado.setStyle("-fx-alignment: CENTER-RIGHT;");
        
        tablaResumen.getColumns().addAll(colLocalidad, colVendidos, colRecaudado);
        
        // Totales
        HBox boxTotales = new HBox(30);
        boxTotales.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        
        VBox boxVendidos = new VBox(5);
        boxVendidos.setAlignment(javafx.geometry.Pos.CENTER);
        Text lblTitVendidos = new Text("TOTAL VENDIDOS");
        lblTitVendidos.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        lblTotalVendidos = new Text("0");
        lblTotalVendidos.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        lblTotalVendidos.setFill(javafx.scene.paint.Color.valueOf("#1a237e"));
        boxVendidos.getChildren().addAll(lblTitVendidos, lblTotalVendidos);
        
        VBox boxRecaudado = new VBox(5);
        boxRecaudado.setAlignment(javafx.geometry.Pos.CENTER);
        Text lblTitRecaudado = new Text("TOTAL RECAUDADO");
        lblTitRecaudado.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        lblTotalRecaudado = new Text("$0.00");
        lblTotalRecaudado.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        lblTotalRecaudado.setFill(javafx.scene.paint.Color.valueOf("#2e7d32"));
        boxRecaudado.getChildren().addAll(lblTitRecaudado, lblTotalRecaudado);
        
        boxTotales.getChildren().addAll(boxVendidos, boxRecaudado);
        
        // Agregar todo
        contenido.getChildren().addAll(titulo, boxSeleccion, gridInfo, 
            tablaResumen, boxTotales);
        setCenter(contenido);
    }
    
    private void generarReporte() {
        try {
            int codigo = Integer.parseInt(txtCodigoPartido.getText());
            ReporteVentas reporte = controller.generarReporte(codigo);
            
            if (reporte != null) {
                lblPartido.setText(reporte.getPartido());
                lblFecha.setText(reporte.getFecha());
                
                tablaResumen.getItems().clear();
                if (reporte.getResumenLocalidades() != null) {
                    tablaResumen.getItems().addAll(reporte.getResumenLocalidades());
                }
                
                lblTotalVendidos.setText(String.valueOf(reporte.getTotalVendidos()));
                lblTotalRecaudado.setText(String.format("$%.2f", reporte.getTotalRecaudado()));
            }
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Código inválido");
            alert.setContentText("Ingrese un número válido para el código del partido.");
            alert.showAndWait();
        }
    }
}
