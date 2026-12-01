public class CurrentConditionsDisplay implements Subscriber {
    public CurrentConditionsDisplay() {
    }

    public void update(double temperature, double humidity, double pressure) {
        System.out.println("Current conditions:");
        System.out.println("Temperature: " + temperature + " °C");
        System.out.println("Humidity: " + humidity + " %");
        System.out.println("Pressure: " + pressure + " hPa");
    }
}