package de.jemadem.observer.weather;

import de.jemadem.observer.Observer;
import de.jemadem.observer.Subject;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Concrete Subject: weather station manages observers and publishes readings.
 */
public final class WeatherStation implements Subject<WeatherReading>
{
  private final Set<Observer<WeatherReading>> observers = new LinkedHashSet<>();
  private WeatherReading lastReading;

  @Override
  public void subscribe(Observer<WeatherReading> observer)
  {
    Objects.requireNonNull(observer, "observer");
    observers.add(observer);
  }

  @Override
  public void unsubscribe(Observer<WeatherReading> observer)
  {
    observers.remove(observer);
  }

  @Override
  public void notifyObservers(WeatherReading event)
  {
    for (var obs : observers)
    {
      obs.update(event);
    }
  }

  public void publish(WeatherReading reading)
  {
    this.lastReading = Objects.requireNonNull(reading, "reading");
    notifyObservers(this.lastReading);
  }

  public WeatherReading lastReading()
  {
    return lastReading;
  }
}
