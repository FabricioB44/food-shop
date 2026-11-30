package com.pluralsight;

import java.util.ArrayList;

public class Milanesa {
    String milanesaType;
    int size;
    ArrayList<AddOn> AddOns = new ArrayList<AddOn>();
    boolean isSandwich;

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
