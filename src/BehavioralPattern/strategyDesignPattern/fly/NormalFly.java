package BehavioralPattern.strategyDesignPattern.fly;

public class NormalFly implements Flyable{
    @Override
    public void fly() {
        System.out.println("Normal Fly");
    }
}
