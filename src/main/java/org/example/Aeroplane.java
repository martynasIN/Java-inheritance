package org.example;

public class Aeroplane extends Vehicle{
    private boolean commercial;

    public Aeroplane(String fuelType, int capacity, int maxRange, boolean commercial) {
        super(fuelType, capacity, maxRange); //call constructor on parent
        this.commercial = commercial;
    }

    public boolean getCommercial(){
        return commercial;
    }

    @Override
    public String toString(){
        return super.toString() + " "  + commercial;
    }


}
