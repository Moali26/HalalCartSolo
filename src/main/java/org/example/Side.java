package org.example;

public class Side implements  OrderItem {

    private String name;

    public Side(String name) {
        this.name = name;
    }

    @Override
    public double getPrice(){
        return 1.50;
    }
    @Override
    public String getDescription(){
        return name + " side";
    }
}
