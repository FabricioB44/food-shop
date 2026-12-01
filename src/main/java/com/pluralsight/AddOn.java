package com.pluralsight;

import java.math.BigDecimal;

public abstract class AddOn {
    private String name;

    public String getName() {
        return name;
    }

    public abstract BigDecimal getPrice();

    public abstract String toString();
}
