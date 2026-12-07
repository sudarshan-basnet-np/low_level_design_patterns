package org.sush.factory_method.burger.factory;


import org.sush.factory_method.burger.Burger;
import org.sush.factory_method.burger.KtmChickenBurger;
import org.sush.factory_method.burger.KtmVegBurger;

public class KathmanduBurgerFactory extends BurgerFactory {

    @Override
    public Burger createBurger(String type) {
        return switch (type) {
          case "KTM_VEG" -> new KtmVegBurger();
          case "KTM_CHICKEN" -> new KtmChickenBurger();
            default -> throw new RuntimeException("Invalid Burger type : "  + type);
        };
    }
}
