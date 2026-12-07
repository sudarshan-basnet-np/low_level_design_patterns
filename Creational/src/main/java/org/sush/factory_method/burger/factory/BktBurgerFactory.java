package org.sush.factory_method.burger.factory;

import org.sush.factory_method.burger.BktChickenBurger;
import org.sush.factory_method.burger.BktVegBurger;
import org.sush.factory_method.burger.Burger;

public class BktBurgerFactory extends BurgerFactory{

    @Override
    public Burger createBurger(String type) {
       return switch (type) {
           case "BKT_VEG" -> new BktVegBurger();
           case "BKT_CHICKEN" -> new BktChickenBurger();
           default -> throw new RuntimeException("Invalid burger type : " + type);
       };
    }
}
