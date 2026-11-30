package com.pluralsight;

import java.math.BigDecimal;

public class PremiumB {
    boolean isThereExtra;
    int size;

    public PremiumB(boolean isThereExtra, int size) {
        this.isThereExtra = isThereExtra;
        this.size = size;
    }

    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("0");
        if (isThereExtra) {
            price = price.multiply(new BigDecimal(size));
        }
        return price;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
