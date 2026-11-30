package com.pluralsight;

public class FoodShop {
    public static void main(String[] args) {
        Milanesa milanesa = new Milanesa("Beef", 2, true);
        milanesa.newAddOn(new PremiumA("eggs", true, 3));
        milanesa.newAddOn(new PremiumA("ham", true, 2));
        milanesa.newAddOn(new PremiumB("bacon", true, 2));
        milanesa.newAddOn(new Sauce("Golf"));
        milanesa.newAddOn(new RegularTopping("Oregano"));
        milanesa.print();
    }
}
