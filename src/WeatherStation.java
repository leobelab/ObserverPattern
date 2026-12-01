import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Publisher {
    private Double temp;
    private Double hum;
    private Double press;
    private List<Subscriber> subscribers = new ArrayList();

    public WeatherStation() {
    }

    public void setMeasurements(double temperature, double humidity, double pressure) {
        this.temp = temperature;
        this.hum = humidity;
        this.press = pressure;
        this.notifySubscribers(this.temp, this.hum, this.press);
    }

    public void subscribeSubscriber(Subscriber subscriber_) {
        this.subscribers.add(subscriber_);
    }

    public void unsubscribeSubscriber(Subscriber subscriber_) {
        this.subscribers.remove(subscriber_);
    }

    public void notifySubscribers(double temperature, double humidity, double pressure) {
        for(Subscriber subscriber : this.subscribers) {
            subscriber.update(temperature, humidity, pressure);
        }

    }
}