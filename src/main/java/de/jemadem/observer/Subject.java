package de.jemadem.observer;

/**
 * Subject interface – manages subscriptions and notifies observers.
 */
public interface Subject<T>
{
  void subscribe(Observer<T> observer);

  void unsubscribe(Observer<T> observer);

  void notifyObservers(T event);
}
