package com.example.PingPongProject.Model;

import com.example.PingPongProject.GameCanvas;

public class RacketModel {
    private double height = 150;
    private double width = 15;
    private double x;
    private GameCanvas canvas;
    private double y;


    public RacketModel(){

    }

    public RacketModel(GameCanvas canvas, double x) {
        this.canvas = canvas;
        this.x = x;
        this.y = canvas.getBaseHeight() / 2 - height / 2;
    }

    public void move(double delta){
        double newY = y + delta;
        if(newY >=0 && newY <= canvas.getBaseHeight() - height){
            y = newY;
        }

    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
