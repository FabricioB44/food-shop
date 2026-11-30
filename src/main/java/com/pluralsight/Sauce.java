package com.pluralsight;

public class Sauce extends AddOn
{
    public Sauce(String name)
    {
        super(name);
    }

    @Override
    public String toString() {;
        return "Sauce: " + getName();
    }
}
