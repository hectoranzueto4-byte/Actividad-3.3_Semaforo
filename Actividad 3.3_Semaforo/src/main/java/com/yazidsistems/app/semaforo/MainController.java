package com.yazidsistems.app.semaforo;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class MainController {

    @FXML
    private Circle luzRoja;

    @FXML
    private Circle luzAmarilla;

    @FXML
    private Circle luzVerde;

    private int estadoSemaforo = 0; // 0: Rojo, 1: Verde, 2: Amarillo
    private Timeline timeline;

    @FXML
    public void initialize() {
        // Configura e inicia la animación cuando la vista se ha cargado
        timeline = new Timeline(new KeyFrame(Duration.seconds(2), event -> cambiarColor()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void cambiarColor() {
        // Apagar todas las luces a gris
        luzRoja.setFill(Color.GRAY);
        luzAmarilla.setFill(Color.GRAY);
        luzVerde.setFill(Color.GRAY);

        // Encender la luz correspondiente según el estado
        switch (estadoSemaforo) {
            case 0:
                luzRoja.setFill(Color.RED);
                estadoSemaforo = 1; // Pasa a verde
                break;
            case 1:
                luzVerde.setFill(Color.GREEN);
                estadoSemaforo = 2; // Pasa a amarillo
                break;
            case 2:
                luzAmarilla.setFill(Color.YELLOW);
                estadoSemaforo = 0; // Pasa a rojo
                break;
        }
    }
}