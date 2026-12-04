package com.paul.day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PerilousPier {
  
  static void main() {
    String filePath = "input/2026/day4/PerilousPierTest.txt";
    
    try {
      long total = Files.readAllLines(Path.of(filePath)).stream()
        .map(String::trim)
        .filter(line -> !line.isEmpty())
        .mapToLong(PerilousPier::minInstructions)
        .sum();
      
      System.out.println("Result: " + total);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
  
  static int minInstructions(String barcode) {
    int n = barcode.length();
    if (n == 0) {
      return 0;
    }
    
    int[] knownIdx = new int[n];
    char[] knownChar = new char[n];
    int k = 0;
    for (int i = 0; i < n; i++) {
      char ch = barcode.charAt(i);
      if (ch != '?') {
        knownIdx[k] = i;
        knownChar[k] = ch;
        k++;
      }
    }
    
    if (k <= 1) {
      return 1;
    }
    
    char[] slotChar = new char[n];
    int[] slotPeriod = new int[n];
    
    for (int p = 1; p < n; p++) {
      boolean valid = true;
      for (int i = 0; i < k; i++) {
        int r = knownIdx[i] % p;
        char ch = knownChar[i];
        if (slotPeriod[r] != p) {
          slotPeriod[r] = p;
          slotChar[r] = ch;
        } else if (slotChar[r] != ch) {
          valid = false;
          break;
        }
      }
      if (valid) {
        return p;
      }
    }
    
    return n;
  }
  
}
