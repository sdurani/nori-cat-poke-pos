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
    private static final DateTimeFormatter PRINTED_TIMESTAMP =
            DateTimeFormatter.ofPattern("MMM d, yyyy 'at' h:mm a");

    public String saveReceipt(Order order) throws IOException {
        File folder = new File("receipts");
        if (!folder.isDirectory() && !folder.mkdir()) {
            throw new IOException("Error: Could not create the receipts folder.");
        }

        LocalDateTime confirmedAt = LocalDateTime.now();
        String filename = confirmedAt.format(FILE_TIMESTAMP) + ".txt";
        File receipt = new File(folder, filename);

        try (FileWriter writer = new FileWriter(receipt)) {
            writer.write(formatReceipt(order, confirmedAt));
        }

        return receipt.getPath();
    }

    private String formatReceipt(Order order, LocalDateTime confirmedAt) {
        StringBuilder receipt = new StringBuilder();

        receipt.append("                     =^.^=\n");
        receipt.append("                 NORI CAT POKÉ\n");
        receipt.append("                  Order Receipt\n\n");
        receipt.append(confirmedAt.format(PRINTED_TIMESTAMP)).append("\n\n");
        receipt.append(OrderFormatter.format(order));
        receipt.append(ConsoleTheme.RULE).append('\n');
        receipt.append("          Thanks for stopping by!\n");

        // give the whole receipt a left margin
        return "\n" + receipt.toString().indent(4);
    }
}
