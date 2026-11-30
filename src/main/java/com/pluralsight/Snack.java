package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Snack extends OrderItem {
    private String snackName;
    private int amount;

    public Snack(String snackName, int size, int amount) {
        this.snackName = snackName;
        this.amount = amount;
    }

    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("1.50");
        return price;
    }
}
