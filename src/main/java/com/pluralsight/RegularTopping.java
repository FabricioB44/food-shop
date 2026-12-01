package com.pluralsight;

import java.math.BigDecimal;

public class RegularTopping extends AddOn {
    private String sauceName;

    public RegularTopping(String sauceName)
    {
        this.sauceName = sauceName;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("0.00");
    }

    @Override
    public String toString() {
        ;
        return "Regular Topping: " + sauceName;
    }
}