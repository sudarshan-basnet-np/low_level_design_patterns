package org.sush.factory_method.burger;

public class KtmVegBurger implements Burger{

    @Override
    public void prepare() {
        System.out.println("Ktm : Veg Burger");
    }
}
