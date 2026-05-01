package com.example.PingPongProject.Model;

import java.io.Serializable;

public class RacketModel extends PosAndSpeed implements  Resizable, Serializable {
    private double height;
    private double width;


    public RacketModel(double posX, double posY, double width, double height, double speedX, double speedY){
        super(posX, posY, speedX, speedY);
        this.width = width;
        this.height = height;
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

    public void move(double delta, double limit ){
        double newY = posY + delta;
        if(newY >=0 && newY <= limit - height){
            posY= newY;
        }
    }

    @Override
    public void resizeX(double factor){
        posX *= factor;
        width *= factor;
        speedX *= factor;
    }

    @Override
    public void resizeY(double factor){
        posY *= factor;
        height *= factor;
        speedY *= factor;
    }
}
