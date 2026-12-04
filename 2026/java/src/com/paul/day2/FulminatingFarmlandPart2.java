package com.paul.day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FulminatingFarmlandPart2 {
  
  static void main() {
    
    String filePath = "input/2026/day2/FulminatingFarmlandTest.txt";
    // String filePath = "input/2026/day2/FulminatingFarmland.txt";
    long result = 0;
    
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
      result = solve(br.readLine());
    } catch (IOException e) {
      e.printStackTrace();
    }
    
    System.out.println("Result: " + result);
  }
  
  static long solve(String program) {
    if (program == null || program.isBlank()) {
      return 0;
    }
    
    Map<String, Long> remaining = Arrays.stream(program.trim().split(""))
      .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    
    int sequenceLength = FulminatingFarmland.REPEATED_SEQUENCE.length();
    Point currentPoint = new Point(FulminatingFarmland.REPEATED_SEQUENCE.substring(0, 1));
    long totalDistance = 0;
    
    while (!remaining.isEmpty()) {
      Point current = currentPoint;
      String bestColor = remaining.keySet().stream()
        .max(Comparator.comparingInt(current::getNext))
        .orElseThrow();
      
      long count = remaining.remove(bestColor);
      totalDistance += currentPoint.getNext(bestColor) + (count - 1) * sequenceLength;
      currentPoint = new Point(bestColor);
    }
    
    return totalDistance;
  }
  
}
