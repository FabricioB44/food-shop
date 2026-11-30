package com.pluralsight;

public class PremiumTopping {
    boolean isThereExtra;

    PremiumTopping(boolean isThereExtra) {
        this.isThereExtra = isThereExtra;
    }

    public boolean getIsThereExtra() {
        return isThereExtra;
    }

    public String toString() {
        return ("isThereExtra: " + isThereExtra);
    }
}
