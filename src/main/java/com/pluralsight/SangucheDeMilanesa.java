package com.pluralsight;

public class SangucheDeMilanesa extends Milanesa {
    public SangucheDeMilanesa(int size) {
        super("Beef", size, true);

        newAddOn(new PremiumA("Tomatoes", false, size));
        newAddOn(new PremiumA("Onions", false, size));
        newAddOn(new PremiumB("Parmesan", false, size));
        newAddOn(new RegularTopping("Lettuce"));
        newAddOn(new Sauce("Mayonnaise"));
    }
}
