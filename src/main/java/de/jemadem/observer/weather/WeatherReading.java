package de.jemadem.observer.weather;

/**
 * Immutable measurement object for weather data.
 */
public record WeatherReading(double temperatureC, double humidityPct) {
}
