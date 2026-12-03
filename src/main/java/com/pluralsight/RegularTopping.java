package com.pluralsight;

import java.math.BigDecimal;

public class RegularTopping extends AddOn {
    public RegularTopping(String toppingName) {
        super(toppingName);
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("0.00");
    }

    @Override
    public String print() {
        return "  • " + getName() + " ($" + getPrice() + ")\n";
    }
}