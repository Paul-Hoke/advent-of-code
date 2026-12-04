package com.paul.day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public class FulminatingFarmland {
  
  public static final String REPEATED_SEQUENCE = "roygbv";
  
  static void main() {
    
    String filePath = "input/2026/day2/FulminatingFarmlandTest.txt";
    int result = 0;
    
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
      
      String[] input = br.readLine().trim().split("");
      result = Stream.concat(
          Stream.of(REPEATED_SEQUENCE.substring(0, 1)),
          Arrays.stream(input)
        )
        .gather(Gatherers.windowSliding(2))
        .mapToInt(pair -> new Point(pair.getFirst()).getNext(pair.getLast()))
        .sum();
      
    } catch (IOException e) {
      e.printStackTrace();
    }
    
    System.out.println("Result: " + result);
  
  }
  
}
