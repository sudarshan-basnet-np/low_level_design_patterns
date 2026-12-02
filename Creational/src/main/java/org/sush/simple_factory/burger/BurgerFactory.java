package org.sush.simple_factory.burger;

public class BurgerFactory {

    public Burger getBurger(String type) {

        return switch (type) {
            case "Simple" -> new SimpleBurger();
            case "Cheese" -> new CheeseBurger();
            case "Chicken" -> new ChickenBurger();
            default -> throw new RuntimeException("Invalid burger type: " + type);
        };
    }
}
