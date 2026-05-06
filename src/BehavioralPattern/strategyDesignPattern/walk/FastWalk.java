package BehavioralPattern.strategyDesignPattern.walk;

public class FastWalk implements Walkable{
    @Override
    public void walk() {
        System.out.println("Walking fast.");
    }
}
