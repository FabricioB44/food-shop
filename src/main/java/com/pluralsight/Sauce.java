package com.pluralsight;

import java.math.BigDecimal;

public class Sauce extends AddOn {

    public Sauce(String sauceName) {
        super(sauceName);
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
