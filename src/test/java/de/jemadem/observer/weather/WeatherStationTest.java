package de.jemadem.observer.weather;

import de.jemadem.observer.Observer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WeatherStationTest
{
  @Test
  void notifiesAllSubscribedObservers()
  {
    var station = new WeatherStation();
    List<WeatherReading> events = new ArrayList<>();

    // Two observers; both add to the same list
    station.subscribe(events::add);
    station.subscribe(events::add);

    var reading = new WeatherReading(20.0, 50);
    station.publish(reading);

    assertEquals(reading, station.lastReading(), "lastReading should match last published value");
    assertEquals(2, events.size(), "both observers should receive the event");
    assertEquals(reading, events.get(0));
    assertEquals(reading, events.get(1));
  }

  @Test
  void unsubscribeStopsFurtherNotifications()
  {
    var station = new WeatherStation();
    var a = new AtomicInteger();
    var b = new AtomicInteger();

    Observer<WeatherReading> obsA = r -> a.incrementAndGet();
    Observer<WeatherReading> obsB = r -> b.incrementAndGet();

    station.subscribe(obsA);
    station.subscribe(obsB);

    station.publish(new WeatherReading(21.5, 45));
    assertEquals(1, a.get());
    assertEquals(1, b.get());

    station.unsubscribe(obsB);
    station.publish(new WeatherReading(22.3, 42));

    assertEquals(2, a.get(), "A should still receive events");
    assertEquals(1, b.get(), "B should not receive events after unsubscribe");
  }
}
