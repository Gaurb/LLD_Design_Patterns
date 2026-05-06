package BehavioralPattern.stateDesignPattern.TrafficLight.state;

import BehavioralPattern.stateDesignPattern.TrafficLight.TrafficLight;

public class YellowLight implements TrafficLightState{
    @Override
    public void action(TrafficLight signal) throws InterruptedException {
        System.out.println("Signal: Yellow");
        Thread.sleep(1000);
        signal.setCurrentState(new RedLight());
    }
}
