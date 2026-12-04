package org.example;

import java.util.ArrayList;

public class HalalPlatter implements OrderItem {
    private String type;
    private String size;
    private boolean extraRice;
    private ArrayList<Topping> toppings;

    public HalalPlatter(String type, String size) {
        this.type = type;
        this.size = size;
        this.extraRice = false;
        this.toppings = new ArrayList<>();
    }

    public String getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    public void setExtraRice(boolean extraRice) {
        this.extraRice = extraRice;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(String name) {
        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                toppings.remove(topping);
                break;
            }
        }
    }

    public boolean hasTopping(String name) {
        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public double getPrice() {
        double price = 0;
        switch (size.toLowerCase()) {
            case "small":
                price = 3.50;
                break;
            case "medium":
                price = 7.50;
                break;
            case "large":
                price = 9.50;
                break;
        }
        for (Topping topping : toppings) {
            price += topping.getPrice(size);
        }
        return price;
    }

    @Override
    public String getDescription() {
        String description = size + " " + type + " platter";

        if (extraRice) {
            description += " with extra rice";
        }
        for (Topping topping : toppings) {
            description += "\n - " + topping.getName();
        }
        return description;
    }
}
