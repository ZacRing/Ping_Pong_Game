package com.example.PingPongProject.Model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UnitTest {

    @Test
    public void testLeftWallCollision(){
        CircleModel ball = new CircleModel(5, 300, null, 10, 5, 3);
        assertTrue(CollisionManager.isLeftWallCollision(ball));
    }

    @Test
    public void testNoLeftWallCollision(){
        CircleModel ball = new CircleModel(200, 300, null, 10, 5, 3);
        assertFalse(CollisionManager.isLeftWallCollision(ball));
    }

    @Test
    public void testTopCollision(){
        CircleModel ball = new CircleModel(400, 5, null, 10, 5, 3);
        assertTrue(CollisionManager.isTopCollision(ball));
    }

    @Test
    public void testNoTopCollision(){
        CircleModel ball = new CircleModel(400, 300, null, 10, 5, 3);
        assertFalse(CollisionManager.isTopCollision(ball));
    }

    @Test
    public void testRacketCollision(){
        CircleModel ball = new CircleModel(45, 300, null, 10, 5, 3);
        RacketModel racket = new RacketModel(30, 225, 15, 150, 0, 0);
        assertTrue(CollisionManager.isRacketCollision(ball, racket));
    }

    @Test
    public void testNoRacketCollision(){
        CircleModel ball = new CircleModel(400, 300, null, 10, 5, 3);
        RacketModel racket = new RacketModel(30, 225, 15, 150, 0,0);
        assertFalse(CollisionManager.isRacketCollision(ball, racket));
    }
}
