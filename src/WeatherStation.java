import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private double temperature;
    private double humidity;
    private double pressure;
    private final List<WeatherObserver> observers = new ArrayList<>();

    public void subscribe(WeatherObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void setMeasurements(double temperature, double humidity,
                                double pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyObservers();
    }

    private void notifyObservers() {
        for (WeatherObserver observer : new ArrayList<>(observers)) {
            if (observers.contains(observer)) {
                observer.update(temperature, humidity, pressure);
            }
        }
    }
}
