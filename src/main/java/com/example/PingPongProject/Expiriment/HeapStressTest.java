package com.example.PingPongProject.Expiriment;

import java.util.ArrayList;
import java.util.List;

public class HeapStressTest {

    static int count = 0;

    public static void main(String[] args){
        List<int[]> memory = new ArrayList<>();
        int count = 0;

        try {
            while (true) {
                int[] block = new int[10000];
                memory.add(block);
                count++;

                if(count % 100 == 0){
                    System.out.println("Created: " + count);
                }
            }
        }
        catch (OutOfMemoryError e) {
            System.out.println("Heap LIMIT REACHED");
            System.out.println("Total objects created: " + count);
            System.out.println("Error: " + e);
        }
    }
}
