package com.example.lab2oop;

import com.example.lab2oop.Model.CircleCanvas;
import com.example.lab2oop.Model.CircleModel;
import com.example.lab2oop.Model.RacketModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.awt.*;

public class HelloController {

    @FXML
    private Label playerOne;

    @FXML
    private Label playerTwo;

    @FXML
    private StackPane canvasHolder;

    @FXML
    private HBox scoreBox;



    private static final double BASE_HEIGHT = 500;
    private static final double BASE_WIDTH = 500;
    private CircleCanvas canvas = new CircleCanvas(BASE_WIDTH,BASE_HEIGHT);


    private int playerOneScore = 0;
    private int playerTwoScore = 0;
    private String playerOneName = "Player One";
    private String playerTwoName = "Player Two";


    private void redraw(CircleModel model, RacketModel racketPlayerOne, RacketModel racketPlayerTwo){
        double scaleX = canvas.getWidth() / BASE_WIDTH;
        double scaleY = canvas.getHeight() / BASE_HEIGHT;

        double scaledX = model.getX() * scaleX;
        double scaledY = model.getY() * scaleY;

        double scaledRadius = (model.getDiameter() / 2)* scaleX;

        double playerOneScaleX = racketPlayerOne.getX() * scaleX;
        double playerOneScaleY = racketPlayerOne.getY() * scaleY;

        double playerTwoScaleX = racketPlayerTwo.getX() * scaleX;
        double playerTwoScaleY = racketPlayerTwo.getY() * scaleY;

        double scaledRacketWidth= canvas.getWidth() * 0.025;
        double scaledRacketHeight = canvas.getHeight() / 4;

        CircleModel scaledModel = new CircleModel(scaledX, scaledY,scaledRadius);
        RacketModel scaledPlayerOne = new RacketModel(playerOneScaleX, playerOneScaleY, scaledRacketHeight, scaledRacketWidth);
        RacketModel scaledPlayerTwo = new RacketModel(playerTwoScaleX, playerTwoScaleY, scaledRacketHeight, scaledRacketWidth);

        canvas.draw(scaledModel,scaledPlayerOne, scaledPlayerTwo);


    }

    @FXML
    public void initialize(){
        canvas.minHeight(100);
        canvas.minWidth(100);
        canvas.widthProperty().bind(canvasHolder.widthProperty());
        canvas.heightProperty().bind(canvasHolder.heightProperty());

        //ball
        double diameter = BASE_WIDTH / 15;
        CircleModel ball = new CircleModel(BASE_WIDTH / 2 - diameter  / 2, BASE_HEIGHT / 2 - diameter / 2, diameter);


        //Player One
        RacketModel racketPlayerOne = new RacketModel(BASE_WIDTH * 0.02, BASE_HEIGHT / 2 - BASE_HEIGHT / 8, BASE_HEIGHT / 4, BASE_WIDTH * 0.020);


        //Player Two
        RacketModel racketPlayerTwo = new RacketModel(BASE_HEIGHT * 0.96, BASE_HEIGHT / 2 - BASE_HEIGHT / 8, BASE_HEIGHT / 4, BASE_WIDTH * 0.20);

        canvasHolder.getChildren().add(canvas);

        canvas.widthProperty().addListener((obs, oldVal, newVal) -> redraw(ball, racketPlayerOne, racketPlayerTwo));
        canvas.heightProperty().addListener((obs, oldVal, newVal) -> redraw(ball, racketPlayerOne, racketPlayerTwo));

        canvas.draw(ball, racketPlayerOne, racketPlayerTwo);

    }
}
