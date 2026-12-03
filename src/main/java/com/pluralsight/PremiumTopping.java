package com.pluralsight;

public abstract class PremiumTopping extends AddOn {
    private boolean isThereExtra;

    PremiumTopping(String name, boolean isThereExtra) {
        super(name);
        this.isThereExtra = isThereExtra;
    }

    public boolean getIsThereExtra() {
        return isThereExtra;
    }
}
