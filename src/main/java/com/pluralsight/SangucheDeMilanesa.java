package com.pluralsight;

public class SangucheDeMilanesa extends Milanesa {
    public SangucheDeMilanesa(int size) {
        super("Beef \uD83D\uDC04", size, true);

        newAddOn(new PremiumA("Tomatoes \uD83C\uDF45", false, size));
        newAddOn(new PremiumA("Onions \uD83E\uDDC5", false, size));
        newAddOn(new PremiumB("Parmesan \uD83E\uDDC0", false, size));
        newAddOn(new RegularTopping("Lettuce \uD83E\uDD6C"));
        newAddOn(new Sauce("Mayonnaise ⬜"));
    }
}
