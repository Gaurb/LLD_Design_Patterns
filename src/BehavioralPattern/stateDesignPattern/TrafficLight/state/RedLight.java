package BehavioralPattern.stateDesignPattern.TrafficLight.state;

import BehavioralPattern.stateDesignPattern.TrafficLight.TrafficLight;

public class RedLight implements TrafficLightState{
    @Override
    public void action(TrafficLight signal) throws InterruptedException {
        System.out.println("Signal: Red");
        Thread.sleep(2000);
        signal.setCurrentState(new GreenLight());
    }
}
