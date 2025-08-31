package de.jemadem.observer.weather;

import de.jemadem.observer.Observer;
import de.jemadem.util.Ansi;
import java.time.LocalDateTime;

/**
 * Concrete observer: simulates logging of readings.
 */
public final class LoggingObserver implements Observer<WeatherReading>
{
  @Override
  public void update(WeatherReading event)
  {
    var ts = LocalDateTime.now();
    String prefix = Ansi.color("[LOG] ", Ansi.DIM);
    String line = String.format("%s%s | temp=%.1fC humidity=%.0f%%", prefix, ts, event.temperatureC(),
        event.humidityPct());
    System.out.println(line);
  }
}
