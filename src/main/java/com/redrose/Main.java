package com.redrose;

import com.redrose.icecream.IceCream;
import com.redrose.shop.IceCreamShop;
import com.redrose.toppings.ChocolateGlazeDecorator;
import com.redrose.toppings.ChocolateSticksDecorator;

public class Main {
    public static void main(String[] args) {
        IceCreamShop shop  = IceCreamShop.getInstance();

        IceCream vanilla = shop.orderIceCream("vanilla");
        IceCream chocolate = shop.orderIceCream("chocolate");
        IceCream strawberry = shop.orderIceCream("strawberry");
        System.out.println();

        System.out.println(vanilla.getDescription() + " -> $" + vanilla.getPrice());
        System.out.println(chocolate.getDescription() + " -> $" + chocolate.getPrice());
        System.out.println(strawberry.getDescription() + " -> $" + strawberry.getPrice());
        System.out.println();

        IceCream vanillaWithGlaze = new ChocolateGlazeDecorator(vanilla);
        IceCream chocoWithSticks  = new ChocolateSticksDecorator(chocolate);

        IceCream fullTopping = new ChocolateSticksDecorator(new ChocolateGlazeDecorator(strawberry));

        System.out.println(vanillaWithGlaze.getDescription() + " -> $" + vanillaWithGlaze.getPrice());
        System.out.println(chocoWithSticks.getDescription() + " -> $" + chocoWithSticks.getPrice());
        System.out.println(fullTopping.getDescription() + " -> $" + fullTopping.getPrice());
    }
}
