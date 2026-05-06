package StructuralPattern.decoratorDesignPattern.Pizza.toppings;

import StructuralPattern.decoratorDesignPattern.Pizza.pizza.Pizza;

public interface Toppings extends Pizza {
    String getDescription();
    double getCost();
}
