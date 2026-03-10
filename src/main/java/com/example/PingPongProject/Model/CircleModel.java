package com.example.PingPongProject.Model;

public class CircleModel {
    double x,y,diameter;

    public CircleModel(){

    }

    public CircleModel(double x, double y, double diameter) {
        this.y = y;
        this.diameter = diameter;
        this.x = x;

    }

    public void move(double dx, double dy){
        x += dx;
        y += dy;
    }
    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getDiameter() {
        return diameter;
    }

    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

}
