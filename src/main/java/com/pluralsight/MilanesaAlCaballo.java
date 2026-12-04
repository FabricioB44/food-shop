package com.pluralsight;

public class MilanesaAlCaballo extends Milanesa {
    public MilanesaAlCaballo(int size) {
        super("Beef \uD83D\uDC04", size, false);

        newAddOn(new PremiumA("Fried Egg \uD83C\uDF73", true, size));
        newAddOn(new RegularTopping("Oregano \uD83C\uDF43"));
        newAddOn(new RegularTopping("Lemon Juice \uD83C\uDF4B"));
        newAddOn(new Sauce("Golf Sauce \uD83D\uDFE7"));
    }
}
