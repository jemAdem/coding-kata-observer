package de.jemadem.app;

import de.jemadem.observer.weather.DisplayObserver;
import de.jemadem.observer.weather.LoggingObserver;
import de.jemadem.observer.weather.WeatherReading;
import de.jemadem.observer.weather.WeatherStation;
import de.jemadem.util.Ansi;

public final class Main
{
  private Main()
  {
  }

  public static void main(String[] args)
  {
    System.out.println(Ansi.bold(Ansi.color("Observer Pattern: Weather Station Demo", Ansi.GREEN)));

    var station = new WeatherStation();
    var displayA = new DisplayObserver("A");
    var displayB = new DisplayObserver("B");
    var logger = new LoggingObserver();

    station.subscribe(displayA);
    station.subscribe(displayB);
    station.subscribe(logger);

    station.publish(new WeatherReading(21.5, 45));
    station.publish(new WeatherReading(22.3, 42));

    System.out.println(Ansi.color("Unsubscribing display B...", Ansi.YELLOW));
    station.unsubscribe(displayB);

    station.publish(new WeatherReading(19, 60.5));
  }
}
