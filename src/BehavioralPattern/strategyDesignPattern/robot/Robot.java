package BehavioralPattern.strategyDesignPattern.robot;

import BehavioralPattern.strategyDesignPattern.fly.Flyable;
import BehavioralPattern.strategyDesignPattern.talk.Talkable;
import BehavioralPattern.strategyDesignPattern.walk.Walkable;

public abstract class Robot {
    protected Walkable walkable;
    protected Flyable flyable;
    protected Talkable talkable;

    public void performWalk() {
        walkable.walk();
    }

    public void performFly() {
        flyable.fly();
    }

    public void performTalk() {
        talkable.talk();
    }

    public abstract void display();
}
