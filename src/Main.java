public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        WeatherStation ws = new WeatherStation();
        Subscriber ccd = new CurrentConditionsDisplay();
        Subscriber ta = new TemperatureAlert();
        ws.subscribeSubscriber(ccd);
        ws.subscribeSubscriber(ta);
        System.out.println("--- First measurement ---");
        ws.setMeasurements((double)24.5F, (double)65.0F, 1013.2);
        System.out.println("--- Second measurement ---");
        ws.setMeasurements(32.4, (double)52.0F, 1008.7);
        ws.unsubscribeSubscriber(ccd);
        System.out.println("--- Third measurement ---");
        ws.setMeasurements(35.2, (double)48.0F, 1005.3);
    }
}