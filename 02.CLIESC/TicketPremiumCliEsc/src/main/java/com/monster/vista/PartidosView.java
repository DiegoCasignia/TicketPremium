package com.monster.vista;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.controlador.EscritorioController;
import com.monster.modelo.PartidoFutbol;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

/**
 * Vista de partidos disponibles.
 */
public class PartidosView extends BorderPane {
    
    private final EscritorioController controller;
    private TableView<PartidoFutbol> tablaPartidos;
    private Text lblEstado;
    
    public PartidosView(EscritorioController controller) {
        this.controller = controller;
        construirInterfaz();
    }
    
    private void construirInterfaz() {
        setPadding(new Insets(15));
        
        VBox contenido = new VBox(15);
        
        // Título
        Text titulo = new Text("Partidos de Fútbol Disponibles");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        // Botón actualizar
        Button btnActualizar = new Button("⟳ Actualizar Lista");
        btnActualizar.setStyle("-fx-background-color: #1a237e; -fx-text-fill: white; -fx-font-size: 14px;");
        btnActualizar.setOnAction(e -> cargarPartidos());
        
        // Tabla de partidos
        tablaPartidos = new TableView<>();
        tablaPartidos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        TableColumn<PartidoFutbol, String> colPartido = new TableColumn<>("Partido");
        colPartido.setCellValueFactory(cell -> 
            new javafx.beans.property.SimpleStringProperty(
                cell.getValue().getEquipoLocal() + " vs " + cell.getValue().getEquipoVisitante()));
        colPartido.setPrefWidth(250);
        
        TableColumn<PartidoFutbol, String> colFecha = new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaStr"));
        colFecha.setPrefWidth(180);
        
        TableColumn<PartidoFutbol, String> colLugar = new TableColumn<>("Lugar");
        colLugar.setCellValueFactory(new PropertyValueFactory<>("lugar"));
        colLugar.setPrefWidth(300);
        
        TableColumn<PartidoFutbol, Integer> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colCodigo.setPrefWidth(70);
        
        tablaPartidos.getColumns().addAll(colPartido, colFecha, colLugar, colCodigo);
        
        // Estado
        lblEstado = new Text("Presione 'Actualizar Lista' para cargar los partidos");
        lblEstado.setFont(Font.font("Arial", 12));
        
        // Agregar componentes
        HBox topBox = new HBox(10, titulo, btnActualizar);
        topBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        
        contenido.getChildren().addAll(topBox, tablaPartidos, lblEstado);
        setCenter(contenido);
    }
    
    private void cargarPartidos() {
        lblEstado.setText("Cargando partidos...");
        
        try {
            ObservableList<PartidoFutbol> partidos = controller.cargarPartidos();
            tablaPartidos.setItems(partidos);
            
            if (partidos.isEmpty()) {
                lblEstado.setText("No hay partidos disponibles en este momento.");
            } else {
                lblEstado.setText("Partidos cargados: " + partidos.size());
            }
        } catch (Exception e) {
            lblEstado.setText("Error al cargar partidos: " + e.getMessage());
        }
    }
    
    public TableView<PartidoFutbol> getTablaPartidos() {
        return tablaPartidos;
    }
}