package com.paul.day2;

public class Point {
  
  private final int currentIndex;
  
  public Point(String current) {
    this.currentIndex = getIndex(current);
  }
  
  public int getNext(String s) {
    int targetIndex = getIndex(s);
    int length = FulminatingFarmland.REPEATED_SEQUENCE.length();
    int distance = (targetIndex - currentIndex + length) % length;
    return distance == 0 ? length : distance;
  }
  
  private static int getIndex(String s) {
    if (s == null || s.length() != 1) {
      throw new IllegalArgumentException("Expected a single character from \"" + FulminatingFarmland.REPEATED_SEQUENCE + "\", got: " + s);
    }
    int index = FulminatingFarmland.REPEATED_SEQUENCE.indexOf(s);
    if (index == -1) {
      throw new IllegalArgumentException("Character '" + s + "' is not in \"" + FulminatingFarmland.REPEATED_SEQUENCE + "\"");
    }
    return index;
  }
}
