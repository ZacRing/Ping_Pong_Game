package com.example.PingPongProject.Model;

import java.io.Serializable;

public class CircleModel extends PosAndSpeed implements Resizable, Serializable {
    private Game game;
    private double radius;

    public CircleModel(double posX, double posY, Game game, double radius, double speedX, double speedY){
        super(posX, posY, speedX, speedY);
        this.radius = radius;
        this.game = game;
    }


    public void move(double dx, double dy){
        posX += dx;
        posY += dy;
    }

    @Override
    public void resizeX(double factor){
        posX *= factor;
        radius *= factor;
        speedX *= factor;
    }

    @Override
    public void resizeY(double factor){
        posY *= factor;
        speedY *= factor;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}
