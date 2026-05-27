package com.redrose.icecream;

public class ChocolateIceCream implements IceCream {

    @Override
    public String getDescription() {
        return "Chocolate ice cream";
    }

    @Override
    public double getPrice() {
        return 2.80;
    }
}
