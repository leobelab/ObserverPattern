public class TemperatureAlert implements Subscriber {
    public TemperatureAlert() {
    }

    public void update(double temperature, double humidity, double pressure) {
        if (temperature > (double)30.0F) {
            System.out.println("WARNING: High temperature: " + temperature + " °C");
        }

    }
}