package com.redrose.icecream;

public class StrawberryIceCream implements IceCream {

    @Override
    public String getDescription() {
        return "Strawberry ice cream";
    }

    @Override
    public double getPrice() {
        return 2.60;
    }
}
