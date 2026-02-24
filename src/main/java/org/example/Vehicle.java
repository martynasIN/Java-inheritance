package org.example;

public class Vehicle {
    private String fuelType;
    private int capacity;
    private int maxRange;

    public Vehicle(){}
    public Vehicle(String fuelType, int capacity, int maxRange){
        this.fuelType = fuelType;
        this.capacity = capacity;
        this.maxRange = maxRange;
    }

    public String getFuel(){
        return fuelType;
    }

    //Method overloading
    public String getFuel(String text){
        return text + " " + fuelType;
    }



    public int getCapacity(){
        return capacity;
    }

    public int getRange(){
        return maxRange;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "fuelType='" + fuelType + '\'' +
                ", capacity=" + capacity +
                ", maxRange=" + maxRange +
                '}';
    }
}
