package com.pluralsight;

public class MilanesaNapolitana extends Milanesa {
    public MilanesaNapolitana(int size) {
        super("Beef \uD83D\uDC04", size, false);

        newAddOn(new PremiumA("Ham \uD83D\uDC16", false, size));
        newAddOn(new PremiumB("Mozzarella \uD83E\uDDC0", false, size));
        newAddOn(new RegularTopping("Oregano \uD83C\uDF43"));
        newAddOn(new Sauce("Tomato Sauce \uD83E\uDD6B"));
    }
}
