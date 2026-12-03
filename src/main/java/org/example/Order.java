package org.example;

import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public double getTotal() {
        return items.stream()
                .mapToDouble(item -> item.getPrice())
                .sum();
    }

    public void displayOrder() {
        System.out.println("\n==== CURRENT ORDER ====");

        for (OrderItem item : items) {
            System.out.printf("%s - $%.2f%n",
                    item.getDescription(), item.getPrice());
        }
        System.out.printf("TOTAL: $%.2f%n", getTotal());
    }
}
