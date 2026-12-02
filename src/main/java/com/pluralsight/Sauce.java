package com.pluralsight;

import java.math.BigDecimal;

public class Sauce extends AddOn {
    private String sauceName;

    public Sauce(String sauceName) {
        this.sauceName = sauceName;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("0.00");
    }

    @Override
    public String print() {;
        return "  • " + sauceName + " ($" + getPrice() + ")\n";
    }
}
