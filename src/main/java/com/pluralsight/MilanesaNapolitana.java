package com.pluralsight;

public class MilanesaNapolitana extends Milanesa {
    public MilanesaNapolitana(int size) {
        super("Beef", size, false);

        newAddOn(new PremiumA("Ham", false, size));
        newAddOn(new PremiumB("Mozzarella", false, size));
        newAddOn(new RegularTopping("Oregano"));
        newAddOn(new Sauce("Tomato Sauce"));
    }
}
