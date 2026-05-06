package StructuralPattern.decoratorDesignPattern.Pizza;

import StructuralPattern.decoratorDesignPattern.Pizza.pizza.ChickenPizza;
import StructuralPattern.decoratorDesignPattern.Pizza.pizza.MargaritaPizza;
import StructuralPattern.decoratorDesignPattern.Pizza.pizza.Pizza;
import StructuralPattern.decoratorDesignPattern.Pizza.toppings.CheeseTopping;
import StructuralPattern.decoratorDesignPattern.Pizza.toppings.MushroomTopping;
import StructuralPattern.decoratorDesignPattern.Pizza.toppings.OlivesTopping;

public class Counter {
    public static void main(String[] args) {
        Pizza pizza1 = new MargaritaPizza();
        System.out.println(pizza1.getDescription() + " Cost: " + pizza1.getCost());

        Pizza pizza2 = new ChickenPizza();
        System.out.println(pizza2.getDescription() + " Cost: " + pizza2.getCost());

        Pizza pizza3 = new ChickenPizza();
        pizza3 = new MushroomTopping(new CheeseTopping(pizza3));
        pizza3 = new OlivesTopping(pizza3);
        System.out.println(pizza3.getDescription() + " Cost: " + pizza3.getCost());
    }
}
