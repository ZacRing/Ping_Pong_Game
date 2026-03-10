package com.example.PingPongProject;

import com.example.PingPongProject.Model.Game;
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
    private javafx.scene.layout.StackPane gamePane;

    @FXML
    public void initialize(){
        gameCanvas.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if(newScene != null) {
               gamePane.widthProperty().addListener((o, oldVal, newVal) ->
                       gameCanvas.setWidth(newVal.doubleValue()));
               gamePane.heightProperty().addListener((o,oldVal,newVal) ->
                       gameCanvas.setHeight(newVal.doubleValue()));
               game.start();
            }
        });

        game = new Game(gameCanvas, playerOneScore, playerTwoScore);


        gameCanvas.setFocusTraversable(true);

        gameCanvas.setOnKeyPressed(event -> {
            switch(event.getCode()) {
                case W -> game.getPlayerOneRacket().move(-20);
                case S -> game.getPlayerOneRacket().move(20);
                case UP -> game.getPlayerTwoRacket().move(-20);
                case DOWN -> game.getPlayerTwoRacket().move(20);
            }
        });

    }
}