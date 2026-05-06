package StructuralPattern.decoratorDesignPattern.Pizza.pizza;

public class ChickenPizza implements Pizza{
    @Override
    public String getDescription() {
        return "Chicken Pizza";
    }

    @Override
    public double getCost() {
        return 150.00;
    }
}
