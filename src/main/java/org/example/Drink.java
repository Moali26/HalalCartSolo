package org.example;

public class Drink implements OrderItem {
    private String flavor;
    private String size;

    public Drink(String flavor, String size) {
        this.flavor = flavor;
        this.size = size;
    }

    @Override
    public double getPrice() {
        double price = 0;

        switch (size.toLowerCase()) {
            case "small":
                price = 2.00;
                break;
            case "medium":
                price = 2.50;
                break;
            case "large":
                price = 3.00;
                break;
        }
        return price;
    }

    @Override
    public String getDescription() {
        return size + " " + flavor + "drink";
    }
}
