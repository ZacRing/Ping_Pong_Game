package com.example.PingPongProject.Model;

import java.io.Serializable;

public class Game implements Resizable, Serializable {
    private final Player player1, player2;
    private final CircleModel ball;
    private double dimensionX;
    private double dimensionY;
    private int target = 10;

    public Game(double dimensionX, double dimensionY, CircleModel ball, Player playerOne, Player playerTwo) {
        this.dimensionX = dimensionX;
        this.dimensionY = dimensionY;
        this.ball = ball;
        this.player1 = playerOne;
        this.player2 = playerTwo;
    }

    @Override
    public void resizeX(double factor){
        dimensionX *= factor;
        if(ball!= null) ball.resizeX(factor);
        if(player1 != null) player1.resizeX(factor);
        if(player2 != null) player2.resizeX(factor);
    }

    @Override
    public void resizeY(double factor){
        dimensionY *= factor;
        if(ball!= null) ball.resizeY(factor);
        if(player1 != null) player1.resizeY(factor);
        if(player2 != null) player2.resizeY(factor);
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public CircleModel getBall() {
        return ball;
    }

    public double getDimensionX() {
        return dimensionX;
    }

    public double getDimensionY() {
        return dimensionY;
    }

    public int getTarget() {
        return target;
    }

    public void setTarget(int target) {
        this.target = target;
    }
}

