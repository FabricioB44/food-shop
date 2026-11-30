package com.pluralsight;

import java.math.BigDecimal;

public class PremiumA extends PremiumTopping{
    private boolean isThereExtra;
    private int size;

    public PremiumA(String name, boolean isThereExtra, int size) {
        super(name, isThereExtra);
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
