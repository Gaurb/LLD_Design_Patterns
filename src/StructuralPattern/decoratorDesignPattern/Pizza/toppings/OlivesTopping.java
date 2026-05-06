package StructuralPattern.decoratorDesignPattern.Pizza.toppings;

import StructuralPattern.decoratorDesignPattern.Pizza.pizza.Pizza;

public class OlivesTopping implements Toppings {
    Pizza pizza;

    public OlivesTopping(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Olives Toppings";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 15.00;
    }
}
