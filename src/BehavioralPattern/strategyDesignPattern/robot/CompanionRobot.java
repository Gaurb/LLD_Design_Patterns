package BehavioralPattern.strategyDesignPattern.robot;

import BehavioralPattern.strategyDesignPattern.fly.Flyable;
import BehavioralPattern.strategyDesignPattern.talk.Talkable;
import BehavioralPattern.strategyDesignPattern.walk.Walkable;

public class CompanionRobot extends Robot {
    public CompanionRobot(Walkable walkable, Flyable flyable, Talkable talkable) {
        this.walkable = walkable;
        this.flyable = flyable;
        this.talkable = talkable;
    }

    @Override
    public void display() {
        System.out.println("I am a Companion Robot.");
    }
}
