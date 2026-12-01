package com.pluralsight;

public abstract class PremiumTopping extends AddOn {
    private String name;
    private boolean isThereExtra;

    PremiumTopping(String name, boolean isThereExtra) {
        this.name = name;
        this.isThereExtra = isThereExtra;
    }

    public String getName() {
        return name;
    }

    public boolean getIsThereExtra() {
        return isThereExtra;
    }
}
