package com.example.PingPongProject.Model;

import com.example.PingPongProject.GameCanvas;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;

public class Game {
    private final GameCanvas canvas;
    private final BallManager ballManager;
    private final RacketModel playerOneRacket;
    private final RacketModel playerTwoRacket;
    private final Label playerOneScore;
    private final Label playerTwoScore;
    private int scoreP1 = 0;
    private int scoreP2 =0;

    public Game(Canvas fxCanvas, Label playerOneScore, Label playerTwoScore){
        this.canvas = new GameCanvas(fxCanvas);
        this.playerOneScore = playerOneScore;
        this.playerTwoScore = playerTwoScore;
        this.playerOneRacket = new RacketModel(canvas, 30);
        this.playerTwoRacket = new RacketModel(canvas, 760);
        this.ballManager = new BallManager(this.canvas, this.playerOneRacket, this.playerTwoRacket, this);
    }

    public void start() {ballManager.start(); }

    public void increasePlayerOneScore() {
        scoreP1++;
        playerOneScore.setText("Player 1: " + scoreP1);
    }

    public void increasePlayerTwoScore(){
        scoreP2++;
        playerTwoScore.setText("Player 2: " + scoreP2);
    }

    public void gameOver() {
        if(scoreP1 > scoreP2){
        playerOneScore.setText("Game Over Player One Wins!");
        playerTwoScore.setText("");
        } else if(scoreP2 > scoreP1){
            playerOneScore.setText("");
            playerTwoScore.setText("Game Over Player Two Wins!");
        }
        else{
            playerOneScore.setText("Its a Draw!");
            playerTwoScore.setText("Its a Draw!");
        }
        ballManager.stop();
    }

    public RacketModel getPlayerOneRacket() {return playerOneRacket; }
    public RacketModel getPlayerTwoRacket() {return playerTwoRacket; }
}
