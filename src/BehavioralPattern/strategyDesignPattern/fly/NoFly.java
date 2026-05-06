package BehavioralPattern.strategyDesignPattern.fly;

public class NoFly implements Flyable{
    @Override
    public void fly() {
        System.out.println("No Fly");
    }
}
