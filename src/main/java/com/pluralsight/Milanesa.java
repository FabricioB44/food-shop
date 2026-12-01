package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Milanesa extends OrderItem {
    private String milanesaType;
    private int size;
    private ArrayList<AddOn> addOns = new ArrayList<>();
    private boolean isSandwich;

    Milanesa(String milanesaType, int size, boolean isSandwich) {
        this.milanesaType = milanesaType;
        this.size = size;
        this.isSandwich = isSandwich;
    }

    public void newAddOn(AddOn addOn) {
        addOns.add(addOn);
    }

    public String getMilanesaType() {
        return milanesaType;
    }

    public int getSize() {
        return size;
    }

    public ArrayList<AddOn> getAddOns() {
        return addOns;
    }

    public boolean isSandwich() {
        return isSandwich;
    }

    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("0");
        price = switch (size) {
            case 1 -> new BigDecimal("3.50");
            case 2 -> new BigDecimal("7.50");
            case 3 -> new BigDecimal("9.50");
            default -> price;
        };
        for (AddOn addOn : addOns) {
            price = price.add(addOn.getPrice());
        }
        price = price.setScale(2, BigDecimal.ROUND_HALF_UP);
        return price;
    }

    public void print() {
        StringBuilder sb = new StringBuilder();
        sb.append("Milanesa Type: " + milanesaType + "\n");
        sb.append("Size: " + size + "\n");
        sb.append("Add Ons: " + addOns.toString() + "\n");
        sb.append("Sandwich: " + isSandwich + "\n");
        sb.append("Total Milanesa Price: " + getPrice() + "\n");
        System.out.println(sb);
    }
}
