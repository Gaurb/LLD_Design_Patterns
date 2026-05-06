package BehavioralPattern.observerDesignPattern.Weather.observable;

import BehavioralPattern.observerDesignPattern.Weather.model.WeatherData;
import BehavioralPattern.observerDesignPattern.Weather.observer.WeatherObserver;

import java.util.ArrayList;
import java.util.List;

public class WeatherStationObservableImpl implements WeatherStationObservable{
    List<WeatherObserver> observers;
    WeatherData currData;

    public WeatherStationObservableImpl(){
        this.observers = new ArrayList<>();
        this.currData = new WeatherData();
    }

    @Override
    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for(WeatherObserver observer : observers){
            observer.update();
        }
    }

    @Override
    public void setWeatherData(WeatherData data) {
        this.currData = data;
        notifyObservers();
    }

    @Override
    public WeatherData getWeatherData() {
        return this.currData;
    }
}
