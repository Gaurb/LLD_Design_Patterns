package BehavioralPattern.stateDesignPattern.TrafficLight.state;

import BehavioralPattern.stateDesignPattern.TrafficLight.TrafficLight;

public interface TrafficLightState {
    void action(TrafficLight signal) throws InterruptedException;
}
