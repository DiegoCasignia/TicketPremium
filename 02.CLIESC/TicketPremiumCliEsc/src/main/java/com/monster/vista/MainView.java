package com.monster.vista;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.controlador.EscritorioController;
import javafx.geometry.Insets;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

/**
 * Vista principal con pestañas.
 */
public class MainView extends BorderPane {
    
    private final EscritorioController controller;
    private TabPane tabPane;
    
    public MainView(EscritorioController controller) {
        this.controller = controller;
        construirInterfaz();
    }
    
    private void construirInterfaz() {
        // Cabecera
        VBox header = crearCabecera();
        this.setTop(header);
        
        // Pestañas
        tabPane = new TabPane();
        
        Tab tabPartidos = new Tab("Partidos Disponibles");
        tabPartidos.setClosable(false);
        tabPartidos.setContent(new PartidosView(controller));
        
        Tab tabComprar = new Tab("Comprar Boletos");
        tabComprar.setClosable(false);
        tabComprar.setContent(new CompraView(controller));
        
        Tab tabReporte = new Tab("Reporte de Ventas");
        tabReporte.setClosable(false);
        tabReporte.setContent(new ReporteView(controller));
        
        tabPane.getTabs().addAll(tabPartidos, tabComprar, tabReporte);
        this.setCenter(tabPane);
        
        // Pie de página
        Text footer = new Text("© 2026 TicketPremium - Todos los derechos reservados");
        footer.setFill(Color.GRAY);
        footer.setFont(Font.font("Arial", 11));
        BorderPane.setMargin(footer, new Insets(10));
        this.setBottom(footer);
    }
    
    private VBox crearCabecera() {
        VBox header = new VBox(10);
        header.setPadding(new Insets(15));
        header.setStyle("-fx-background-color: #1a237e;");
        
        Text titulo = new Text("TICKETPREMIUM");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titulo.setFill(Color.WHITE);
        
        Text subtitulo = new Text("Sistema de Venta de Boletos Deportivos");
        subtitulo.setFont(Font.font("Arial", 14));
        subtitulo.setFill(Color.LIGHTGRAY);
        
        header.getChildren().addAll(titulo, subtitulo);
        return header;
    }
    
    public TabPane getTabPane() {
        return tabPane;
    }
}