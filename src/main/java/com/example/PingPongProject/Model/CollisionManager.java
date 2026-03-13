package com.example.PingPongProject.Model;
import com.example.PingPongProject.GameCanvas;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class CollisionManager {

    public static boolean isRacketCollision(CircleModel ball, RacketModel racket){
        return new Rectangle(racket.getPosX(), racket.getPosY(), racket.getWidth(), racket.getHeight()).intersects(new Circle(ball.getPosX(), ball.getPosY(), ball.getRadius()).getBoundsInParent());
    }


    public static boolean isLeftWallCollision(CircleModel ball){

        return ball.getPosX() <= ball.getRadius();
    }

    public static boolean isRightWallCollision(CircleModel ball, GameCanvas canvas){
        return ball.getPosX() + ball.getRadius() >= canvas.getWidth();
    }

    public static boolean isTopCollision(CircleModel ball){
        return ball.getPosY() <= ball.getRadius();
    }

    public static boolean isBottomCollision(CircleModel ball, GameCanvas canvas){

        return ball.getPosY() + ball.getRadius() >= canvas.getHeight();
    }
}
