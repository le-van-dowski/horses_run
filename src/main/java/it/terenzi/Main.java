package it.terenzi;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException{
        List<Horse> horses =new ArrayList<>();
        List<Horse> ranked =new ArrayList<>();
        System.out.println("horse race is about to start!!");

        //inizializzazione cavalli
        for(int i =0; i<10;i++){
            horses.add(new Horse(ranked));
        }
        //inizia la corsa
        for (Horse horse : horses) {
            horse.start();
        }
        System.out.println("horse race has started, horses are running, take a gamble");
        // fine corsa
        for (Horse horse : horses) {
            horse.join();
        }
         // Display the race results
         System.out.println("\nRace results:");
         for (Horse horse : ranked) {
            System.out.println(horse.getIdH() + " - Time: " + horse.getTime() + " ms");
         }
         
    }
}