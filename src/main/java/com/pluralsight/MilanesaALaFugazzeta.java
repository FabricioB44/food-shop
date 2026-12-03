package com.pluralsight;

public class MilanesaALaFugazzeta extends Milanesa {
    public MilanesaALaFugazzeta(int size) {
        super("Beef", size, false);

        newAddOn(new PremiumA("Onions", false, size));
        newAddOn(new PremiumB("Provolone", false, size));
        newAddOn(new RegularTopping("Oregano"));
        newAddOn(new Sauce("Chimichurri"));
    }
}

