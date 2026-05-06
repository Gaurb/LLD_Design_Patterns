package BehavioralPattern.observerDesignPattern.Weather.observable;

import BehavioralPattern.observerDesignPattern.Weather.model.WeatherData;
import BehavioralPattern.observerDesignPattern.Weather.observer.WeatherObserver;

public interface WeatherStationObservable {
    void addObserver(WeatherObserver observer);
    void removeObserver(WeatherObserver observer);
    void notifyObservers();
    void setWeatherData(WeatherData data);
    WeatherData getWeatherData();
}
