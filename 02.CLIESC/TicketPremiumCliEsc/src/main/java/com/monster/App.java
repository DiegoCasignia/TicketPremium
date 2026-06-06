package com.monster;

import com.monster.controlador.EscritorioController;
import com.monster.vista.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {
    
    private EscritorioController controller;

    @Override
    public void start(Stage primaryStage) {
        controller = new EscritorioController();
        
        MainView mainView = new MainView(controller);
        Scene scene = new Scene(mainView, 900, 650);
        
        // Cargar CSS (opcional)
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        
        primaryStage.setTitle("TicketPremium - Venta de Boletos Deportivos");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }
    
    @Override
    public void stop() {
        System.out.println("TicketPremium Escritorio - Cerrado");
    }

    public static void main(String[] args) {
        launch();
    }

}