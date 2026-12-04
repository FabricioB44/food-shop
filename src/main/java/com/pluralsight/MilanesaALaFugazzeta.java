package com.pluralsight;

public class MilanesaALaFugazzeta extends Milanesa {
    public MilanesaALaFugazzeta(int size) {
        super("Beef \uD83D\uDC04", size, false);

        newAddOn(new PremiumA("Onions \uD83E\uDDC5", false, size));
        newAddOn(new PremiumB("Provolone \uD83E\uDDC0", false, size));
        newAddOn(new RegularTopping("Oregano \uD83C\uDF43"));
        newAddOn(new Sauce("Chimichurri \uD83C\uDF36\uFE0F"));
    }
}

