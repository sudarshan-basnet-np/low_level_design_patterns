package org.sush.simple_factory;

public class ChickenBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Chicken Burger");
    }
}
