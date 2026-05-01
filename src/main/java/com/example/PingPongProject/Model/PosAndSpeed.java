package com.example.PingPongProject.Model;

import java.io.Serializable;

public class PosAndSpeed implements Serializable {
    protected double posX, posY;
    protected double speedX, speedY;

    public PosAndSpeed(double posX, double posY, double speedX, double speedY){
        this.posX =posX;
        this.posY = posY;
        this.speedX = speedX;
        this.speedY = speedY;
    }

    public double getPosX() {
        return posX;
    }

    public void setPosX(double posX) {
        this.posX = posX;
    }

    public double getPosY() {
        return posY;
    }

    public void setPosY(double posY) {
        this.posY = posY;
    }

    public double getSpeedX() {
        return speedX;
    }

    public void setSpeedX(double speedX) {
        this.speedX = speedX;
    }

    public double getSpeedY() {
        return speedY;
    }

    public void setSpeedY(double speedY) {
        this.speedY = speedY;
    }
}
