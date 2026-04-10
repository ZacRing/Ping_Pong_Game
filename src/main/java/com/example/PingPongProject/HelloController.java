package com.example.PingPongProject;

import com.example.PingPongProject.Model.*;
import javafx.application.Platform;
import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;

public class HelloController {

    private Label playerOneScore;
    private Label playerTwoScore;

    private Player playerOne;
    private Player playerTwo;

    @FXML
    private AnchorPane root;

    private Game game;
    private GameCanvas gameCanvas;
    private BallManager ballManager;

    @FXML
    public void initialize(){
        RacketModel racketPlayerOne = new RacketModel(30, 225, 15, 150,0,0);
        RacketModel racketPlayerTwo = new RacketModel(755, 225, 15, 150, 0, 0);
        playerOne = new Player(racketPlayerOne);
        playerTwo = new Player(racketPlayerTwo);
        CircleModel ball = new CircleModel(400,300,null, 10, 5, 3);

        playerOne.setName("Player1");
        playerTwo.setName("Player2");
        playerOneScore = new Label(playerOne.getName() + ": " + playerOne.getScore());
        playerTwoScore = new Label(playerTwo.getName() + ": " + playerTwo.getScore());

        playerOneScore.setFont(Font.font(20));
        playerOneScore.setStyle("-fx-text-fill: white;");
        playerTwoScore.setStyle("-fx-text-fill: white;");
        playerTwoScore.setFont(Font.font(20));

        AnchorPane.setTopAnchor(playerOneScore,50.0);
        AnchorPane.setLeftAnchor(playerOneScore,200.0);
        AnchorPane.setTopAnchor(playerTwoScore,50.0);
        AnchorPane.setRightAnchor(playerTwoScore,200.0);

        game = new Game(800,600, ball, playerOne, playerTwo);
        ball.setGame(game);

        gameCanvas = new GameCanvas(game, 800, 600);
        root.getChildren().add(gameCanvas);

        AnchorPane.setTopAnchor(gameCanvas, 25.0);
        AnchorPane.setBottomAnchor(gameCanvas,0.0);
        AnchorPane.setLeftAnchor(gameCanvas, 0.0);
        AnchorPane.setRightAnchor(gameCanvas, 0.0);

        root.getChildren().addAll(playerOneScore, playerTwoScore);

        ballManager = new BallManager(gameCanvas, game, playerOne, playerTwo, playerOneScore, playerTwoScore);
        ballManager.start();

        gameCanvas.setFocusTraversable(true);


        gameCanvas.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case W -> playerOne.getRacket().move(-20, game.getDimensionY());
                case S -> playerOne.getRacket().move(20, game.getDimensionY());
                case UP -> playerTwo.getRacket().move(-20, game.getDimensionY());
                case DOWN -> playerTwo.getRacket().move(20, game.getDimensionY());
                case ESCAPE -> ballManager.togglePause();
                case R -> ballManager.restart();
            }
        });
    }

    @FXML
    public void changePlayerName(){
        TextInputDialog dialog1 = new TextInputDialog(playerOne.getName());
        dialog1.setTitle("Player Names");
        dialog1.setHeaderText("Enter Player 1 name:");
        dialog1.showAndWait().ifPresent(name -> {
            playerOne.setName(name);
            playerOneScore.setText(playerOne.getName() + ": " + playerOne.getScore());
        });

        TextInputDialog dialogTwo = new TextInputDialog(playerTwo.getName());
        dialogTwo.setTitle("Player Names");
        dialogTwo.setHeaderText("Enter Player 2 name:");
        dialogTwo.showAndWait().ifPresent(name -> {
            playerTwo.setName(name);
            playerTwoScore.setText(playerTwo.getName() + ": " + playerTwo.getScore());
        });
    }

    @FXML
    public void changeRacketSize(){
        TextInputDialog dialogHeight = new TextInputDialog(String.valueOf(playerOne.getRacket().getHeight()));
        dialogHeight.setTitle("Racket Height");
        dialogHeight.setHeaderText("Enter Racket Height:");
        dialogHeight.showAndWait().ifPresent(value -> {
            double height = Double.parseDouble(value);
            playerOne.getRacket().setHeight(height);
            playerTwo.getRacket().setHeight(height);
        });

        TextInputDialog dialogWidth = new TextInputDialog(String.valueOf(playerOne.getRacket().getWidth()));
        dialogWidth.setTitle("Racket Width");
        dialogWidth.setHeaderText("Enter Racket Width:");
        dialogWidth.showAndWait().ifPresent(value -> {
            double width = Double.parseDouble(value);
            playerOne.getRacket().setWidth(width);
            playerTwo.getRacket().setWidth(width);
        });
    }

    @FXML
    public void changeBallSize(){
        TextInputDialog dialogRadius = new TextInputDialog(String.valueOf(game.getBall().getRadius()));
        dialogRadius.setTitle("Radius Length");
        dialogRadius.setHeaderText("Enter Radius Length");
        dialogRadius.showAndWait().ifPresent(value -> {
            double radius = Double.parseDouble(value);
            game.getBall().setRadius(radius);
        });
    }

    @FXML
    public void changeScoreLimit(){
        TextInputDialog dialogTarget = new TextInputDialog(String.valueOf(game.getTarget()));
        dialogTarget.setTitle("Score Limit");
        dialogTarget.setHeaderText("Enter Score Limit:");
        dialogTarget.showAndWait().ifPresent(value -> {
            int limit = Integer.parseInt(value);
            game.setTarget(limit);
        });
    }

    @FXML
    public void exitGame(){
        Platform.exit();
    }
}