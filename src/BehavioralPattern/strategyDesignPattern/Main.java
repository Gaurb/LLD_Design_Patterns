package BehavioralPattern.strategyDesignPattern;

import BehavioralPattern.strategyDesignPattern.fly.NoFly;
import BehavioralPattern.strategyDesignPattern.fly.NormalFly;
import BehavioralPattern.strategyDesignPattern.robot.CompanionRobot;
import BehavioralPattern.strategyDesignPattern.robot.FlyingRobot;
import BehavioralPattern.strategyDesignPattern.robot.Robot;
import BehavioralPattern.strategyDesignPattern.talk.NormalTalk;
import BehavioralPattern.strategyDesignPattern.walk.FastWalk;
import BehavioralPattern.strategyDesignPattern.walk.NormalWalk;

public class Main {
    public static void main(String[] args) {
        Robot robot1 = new CompanionRobot(new FastWalk(),new NoFly(),new NormalTalk());
        robot1.display();
        robot1.performWalk();
        robot1.performFly();
        robot1.performTalk();

        Robot robot2 = new FlyingRobot(new NormalFly(),new NormalWalk(),new NormalTalk());
        robot2.display();
        robot2.performWalk();
        robot2.performFly();
        robot2.performTalk();
    }
}
