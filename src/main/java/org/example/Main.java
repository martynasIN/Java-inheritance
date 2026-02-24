package org.example;


public class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("Water", 5, 2000);
        System.out.println(v1);
        System.out.println(v1.getFuel());
        System.out.println(v1.getFuel("Labai geras kuras"));

        Aeroplane a1 = new Aeroplane("Diesel", 10, 500, false);
        System.out.println(a1);
    }
}
