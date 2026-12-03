package com.pluralsight;

public class MilanesaCheddarAndBacon extends Milanesa {
    public MilanesaCheddarAndBacon(int size) {
        super("Beef", size, false);

        newAddOn(new PremiumA("Bacon", true, size));
        newAddOn(new PremiumB("Cheddar", false, size));
        newAddOn(new Sauce("Ketchup"));
    }
}
