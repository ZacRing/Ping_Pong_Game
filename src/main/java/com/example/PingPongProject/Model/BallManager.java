package com.example.PingPongProject.Model;

import com.example.PingPongProject.GameCanvas;
import javafx.application.Platform;

public class BallManager implements Runnable{

    private final GameCanvas canvas;
    private final RacketModel racketPlayerOne;
    private final RacketModel racketPlayerTwo;
    private final Game game;
    private final CircleModel ball;

    private double xSpeed = 5;
    private double ySpeed = 3;
    private boolean running = true;

    private boolean waitingToRespawn = false;
    private long respawnTime = 0;

    public BallManager(GameCanvas canvas, RacketModel racketPlayerOne, RacketModel racketPlayerTwo, Game game){
        this.canvas = canvas;
        this.racketPlayerOne = racketPlayerOne;
        this.racketPlayerTwo = racketPlayerTwo;
        this.game = game;
        this.ball = new CircleModel(400,300,15);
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

        ball.setX(-100);
        ball.setY(-100);

        xSpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(xSpeed);
        ySpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(ySpeed);
    }

    @Override
    public void run(){
        while(running){
            Platform.runLater(() -> {

                if(waitingToRespawn){
                    if(System.currentTimeMillis() >= respawnTime) {
                        ball.setX(canvas.getBaseWidth() / 2);
                        ball.setY(canvas.getBaseHeight() / 2);
                        xSpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(xSpeed);
                        ySpeed = (Math.random() < 0.5 ? -1 : 1) * Math.abs(ySpeed);
                        waitingToRespawn = false;
                    }
                    else {
                        return;
                    }
                }
                ball.move(xSpeed, ySpeed);

                if(CollisionManager.isLeftWallCollision(ball, canvas)){
                    game.increasePlayerTwoScore();
                    resetBall();
                }
                if(CollisionManager.isRightWallCollision(ball, canvas)){
                    game.increasePlayerOneScore();
                    resetBall();
                }
                if (CollisionManager.isTopCollision(ball, canvas)){
                    ball.setY(ball.getDiameter() / 2);
                    ySpeed = Math.abs(ySpeed);
                }

                if(CollisionManager.isBottomCollision(ball, canvas)){
                    ball.setY(canvas.getBaseHeight()-ball.getDiameter() / 2);
                    ySpeed = -Math.abs(ySpeed);
                }

                if(CollisionManager.isRacketCollision(ball, racketPlayerOne, canvas))
                {
                    xSpeed = Math.abs(xSpeed);
                }

                if(CollisionManager.isRacketCollision(ball, racketPlayerTwo, canvas)){
                    xSpeed = -Math.abs(xSpeed);
                }

                canvas.clear();
                canvas.drawRectangle(racketPlayerOne);
                canvas.drawRectangle(racketPlayerTwo);
                canvas.drawCircle(ball);
            });

            try { Thread.sleep(25); } catch (InterruptedException ignored) {}
        }
    }
}
