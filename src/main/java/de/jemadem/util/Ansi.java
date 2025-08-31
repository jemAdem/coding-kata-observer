package de.jemadem.util;

/**
 * Minimal ANSI color/style utility for colorful console output. Works in many
 * terminals; may be disabled on some Windows/CI environments.
 */
public final class Ansi
{
  private Ansi()
  {
  }

  public static final String RESET = "\u001B[0m";

  public static final String BOLD = "\u001B[1m";
  public static final String DIM = "\u001B[2m";

  public static final String BLACK = "\u001B[30m";
  public static final String RED = "\u001B[31m";
  public static final String GREEN = "\u001B[32m";
  public static final String YELLOW = "\u001B[33m";
  public static final String BLUE = "\u001B[34m";
  public static final String MAGENTA = "\u001B[35m";
  public static final String CYAN = "\u001B[36m";
  public static final String WHITE = "\u001B[37m";

  public static String color(String text, String color)
  {
    return color + text + RESET;
  }

  public static String bold(String text)
  {
    return BOLD + text + RESET;
  }

  public static String dim(String text)
  {
    return DIM + text + RESET;
  }
}
