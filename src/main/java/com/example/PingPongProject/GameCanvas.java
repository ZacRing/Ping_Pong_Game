package com.example.PingPongProject;

import com.example.PingPongProject.Model.CircleModel;
import com.example.PingPongProject.Model.Game;
import com.example.PingPongProject.Model.RacketModel;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.example.PingPongProject.Model.Player;

public class GameCanvas extends Canvas{

    private double previousWidth;
    private double previousHeight;
    private final Game game;

    public GameCanvas(Game game, double width, double height) {
        super(width, height);
        this.game = game;
        this.previousWidth = width;
        this.previousHeight = height;
    }
    @Override
    public boolean isResizable(){
        return true;
    }

    @Override
    public void resize(double width, double height){
        double factorX = width / previousWidth;
        double factorY = height / previousHeight;

        game.resizeX(factorX);
        game.resizeY(factorY);

        previousWidth = width;
        previousHeight = height;
        super.setWidth(width);
        super.setHeight(height);
        draw();
    }

   public void draw(){
        GraphicsContext gc = getGraphicsContext2D();
        gc.setFill(Color.BLACK);
        gc.fillRect(0,0, getWidth(), getHeight());

        RacketModel racketOne = game.getPlayer1().getRacket();
        RacketModel racketTwo = game.getPlayer2().getRacket();
        CircleModel ball = game.getBall();

        gc.setFill(Color.WHITE);
        gc.fillRect(racketOne.getPosX(), racketOne.getPosY(), racketOne.getWidth(), racketOne.getHeight());
        gc.fillRect(racketTwo.getPosX(), racketTwo.getPosY(), racketTwo.getWidth(), racketTwo.getHeight());
        gc.fillOval(ball.getPosX() - ball.getRadius(), ball.getPosY() - ball.getRadius(), ball.getRadius() * 2, ball.getRadius() * 2);
    }
}

