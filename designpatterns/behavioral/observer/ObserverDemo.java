package designpatterns.behavioral.observer;

/*
 * Observer Design Pattern — one-to-many dependency. When the Subject's
 * state changes, every registered Observer is notified automatically.
 *
 * Classic example: a Weather Station (Subject) with multiple Displays
 * (Observers) that update whenever new measurements arrive.
 *
 * This version uses the PULL model: notify() just says "something changed",
 * and each observer pulls exactly the fields it cares about from the subject.
 * (The PUSH model would pass all data as update() arguments — see README.)
 *
 * Run: java ObserverDemo.java
 */

import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(); // PULL model: no args; observer fetches what it needs.
}

interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

interface Display {
    void display();
}

// Concrete Subject — holds the state and the observer list.
class WeatherData implements Subject {
    private float temperature;
    private float humidity;
    private float pressure;
    private final List<Observer> observers = new ArrayList<>();

    public void registerObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o)   { observers.remove(o); }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }

    public float getTemperature() { return temperature; }
    public float getHumidity()    { return humidity; }
    public float getPressure()    { return pressure; }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyObservers(); // state changed -> tell everyone
    }
}

// Concrete Observer — pulls temperature + humidity.
class WeatherDataDisplay implements Display, Observer {
    private float temperature;
    private float humidity;
    private final WeatherData weatherData;

    public WeatherDataDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    public void update() {
        this.temperature = weatherData.getTemperature();
        this.humidity = weatherData.getHumidity();
        display();
    }

    public void display() {
        System.out.println("[Weather Display] Temp: " + temperature + " Humidity: " + humidity);
    }
}

// Another Observer — pulls only what it shows.
class DigitalDisplay implements Display, Observer {
    private float temperature;
    private float humidity;
    private final WeatherData weatherData;

    public DigitalDisplay(WeatherData weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    public void update() {
        this.temperature = weatherData.getTemperature();
        this.humidity = weatherData.getHumidity();
        display();
    }

    public void display() {
        System.out.println("[Digital Display] Temp: " + temperature + " Humidity: " + humidity);
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        // Both displays subscribe in their constructor.
        new WeatherDataDisplay(weatherData);
        new DigitalDisplay(weatherData);

        // One state change -> both displays update automatically.
        weatherData.setMeasurements(25.5f, 65f, 1013f);
    }
}
