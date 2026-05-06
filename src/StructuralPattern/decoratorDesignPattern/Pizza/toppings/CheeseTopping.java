package StructuralPattern.decoratorDesignPattern.Pizza.toppings;

import StructuralPattern.decoratorDesignPattern.Pizza.pizza.Pizza;

public class CheeseTopping implements Toppings{
    Pizza pizza;

    public CheeseTopping(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " + Cheese Toppings";
    }

    @Override
    public double getCost() {
        return pizza.getCost()+20.00;
    }
}
