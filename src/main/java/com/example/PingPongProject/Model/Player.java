package com.example.PingPongProject.Model;

import java.io.Serializable;

public class Player implements Resizable, Serializable {
    private RacketModel racket;
    private String name;
    private int score = 0;


    public Player(RacketModel racket){
        this.racket = racket;
    }

    public RacketModel getRacket(){
        return racket;
    }

    @Override
    public void resizeX(double factor){
        if(racket != null) racket.resizeX(factor);
    }

    @Override
    public void resizeY(double factor){
        if(racket != null) racket.resizeY(factor);
    }

    public void setRacket(RacketModel racket) {
        this.racket = racket;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
