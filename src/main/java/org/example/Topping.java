package org.example;

public class Topping {
    private String name;
    private String category;
    private boolean extra;

    public Topping(String name, String category, boolean extra) {
        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public double getPrice(String size) {
        double price = 0;

        switch (category.toLowerCase()) {

            case "meat":
                switch (size.toLowerCase()) {
                    case "small":
                        if (extra) {
                            price = 0.50;
                        } else {
                            price = 1.00;
                        }
                        break;

                    case "medium":
                        if (extra) {
                            price = 1.00;
                        } else {
                            price = 2.00;
                        }
                        break;

                    case "large":
                        if (extra) {
                            price = 1.50;
                        } else {
                            price = 3.00;
                        }
                        break;
                }
                break;


            case "premium":
                switch (size.toLowerCase()) {
                    case "small":
                        if (extra) {
                            price = 0.30;
                        } else {
                            price = 0.75;
                        }
                        break;

                    case "medium":
                        if (extra) {
                            price = 0.60;
                        } else {
                            price = 1.50;
                        }
                        break;

                    case "large":
                        if (extra) {
                            price = 0.90;
                        } else {
                            price = 2.25;
                        }
                        break;
                }
                break;


            default:
                price = 0;
                break;
        }
        return price;
    }
}
