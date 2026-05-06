package BehavioralPattern.strategyDesignPattern.robot;

import BehavioralPattern.strategyDesignPattern.fly.Flyable;
import BehavioralPattern.strategyDesignPattern.talk.Talkable;
import BehavioralPattern.strategyDesignPattern.walk.Walkable;

public class FlyingRobot extends Robot {
    public FlyingRobot(Flyable fly, Walkable walk, Talkable talk) {
        this.flyable = fly;
        this.walkable = walk;
        this.talkable = talk;
    }

    @Override
    public void display() {
        System.out.println("I'm a flying robot.");
    }
}
