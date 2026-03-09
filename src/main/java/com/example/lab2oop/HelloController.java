package com.example.lab2oop;

import com.example.lab2oop.Model.Game;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;


public class HelloController {

    @FXML
    private Label playerOneScore;

    @FXML
    private Label playerTwoScore;

    @FXML
    private Canvas gameCanvas;

    private Game game;

    @FXML
    public void initialize(){
        gameCanvas.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if(newScene != null) {
                gameCanvas.widthProperty().bind(gameCanvas.getScene().widthProperty());
                gameCanvas.heightProperty().bind(gameCanvas.getScene().heightProperty());
            }
        });

        game = new Game(gameCanvas, playerOneScore, playerTwoScore);
        game.start();

        gameCanvas.setFocusTraversable(true);

        gameCanvas.setOnKeyPressed(event -> {
            switch(event.getCode()) {
                case A -> game.getPlayerOneRacket().move(-20);
                case S -> game.getPlayerOneRacket().move(20);
                case UP -> game.getPlayerTwoRacket().move(-20);
                case DOWN -> game.getPlayerTwoRacket().move(20);
            }
        });

    }
}



