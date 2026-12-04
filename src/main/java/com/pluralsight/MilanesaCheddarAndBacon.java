package com.pluralsight;

public class MilanesaCheddarAndBacon extends Milanesa {
    public MilanesaCheddarAndBacon(int size) {
        super("Beef \uD83D\uDC04", size, false);

        newAddOn(new PremiumA("Bacon \uD83E\uDD53", true, size));
        newAddOn(new PremiumB("Cheddar \uD83E\uDDC0", false, size));
        newAddOn(new Sauce("Ketchup \uD83D\uDFE5"));
    }
}
