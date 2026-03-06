package com.example.lab2oop.Model;

public class RacketModel {
    private double height,width;
    private double x,y;
    private CircleCanvas canvas;

    public RacketModel(){

    }

    public RacketModel(double x, double y, double height, double width) {
        this.height = height;
        this.width = width;
        this.x = x;
        this.y = y;
    }

    public void move(double delta){
        double newX = x + delta;
        if(newX >=0 && newX <= canvas.getWidth() - width){
            x = newX;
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
