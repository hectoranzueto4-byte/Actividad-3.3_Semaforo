package com.yazidsistems.app.semaforo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Carga el archivo FXML de la vista
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("main-view.fxml"));

        // Configura la escena básica
        Scene escena = new Scene(fxmlLoader.load(), 300, 400);
        primaryStage.setTitle("Simulador de Semáforo FXML");
        primaryStage.setScene(escena);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}