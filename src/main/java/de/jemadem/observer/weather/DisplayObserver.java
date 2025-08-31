package de.jemadem.observer.weather;

import de.jemadem.observer.Observer;
import de.jemadem.util.Ansi;

/**
 * Concrete observer: prints readings to the console with colors.
 */
public final class DisplayObserver implements Observer<WeatherReading>
{
  private final String name;

  public DisplayObserver(String name)
  {
    this.name = name;
  }

  @Override
  public void update(WeatherReading event)
  {
    String header = Ansi.bold(Ansi.color("[Display " + name + "] ", Ansi.CYAN));
    String body = String.format("Temp: %.1f °C, Humidity: %.0f%%", event.temperatureC(), event.humidityPct());
    System.out.println(header + body);
  }
}
