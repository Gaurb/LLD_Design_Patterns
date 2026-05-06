package StructuralPattern.decoratorDesignPattern.Pizza.toppings;

import StructuralPattern.decoratorDesignPattern.Pizza.pizza.Pizza;

public class PepperoniTopping implements Toppings {
    Pizza pizza;

    public PepperoniTopping(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Pepperoni Toppings";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 30.00;
    }
}
