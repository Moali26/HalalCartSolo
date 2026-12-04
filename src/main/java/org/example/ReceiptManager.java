
package org.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {

    public static void saveReceipt(Order order) {
        try {
            File folder = new File("receipts");

            if (!folder.exists()) {
                folder.mkdir();
            }

            LocalDateTime now = LocalDateTime.now();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

            String fileName = "receipts/" +
                    now.format(formatter) + ".txt";

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter(fileName));

            writer.write("===== HALAL CART RECEIPT =====");
            writer.newLine();

            for (OrderItem item : order.getItems()) {
                writer.write(item.getDescription());
                writer.newLine();

                writer.write(String.format("Price: $%.2f",
                        item.getPrice()));
                writer.newLine();
                writer.newLine();
            }

            writer.write(String.format("TOTAL: $%.2f",
                    order.getTotal()));

            writer.close();

            System.out.println("Receipt saved: " + fileName);

        } catch (IOException e) {
            System.out.println("Error saving receipt.");
            e.printStackTrace();
        }
    }
}
