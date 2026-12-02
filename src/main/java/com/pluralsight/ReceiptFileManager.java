package com.pluralsight;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {
    public void saveReceipt(Order order) {

        try {

            Files.createDirectories(Path.of("receipts"));

            String fileName =
                    LocalDateTime.now()
                            .format(
                                    DateTimeFormatter.ofPattern(
                                            "yyyyMMdd-HHmmss"))
                            + ".txt";

            Path filePath =
                    Path.of("receipts", fileName);

            Files.writeString(
                    filePath,
                    order.getReceipt()
            );

            System.out.println(
                    "Receipt saved to: "
                            + filePath);

        }
        catch (IOException e) {

            System.out.println(
                    "Unable to save receipt.");

            e.printStackTrace();
        }
    }
}
