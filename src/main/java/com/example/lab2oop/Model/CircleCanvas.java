package com.example.lab2oop.Model;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class CircleCanvas extends Canvas {
    private double width;
    private double height;

    public CircleCanvas(double width, double height){
        super(width,height);
    }

    @Override
    public boolean isResizable() {
        return true;
    }

    @Override
    public double minWidth(double height) {
        return 1;
    }

    @Override
    public double minHeight(double width){
        return 1;
    }


    public void draw(CircleModel model, RacketModel racketPlayerOne, RacketModel racketPlayerTwo){
        GraphicsContext gc = getGraphicsContext2D();

        gc.setFill(Color.BLACK);
        gc.fillRect(0,0, getWidth(),getHeight());

        gc.setFill(Color.WHITE);
        gc.fillOval(model.getX(), model.getY(),model.getDiameter(),model.getDiameter());

        gc.setFill(Color.WHITE);
        gc.fillRect(racketPlayerOne.getX(), racketPlayerOne.getY(), racketPlayerOne.getWidth(), racketPlayerOne.getHeight());

        gc.setFill(Color.WHITE);
        gc.fillRect(racketPlayerTwo.getX(), racketPlayerTwo.getY(), racketPlayerTwo.getWidth(), racketPlayerTwo.getHeight());

    }

}
