package com.pluralsight;

public class MilanesaAlCaballo extends Milanesa {
    public MilanesaAlCaballo(int size) {
        super("Beef", size, false);

        newAddOn(new PremiumA("Fried Egg", true, size));
        newAddOn(new RegularTopping("Oregano"));
        newAddOn(new RegularTopping("Lemon Juice"));
        newAddOn(new Sauce("Tomato Sauce"));
    }
}
