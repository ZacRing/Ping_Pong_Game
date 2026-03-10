package com.example.PingPongProject;

import com.example.PingPongProject.Model.CircleModel;
import com.example.PingPongProject.Model.RacketModel;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GameCanvas {

    private final Canvas canvas;
    private final GraphicsContext gc;

    private final double baseWidth = 800;
    private final double baseHeight = 600;

    public GameCanvas(Canvas canvas) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();
    }

    public void clear() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    public void drawRectangle(RacketModel racket) {
        double scaleX = canvas.getWidth() / baseWidth;
        double scaleY = canvas.getHeight() / baseHeight;

        gc.setFill(Color.WHITE);
        gc.fillRect(racket.getX() * scaleX, racket.getY() * scaleY, racket.getWidth() * scaleX, racket.getHeight() * scaleY);
    }

    public void drawCircle(CircleModel ball) {
        gc.setFill(Color.WHITE);
        double scaleX = canvas.getWidth() / baseWidth;
        double scaleY = canvas.getHeight() / baseHeight;
        gc.fillOval((ball.getX() * scaleX) - ((ball.getDiameter() * scaleX) / 2), (ball.getY() * scaleY) - ((ball.getDiameter() * scaleY) / 2), ball.getDiameter() * scaleX, ball.getDiameter() * scaleY);
    }
    public double getWidth() {return canvas.getWidth(); }
    public double getHeight() {return canvas.getHeight(); }
    public double getBaseWidth() {return baseWidth; }
    public double getBaseHeight() {return baseHeight; }
}

