package com.redrose.icecream;

public class VanillaIceCream implements IceCream {

    @Override
    public String getDescription() {
        return "Vanilla ice cream";
    }

    @Override
    public double getPrice() {
        return 2.50;
    }
}
