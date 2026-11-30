package com.pluralsight;

public class RegularTopping extends AddOn
{
    public RegularTopping(String name)
    {
        super(name);
    }

    @Override
    public String toString() {;
        return "Regular Topping: " + getName();
    }
}