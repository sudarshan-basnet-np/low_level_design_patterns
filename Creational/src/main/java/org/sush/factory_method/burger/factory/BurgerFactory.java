package org.sush.factory_method.burger.factory;

import org.sush.factory_method.burger.Burger;

public abstract class BurgerFactory  {

    public abstract Burger createBurger(String type);
}
