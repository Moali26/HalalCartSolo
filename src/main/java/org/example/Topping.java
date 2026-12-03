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
                        price = 1.00;
                        if (extra) {
                            price += 0.50;
                        }
                        break;

                    case "medium":
                        price = 2.00;
                        if (extra) {
                            price += 1.00;
                        }
                        break;

                    case "large":
                        price = 3.00;
                        if (extra) {
                            price += 1.50;
                        }
                        break;
                }
                break;


            case "premium":
                switch (size.toLowerCase()) {
                    case "small":
                        price = 0.75;
                        if (extra) {
                            price += 0.30;

                        }
                        break;
                    case "medium":
                        price = 1.50;
                        if (extra) {
                            price += 0.60;
                        }
                        break;
                    case "large":
                        price = 2.25;
                        if (extra) {
                            price += 0.90;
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
