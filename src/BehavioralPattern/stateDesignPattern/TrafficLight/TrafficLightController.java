package BehavioralPattern.stateDesignPattern.TrafficLight;

public class TrafficLightController {
    public static void main(String[] args) throws InterruptedException {
        TrafficLight light = new TrafficLight();
        light.change();
        light.change();
        light.change();
        light.change();
    }
}
