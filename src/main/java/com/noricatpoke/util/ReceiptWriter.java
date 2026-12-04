package com.noricatpoke.util;

import com.noricatpoke.models.MenuItem;
import com.noricatpoke.models.Order;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    private static final DateTimeFormatter FILE_TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public String saveReceipt(Order order) throws IOException {
        File folder = new File("receipts");

        // create the folder on the first checkout
        if (!folder.isDirectory() && !folder.mkdir()) {
            throw new IOException("Could not create the receipts folder.");
        }

        String filename = LocalDateTime.now().format(FILE_TIMESTAMP) + ".txt";
        File receipt = new File(folder, filename);

        // close the writer BEFORE reporting that the receipt was saved
        try (FileWriter writer = new FileWriter(receipt)) {
            writer.write(formatReceipt(order));
        }

        return receipt.getPath();
    }

    private String formatReceipt(Order order) {
        StringBuilder receipt = new StringBuilder("Nori Cat Poké\n");

        // show items in the same order the customer reviewed them
        for (MenuItem item : order.getItems()) {
            receipt.append(String.format("%s | $%.2f%n",
                    item.getDescription(),
                    item.getPrice()));
        }

        receipt.append(String.format("Total: $%.2f%n", order.getTotal()));
        return receipt.toString();
    }
}
