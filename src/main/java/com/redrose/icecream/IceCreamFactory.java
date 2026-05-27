package com.redrose.icecream;

public class IceCreamFactory {

    public IceCream createIceCream(String flavor) {
        return switch (flavor.toLowerCase()) {
            case "vanilla"    -> new VanillaIceCream();
            case "chocolate"  -> new ChocolateIceCream();
            case "strawberry" -> new StrawberryIceCream();
            default -> throw new IllegalArgumentException("Unknown flavor: " + flavor);
        };
    }
}
