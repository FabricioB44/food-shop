package com.pluralsight;

import java.util.ArrayList;

public class Milanesa {
    private String milanesaType;
    private int size;
    private ArrayList<AddOn> AddOns = new ArrayList<AddOn>();
    private boolean isSandwich;

    Milanesa(String milanesaType, int size, boolean isSandwich, ArrayList<AddOn> AddOns) {
        this.milanesaType = milanesaType;
        this.size = size;
        this.AddOns = AddOns;
        this.isSandwich = isSandwich;
    }

    public String getMilanesaType() {
        return milanesaType;
    }

    public int getSize() {
        return size;
    }

    public ArrayList<AddOn> getAddOns() {
        return AddOns;
    }

    public boolean isSandwich() {
        return isSandwich;
    }
}
