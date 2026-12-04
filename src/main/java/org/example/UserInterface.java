
package org.example;

import java.util.Scanner;

public class UserInterface {
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String RESET = "\u001B[0m";

    private Scanner scanner = new Scanner(System.in);

    public void display() {
        int choice = -1;

        while (choice != 0) {
            System.out.println(RED + "===== HALAL CART =====" + RESET);
            System.out.println(GREEN + "1 - New Order" + RESET);
            System.out.println(WHITE + "0 - Exit" + RESET);
            System.out.print(GREEN + "Enter your choice: " + RESET);

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    startOrder();
                    break;
                case 0:
                    System.out.println("Thank you for visiting Halal Cart!");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private void startOrder() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.println();
            System.out.println("===== NEW ORDER =====");
            System.out.println("1 - Add Platter");
            System.out.println("2 - Add Drink");
            System.out.println("3 - Add Side");
            System.out.println("4 - Checkout");
            System.out.println("5 - Mo Money's Famous Plate");
            System.out.println("0 - Cancel Order");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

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
                    checkout(order);
                    ordering = false;
                    break;
                case 5:
                    addFamousPlate(order);
                    break;
                case 0:
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private String chooseSize() {
        System.out.println("1 - Small");
        System.out.println("2 - Medium");
        System.out.println("3 - Large");
        System.out.print("Choose size: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                return "small";
            case 2:
                return "medium";
            case 3:
                return "large";
            default:
                System.out.println("Invalid size.");
                return "";
        }
    }

    private boolean askYesNo(String question) {
        System.out.print(question + " (1 - Yes, 0 - No): ");
        return scanner.nextInt() == 1;
    }

    private void addPlatter(Order order) {
        System.out.println();
        System.out.println("===== CHOOSE YOUR PLATTER =====");
        System.out.println("1 - Chicken Over Rice");
        System.out.println("2 - Lamb Over Rice");
        System.out.println("3 - Combo Over Rice");
        System.out.println("4 - Falafel Over Rice");
        System.out.print("Choose platter: ");

        int choice = scanner.nextInt();
        String type = "";

        switch (choice) {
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

        String size = chooseSize();

        if (size.equals("")) {
            return;
        }

        HalalPlatter platter = new HalalPlatter(type, size);

        if (type.equals("Chicken")) {
            platter.addTopping(new Topping("Chicken", "meat", false));
        } else if (type.equals("Lamb")) {
            platter.addTopping(new Topping("Lamb", "meat", false));
        } else if (type.equals("Combo")) {
            platter.addTopping(new Topping("Chicken", "meat", false));
            platter.addTopping(new Topping("Lamb", "meat", false));
        }

        if (askYesNo("Extra rice?")) {
            platter.setExtraRice(true);
        }

        if (askYesNo("Add extra chicken?")) {
            platter.addTopping(new Topping("Extra Chicken", "meat", true));
        }

        if (askYesNo("Add extra lamb?")) {
            platter.addTopping(new Topping("Extra Lamb", "meat", true));
        }

        if (askYesNo("Add feta cheese?")) {
            platter.addTopping(new Topping("Feta Cheese", "premium", false));

            if (askYesNo("Extra feta?")) {
                platter.addTopping(new Topping("Extra Feta", "premium", true));
            }
        }

        if (askYesNo("Add lettuce?")) {
            platter.addTopping(new Topping("Lettuce", "regular", false));
        }

        if (askYesNo("Add tomatoes?")) {
            platter.addTopping(new Topping("Tomatoes", "regular", false));
        }

        if (askYesNo("Add onions?")) {
            platter.addTopping(new Topping("Onions", "regular", false));
        }

        if (askYesNo("Add white sauce?")) {
            platter.addTopping(new Topping("White Sauce", "condiment", false));
        }

        if (askYesNo("Add hot sauce?")) {
            platter.addTopping(new Topping("Hot Sauce", "condiment", false));
        }

        order.addItem(platter);

        System.out.println(type + " platter added!");
        System.out.printf("Price: $%.2f%n", platter.getPrice());
    }

    private void addDrink(Order order) {
        System.out.println();
        System.out.println("===== CHOOSE YOUR DRINK =====");
        System.out.println("1 - Coke");
        System.out.println("2 - Sprite");
        System.out.println("3 - Water");
        System.out.print("Choose drink: ");

        int choice = scanner.nextInt();
        String flavor = "";

        switch (choice) {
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

        String size = chooseSize();

        if (size.equals("")) {
            return;
        }

        Drink drink = new Drink(flavor, size);
        order.addItem(drink);

        System.out.println(flavor + " added!");
    }

    private void addSide(Order order) {
        System.out.println();
        System.out.println("===== CHOOSE YOUR SIDE =====");
        System.out.println("1 - Fries");
        System.out.println("2 - Pita Bread");
        System.out.println("3 - Hummus");
        System.out.print("Choose side: ");

        int choice = scanner.nextInt();
        String name = "";

        switch (choice) {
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

        System.out.println(name + " added!");
    }

    private boolean checkout(Order order) {
        if (order.getItems().isEmpty()) {
            System.out.println("Your order is empty.");
            return false;
        }

        order.displayOrder();

        System.out.println();
        System.out.println("1 - Confirm Order");
        System.out.println("0 - Cancel Order");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            ReceiptManager.saveReceipt(order);
            System.out.println("Thank you for your order!");
            return true;
        }

        System.out.println("Order cancelled. Returning to home.");
        return false;
    }

    private void addFamousPlate(Order order) {
        System.out.println();
        System.out.println("===== MO MONEY'S FAMOUS PLATE =====");

        String size = chooseSize();

        if (size.equals("")) {
            return;
        }

        HalalPlatter platter = new HalalPlatter("Mo Money's Famous Plate", size);

        platter.addTopping(new Topping("Chicken", "meat", false));
        platter.addTopping(new Topping("Lamb", "meat", false));
        platter.addTopping(new Topping("Lettuce", "regular", false));
        platter.addTopping(new Topping("Tomatoes", "regular", false));
        platter.addTopping(new Topping("White Sauce", "condiment", false));
        platter.addTopping(new Topping("Hot Sauce", "condiment", false));

        System.out.println("Signature ingredients:");
        System.out.println(platter.getDescription());

        if (askYesNo("Keep chicken?") == false) {
            platter.removeTopping("Chicken");
        }

        if (askYesNo("Keep lamb?") == false) {
            platter.removeTopping("Lamb");
        }

        if (askYesNo("Keep lettuce?") == false) {
            platter.removeTopping("Lettuce");
        }

        if (askYesNo("Keep tomatoes?") == false) {
            platter.removeTopping("Tomatoes");
        }

        if (askYesNo("Keep white sauce?") == false) {
            platter.removeTopping("White Sauce");
        }

        if (askYesNo("Keep hot sauce?") == false) {
            platter.removeTopping("Hot Sauce");
        }

        System.out.println();
        System.out.println("===== ADD EXTRAS =====");

        if (askYesNo("Extra chicken?")) {
            platter.addTopping(new Topping("Extra Chicken", "meat", true));
        }

        if (askYesNo("Extra lamb?")) {
            platter.addTopping(new Topping("Extra Lamb", "meat", true));
        }

        if (askYesNo("Add feta cheese?")) {
            platter.addTopping(new Topping("Feta Cheese", "premium", false));
        }

        if (askYesNo("Add onions?")) {
            platter.addTopping(new Topping("Onions", "regular", false));
        }

        if (askYesNo("Extra rice?")) {
            platter.setExtraRice(true);
        }


        order.addItem(platter);

        System.out.println("Mo Money's Famous Plate added!");
    }

}
