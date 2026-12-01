import java.util.Locale;

public class TemperatureStatistics implements WeatherObserver {
    private double min;
    private double max;
    private double sum;
    private int count;

    @Override
    public void update(double temperature, double humidity, double pressure) {
        if (count == 0) {
            min = temperature;
            max = temperature;
        } else {
            min = Math.min(min, temperature);
            max = Math.max(max, temperature);
        }

        sum += temperature;
        count++;

        System.out.printf(Locale.ROOT,
                "Temperature statistics: min = %.2f °C, max = %.2f °C, "
                + "average = %.2f °C, count = %d%n",
                min, max, sum / count, count);
    }

}
