package com.example.PingPongProject.Expiriment;

public class StackStressTest {

    static int count = 0;

    public static void recursiveCall() {
        count++;

        if (count % 100 == 0){
            System.out.println("Stack depth: " + count);
        }

        recursiveCall();
    }

    public static void main(String[] args){
        long start = System.nanoTime();

        try {
            recursiveCall();
        } catch (StackOverflowError e) {
            long end = System.nanoTime();

            System.out.println("STACK LIMIT REACHED");
            System.out.println("Max recursion depth: " + count);
            System.out.println("Time: " + (end - start) / 1_000_000 + " ms");
            System.out.println("Error: " + e);
        }
    }
}
