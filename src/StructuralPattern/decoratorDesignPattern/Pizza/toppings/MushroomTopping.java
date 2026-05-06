package StructuralPattern.decoratorDesignPattern.Pizza.toppings;

import StructuralPattern.decoratorDesignPattern.Pizza.pizza.Pizza;

public class MushroomTopping implements Toppings{
    Pizza pizza;

    public MushroomTopping(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Mushroom Toppings";
    }

    @Override
    public double getCost() {
        return pizza.getCost()+25.00;
    }
}
