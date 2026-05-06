package BehavioralPattern.strategyDesignPattern.walk;

public class NormalWalk implements Walkable{
    @Override
    public void walk() {
        System.out.println("Walking normally.");
    }
}
