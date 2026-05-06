package BehavioralPattern.observerDesignPattern.Weather;

import BehavioralPattern.observerDesignPattern.Weather.model.WeatherData;
import BehavioralPattern.observerDesignPattern.Weather.observable.WeatherStationObservable;
import BehavioralPattern.observerDesignPattern.Weather.observable.WeatherStationObservableImpl;
import BehavioralPattern.observerDesignPattern.Weather.observer.MobileDisplayObserver;
import BehavioralPattern.observerDesignPattern.Weather.observer.TelevisionDisplayObserver;
import BehavioralPattern.observerDesignPattern.Weather.observer.WeatherObserver;

public class WeatherStation {
    public static void main(String[] args) {
        WeatherStationObservable stationObservable = new WeatherStationObservableImpl();

        WeatherObserver observer1 = new TelevisionDisplayObserver(stationObservable);
        WeatherObserver observer2 = new MobileDisplayObserver(stationObservable);
        WeatherObserver observer3 = new TelevisionDisplayObserver(stationObservable);
        WeatherObserver observer4 = new MobileDisplayObserver(stationObservable);
        WeatherObserver observer5 = new TelevisionDisplayObserver(stationObservable);
        WeatherObserver observer6 = new MobileDisplayObserver(stationObservable);

        stationObservable.addObserver(observer1);
        stationObservable.addObserver(observer2);
        stationObservable.addObserver(observer3);
        stationObservable.addObserver(observer4);
        stationObservable.addObserver(observer5);

        stationObservable.setWeatherData(new WeatherData("10.00 C", "20","10 Km/h"));

        stationObservable.addObserver(observer6);
        stationObservable.removeObserver(observer1);
        stationObservable.setWeatherData(new WeatherData("27.00 C", "10","20 Km/h"));

    }
}
