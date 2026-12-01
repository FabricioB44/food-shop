package com.pluralsight;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PremiumB extends PremiumTopping{
    private int size;

    public PremiumB(String name, boolean isThereExtra, int size) {
        super(name, isThereExtra);
        this.size = size;
    }

    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("0.00");
        price = switch (size) {
            case 1 -> new BigDecimal("0.75");
            case 2 -> new BigDecimal("1.50");
            case 3 -> new BigDecimal("2.25");
            default -> price;
        };

        if (getIsThereExtra()) {
            BigDecimal extra = price.multiply(new BigDecimal("0.40"));
            price = price.add(extra).setScale(2, RoundingMode.HALF_UP);
        }

        return price;
    }

    @Override
    public String toString() {;
        return "Premium B: " + getName() +
                ", Extra: " + getIsThereExtra() +
                ", Price: $" + getPrice();
    }
}
