package com.pluralsight;
import com.pluralsight.order.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {

    public static void createReceipt(Order order){
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = "receipts/" + now.format(formatter) + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("================================\n");
            writer.write("        STACK'D SLIDERS\n");
            writer.write("================================\n");

            writer.write("Date: " + now.format(
                    DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")));

            writer.newLine();
            writer.newLine();

            writer.write(order.toString());

            writer.newLine();
            writer.write("================================\n");
            writer.write("Thank you for getting Stack'd!\n");
            writer.flush();

        } catch (IOException e) {
            System.out.println("Error creating receipt: " + e.getMessage());
        }
    }
}
