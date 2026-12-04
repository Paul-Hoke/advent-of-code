package com.paul.day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PerilousPierPart2 {
  
  static void main() {
    String filePath = "input/2026/day4/PerilousPierTest.txt";
    // String filePath = "input/2026/day4/PerilousPier.txt";
    
    try {
      String barcode = Files.readString(Path.of(filePath)).replaceAll("\\s+", "");
      int result = PerilousPier.minInstructions(barcode);
      System.out.println("Result: " + result);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
  
}
