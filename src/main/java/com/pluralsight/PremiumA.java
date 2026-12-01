package com.pluralsight;

import java.math.BigDecimal;

public class PremiumA extends PremiumTopping{
    private int size;

    public PremiumA(String name, boolean isThereExtra, int size) {
        super(name, isThereExtra);
        this.size = size;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("0.00");
        price = switch (size) {
            case 1 -> new BigDecimal("1.00");
            case 2 -> new BigDecimal("2.00");
            case 3 -> new BigDecimal("3.00");
            default -> price;
        };

        if (getIsThereExtra()) {
            BigDecimal extra = price.divide(new BigDecimal("2"));
            price = price.add(extra);
        }

        return price;
    }

    @Override
    public String toString() {;
        return "Premium A: " + getName() +
                ", Extra: " + getIsThereExtra() +
                ", Price: $" + getPrice();
    }
}
