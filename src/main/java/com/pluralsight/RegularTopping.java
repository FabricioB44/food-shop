package com.pluralsight;

import java.math.BigDecimal;

public class RegularTopping extends AddOn {
    private String toppingName;

    public RegularTopping(String toppingName)
    {
        this.toppingName = toppingName;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("0.00");
    }

    @Override
    public String print() {;
        return "  • " + toppingName + " ($" + getPrice() + ")\n";
    }
}