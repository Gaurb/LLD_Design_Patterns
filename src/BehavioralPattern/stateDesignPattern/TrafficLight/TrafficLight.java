package BehavioralPattern.stateDesignPattern.TrafficLight;

import BehavioralPattern.stateDesignPattern.TrafficLight.state.RedLight;
import BehavioralPattern.stateDesignPattern.TrafficLight.state.TrafficLightState;

public class TrafficLight {
    TrafficLightState state;

    public TrafficLight(){
        this.state = new RedLight();
    }

    public void setCurrentState(TrafficLightState state){
        this.state = state;
    }

    public void change() throws InterruptedException {
        state.action(this);
    }
}
