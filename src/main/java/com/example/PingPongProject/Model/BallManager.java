package com.example.PingPongProject.Model;

import com.example.PingPongProject.GameCanvas;
import javafx.application.Platform;
import javafx.scene.control.Label;

public class BallManager implements Runnable{

    private final GameCanvas canvas;
    private final Game game;
    private final CircleModel ball;
    private final Player playerOne;
    private final Player playerTwo;


    private double xSpeed = (Math.random() < 0.5 ? -1 : 1) * 5;
    private double ySpeed = (Math.random() < 0.5 ? -1 : 1) * 3;
    private boolean running = true;

    private boolean waitingToRespawn = false;
    private long respawnTime = 0;
    private long gameOverTime = 0;
    private final Label playerOneScore;
    private final Label playerTwoScore;

    public BallManager(GameCanvas canvas, Game game, Player playerOne, Player playerTwo, Label playerOneScore, Label playerTwoScore){
        this.canvas = canvas;
        this.game = game;
        this.ball = game.getBall();
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.playerOneScore = playerOneScore;
        this.playerTwoScore = playerTwoScore;
    }

    public void start() {
        Thread t = new Thread(this);
        t.setDaemon(true);
        t.start();
    }

    public void stop() {
        running = false;
    }

    private void resetBall(){
        waitingToRespawn = true;
        respawnTime = System.currentTimeMillis() + 2000;

        ball.setPosX(-100);
        ball.setPosY(-100);

        xSpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(xSpeed);
        ySpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(ySpeed);
    }

    @Override
    public void run(){
        while(running){
            Platform.runLater(() -> {

                if(waitingToRespawn){
                    if(System.currentTimeMillis() >= respawnTime) {
                        playerTwoScore.setText(playerTwo.getName() + ": " + playerTwo.getScore());
                        playerOneScore.setText(playerOne.getName() + ": " + playerOne.getScore());
                        ball.setPosX(canvas.getWidth() / 2);
                        ball.setPosY(canvas.getHeight() / 2);
                        xSpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(xSpeed);
                        ySpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(ySpeed);
                        waitingToRespawn = false;
                    }
                    else {
                        return;
                    }
                }

                if(playerOne.getScore() >= game.getTarget() && gameOverTime == 0){
                    playerOneScore.setText(playerOne.getName() + " Wins");
                    playerTwoScore.setText(playerTwo.getName() + " Looses");
                    gameOverTime = System.currentTimeMillis() + 3000;
                }

                if(playerTwo.getScore() >= game.getTarget() && gameOverTime == 0){
                    playerTwoScore.setText(playerTwo.getName() + " Wins");
                    playerOneScore.setText(playerOne.getName() + " Looses");
                    gameOverTime = System.currentTimeMillis() + 3000;
                }

                if(gameOverTime <= System.currentTimeMillis() && gameOverTime > 0){
                    stop();
                    return;
                }

                ball.move(xSpeed, ySpeed);

                if(CollisionManager.isLeftWallCollision(ball)){
                    playerTwo.setScore(playerTwo.getScore() + 1);
                    playerTwoScore.setText("GOAL!");
                    resetBall();
                }

                if(CollisionManager.isRightWallCollision(ball, canvas)){
                    playerOne.setScore(playerOne.getScore() + 1);
                    playerOneScore.setText("GOAL!");
                    resetBall();
                }
                if (CollisionManager.isTopCollision(ball)){
                    ball.setPosY(ball.getRadius());
                    ySpeed = Math.abs(ySpeed);
                }

                if(CollisionManager.isBottomCollision(ball, canvas)){
                    ball.setPosY(canvas.getHeight() - ball.getRadius());
                    ySpeed = -Math.abs(ySpeed);
                }

                if(CollisionManager.isRacketCollision(ball, playerOne.getRacket()))
                {
                    xSpeed = Math.abs(xSpeed);
                    ySpeed +=(Math.random() * 2 - 1);
                }

                if(CollisionManager.isRacketCollision(ball, playerTwo.getRacket())){
                    xSpeed = -Math.abs(xSpeed);
                    ySpeed += (Math.random() * 2 - 1);
                }

                canvas.draw();
            });

            try { Thread.sleep(25); } catch (InterruptedException ignored) {}
        }
    }
}
