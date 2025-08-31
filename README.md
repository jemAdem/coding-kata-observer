# observer-j21

A small Java 21 project demonstrating the Observer design pattern using a weather-station example. Uses Gradle, Checkstyle, and Spotless (Eclipse JDT formatting).

## What Is the Observer Pattern?
- Observers subscribe to a Subject. When the Subject changes state, it notifies all subscribed observers.
- Decouples the sender (Subject) from receivers (Observers): the Subject only depends on the Observer interface, not concrete implementations.

### Participants
- Subject: manages subscriptions and triggers notifications
- Observer: handles notifications (events)
- ConcreteSubject/ConcreteObserver: concrete implementations

## Example in This Project
- `de.jemadem.observer.Subject<T>` / `Observer<T>`: generic interfaces
- `de.jemadem.observer.weather.WeatherStation`: concrete Subject
- `de.jemadem.observer.weather.DisplayObserver`, `LoggingObserver`: concrete Observers
- `de.jemadem.observer.weather.WeatherReading`: immutable measurement (Java record)
- `de.jemadem.util.Ansi`: small console color utility
- `de.jemadem.app.Main`: runs the demo

Sample output:

```
> ./gradlew run
Observer Pattern: Weather Station Demo
[Display A] Temp: 21.5 °C, Humidity: 45%
[Display B] Temp: 21.5 °C, Humidity: 45%
[LOG] 2025-08-31T16:21:00.000 | temp=21.5C humidity=45%
[Display A] Temp: 22.3 °C, Humidity: 42%
[Display B] Temp: 22.3 °C, Humidity: 42%
[LOG] 2025-08-31T16:21:02.000 | temp=22.3C humidity=42%
Unsubscribing display B...
[Display A] Temp: 19.8 °C, Humidity: 60%
[LOG] 2025-08-31T16:21:04.000 | temp=19.8C humidity=60%
```

## Real-World Examples
- GUI events: button click listeners get notified on clicks.
- File/system events: watch services notify listeners on filesystem changes.
- Publish/subscribe messaging: e.g., Kafka topics, event bus, webhooks.
- Reactive streams: Subscribers observe Publishers and receive items asynchronously.

## When to Use
- When multiple components should react to state changes without the Subject knowing them.
- When receivers should be added/removed dynamically at runtime.
- When event handling should be decoupled and extensible (open for new observers).

## Benefits and Trade-offs
- Benefits: decoupling, extensibility, good testability of observers.
- Trade-offs: notification order often unspecified, potential duplicate notifications, risk of memory leaks if unsubscribe is forgotten.

## Build & Run
- Prerequisite: JDK 21
- Build: `./gradlew build`
- Run demo: `./gradlew run`

## Code Overview
- `src/main/java/de/jemadem/observer/` – interfaces `Subject`, `Observer`
- `src/main/java/de/jemadem/observer/weather/` – example implementation (weather station + observers)
- `src/main/java/de/jemadem/util/Ansi.java` – ANSI color utility
- `src/main/java/de/jemadem/app/Main.java` – entry point

## Notes
- ANSI colors may be disabled in some terminals/CI environments. In that case, output will appear without colors.
