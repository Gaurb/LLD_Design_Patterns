package BehavioralPattern.stateDesignPattern.TrafficLight.state;

import BehavioralPattern.stateDesignPattern.TrafficLight.TrafficLight;

public class GreenLight implements TrafficLightState{
    @Override
    public void action(TrafficLight signal) throws InterruptedException {
        System.out.println("Signal: Green");
        Thread.sleep(3000);
        signal.setCurrentState(new YellowLight());
    }
}
