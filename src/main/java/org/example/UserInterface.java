package org.example;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);

    public void display() {
        int choice = -1;

        while (choice != 0) {
            System.out.println();
            System.out.println("===== HALAL CART =====");
            System.out.println("1 - New Order");
            System.out.println("0 - Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    startOrder();
                    break;

                case 0:
                    System.out.println("Thank you for visiting Halal Cart!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again");
                    break;


            }
        }
    }

    private void startOrder() {
        Order order = new Order();
        int choice = -1;

        while (choice != 0) {
            System.out.println();
            System.out.println("===== NEW ORDER =====");
            System.out.println("1 - Add Platter");
            System.out.println("2 - Add Drink");
            System.out.println("3 - Add Side");
            System.out.println("4 - Checkout");
            System.out.println("0 - Cancel Order");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addPlatter(order);
                    break;
                case 2:
                    addDrink(order);
                    break;
                case 3:
                    addSide(order);
                    break;
                case 4:
                    order.displayOrder();
                    break;
                case 0:
                    System.out.println("Order cancelled.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }


    private void addPlatter(Order order) {
        System.out.println();
        System.out.println("===== CHOOSE YOUR PLATTER =====");
        System.out.println("1 - Chicken Over Rice");
        System.out.println("2 - Lamb Over Rice");
        System.out.println("3 - Combo Over Rice");
        System.out.println("4 - Falafel Over Rice");
        System.out.print("Choose your platter: ");

        int typeChoice = scanner.nextInt();
        String type = "";

        switch (typeChoice) {
            case 1:
                type = "Chicken";
                break;
            case 2:
                type = "Lamb";
                break;
            case 3:
                type = "Combo";
                break;
            case 4:
                type = "Falafel";
                break;
            default:
                System.out.println("Invalid platter choice.");
                return;
        }

        System.out.println();
        System.out.println("1 - Small");
        System.out.println("2 - Medium");
        System.out.println("3 - Large");
        System.out.print("Choose your size: ");

        int sizeChoice = scanner.nextInt();
        String size = "";

        switch (sizeChoice) {
            case 1:
                size = "small";
                break;
            case 2:
                size = "medium";
                break;
            case 3:
                size = "large";
                break;
            default:
                System.out.println("Invalid size.");
                return;
        }

        HalalPlatter platter = new HalalPlatter(type, size);
        order.addItem(platter);

        System.out.println(type + " over rice added to your order!");
    }

    private void addDrink(Order order) {
        System.out.println();
        System.out.println("===== CHOOSE YOUR DRINK =====");
        System.out.println("1 - Coke");
        System.out.println("2 - Sprite");
        System.out.println("3 - Water");
        System.out.print("Choose your drink: ");

        int drinkChoice = scanner.nextInt();
        String flavor = "";

        switch (drinkChoice) {
            case 1:
                flavor = "Coke";
                break;
            case 2:
                flavor = "Sprite";
                break;
            case 3:
                flavor = "Water";
                break;
            default:
                System.out.println("Invalid drink choice.");
                return;
        }

        System.out.println();
        System.out.println("===== CHOOSE DRINK SIZE =====");
        System.out.println("1 - Small");
        System.out.println("2 - Medium");
        System.out.println("3 - Large");
        System.out.print("Choose your size: ");

        int sizeChoice = scanner.nextInt();
        String size = "";

        switch (sizeChoice) {
            case 1:
                size = "small";
                break;
            case 2:
                size = "medium";
                break;
            case 3:
                size = "large";
                break;
            default:
                System.out.println("Invalid size.");
                return;
        }

        Drink drink = new Drink(flavor, size);
        order.addItem(drink);

        System.out.println(flavor + " added to your order!");
    }

    private void addSide(Order order) {
        System.out.println();
        System.out.println("===== CHOOSE YOUR SIDE =====");
        System.out.println("1 - Fries");
        System.out.println("2 - Pita Bread");
        System.out.println("3 - Hummus");
        System.out.print("Choose your side: ");

        int sideChoice = scanner.nextInt();
        String name = "";

        switch (sideChoice) {
            case 1:
                name = "Fries";
                break;
            case 2:
                name = "Pita Bread";
                break;
            case 3:
                name = "Hummus";
                break;
            default:
                System.out.println("Invalid side choice.");
                return;
        }

        Side side = new Side(name);
        order.addItem(side);

        System.out.println(name + " added to your order!");
    }


}
