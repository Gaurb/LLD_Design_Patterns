package BehavioralPattern.observerDesignPattern.Weather.observer;

import BehavioralPattern.observerDesignPattern.Weather.model.WeatherData;
import BehavioralPattern.observerDesignPattern.Weather.observable.WeatherStationObservable;

public class MobileDisplayObserver implements WeatherObserver{
    WeatherStationObservable observable;

    public MobileDisplayObserver(WeatherStationObservable observable){
        this.observable = observable;
    }

    @Override
    public void update() {
        WeatherData data = observable.getWeatherData();
        System.out.println("Updated: Mobile Display");
        System.out.println("Current Temperature: "+ data.getTemperature());
        System.out.println("Current Humidity: "+ data.getHumidity());
        System.out.println("Current Wind Speed: "+ data.getWindSpeed());
    }
}
