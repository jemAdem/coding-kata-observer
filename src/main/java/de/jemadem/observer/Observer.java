package de.jemadem.observer;

/**
 * Observer interface – notified by a Subject when events occur.
 */
@FunctionalInterface
public interface Observer<T>
{
  void update(T event);
}
