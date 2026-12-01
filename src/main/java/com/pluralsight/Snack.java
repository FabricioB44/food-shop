package com.pluralsight;

import java.math.BigDecimal;

public class Snack extends OrderItem {
    private String snackName;
    private int amount;

    public Snack(String snackName, int amount) {
        this.snackName = snackName;
        this.amount = amount;
    }

    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("1.50");
        price = price.multiply(BigDecimal.valueOf(amount));
        price = price.setScale(2, BigDecimal.ROUND_HALF_UP);
        return price;
    }

    @Override
    public void print() {
        System.out.println("Snack: " + snackName + " amount: " + amount + " price: " + getPrice());
    }
}
