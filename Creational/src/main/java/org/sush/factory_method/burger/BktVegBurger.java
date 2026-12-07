package org.sush.factory_method.burger;

public class BktVegBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Bkt Veg Burger");
    }
}
