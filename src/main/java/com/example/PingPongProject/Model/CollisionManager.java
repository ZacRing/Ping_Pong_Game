package com.example.PingPongProject.Model;
import com.example.PingPongProject.GameCanvas;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class CollisionManager {

    public static boolean isRacketCollision(CircleModel ball, RacketModel racket, GameCanvas canvas){
        double scaleX = canvas.getWidth() / canvas.getBaseWidth();
        double scaleY = canvas.getHeight() / canvas.getBaseHeight();

        double ballX = ball.getX() * scaleX;
        double ballY = ball.getY() * scaleY;
        double radius = (ball.getDiameter() / 2) * ((scaleX + scaleY) / 2);

        double racketX = racket.getX() * scaleX;
        double racketY = racket.getY() * scaleY;
        double racketW = racket.getWidth() * scaleX;
        double racketH = racket.getHeight() * scaleY;

        return new Rectangle(racketX,racketY,racketW,racketH).intersects(new Circle(ballX, ballY, radius).getBoundsInParent());
    }


    public static boolean isLeftWallCollision(CircleModel ball, GameCanvas canvas){
        double scaleX = canvas.getWidth() / canvas.getBaseWidth();
        double ballX = ball.getX() * scaleX;
        double radius = (ball.getDiameter() / 2) * scaleX;
        return ballX <= radius;
    }

    public static boolean isRightWallCollision(CircleModel ball, GameCanvas canvas){
        double scaleX = canvas.getWidth() / canvas.getBaseWidth();
        double ballX = ball.getX() * scaleX;
        double radius = (ball.getDiameter() / 2) * scaleX;
        return ballX + radius >= canvas.getWidth();
    }

    public static boolean isTopCollision(CircleModel ball, GameCanvas canvas){
        double scaleY = canvas.getHeight() / canvas.getBaseHeight();
        double ballY = ball.getY() * scaleY;
        double radius = (ball.getDiameter() / 2) * scaleY;
        return ballY <= radius;
    }

    public static boolean isBottomCollision(CircleModel ball, GameCanvas canvas){
        double scaleY = canvas.getHeight() / canvas.getBaseHeight();
        double ballY = ball.getY() * scaleY;
        double radius = (ball.getDiameter() / 2) * scaleY;
        return ballY + radius >= canvas.getHeight();
    }
}
