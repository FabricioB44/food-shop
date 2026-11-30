package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Drink extends OrderItem {
    private String drinkName;
    private int size;
    private int amount;

    public Drink(String drinkName, int size, int amount) {
        this.drinkName = drinkName;
        this.size = size;
        this.amount = amount;
    }

    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("0.00");
        price = switch (size) {
            case 1 -> new BigDecimal("2.00");
            case 2 -> new BigDecimal("2.50");
            case 3 -> new BigDecimal("3.00");
            default -> price;
        };
        return price;
    }
}
