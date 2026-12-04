package com.paul.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FoggyForest {
  
  static void main() {
    String filePath = "input/2026/day3/FoggyForestTest.txt";
    
    try {
      List<String> lines = Files.readAllLines(Path.of(filePath)).stream()
        .map(String::trim)
        .filter(line -> !line.isEmpty())
        .toList();
      
      long result = countSquares(lines);
      System.out.println("Result: " + result);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
  
  static long countSquares(List<String> lines) {
    int rows = lines.size();
    char[][] grid = new char[rows][];
    for (int r = 0; r < rows; r++) {
      grid[r] = lines.get(r).toCharArray();
    }
    
    long count = 0;
    for (int r = 0; r < rows; r++) {
      char[] topRow = grid[r];
      for (int c1 = 0; c1 < topRow.length; c1++) {
        if (topRow[c1] != '#') {
          continue;
        }
        int maxC2 = Math.min(topRow.length - 1, c1 + (rows - 1 - r));
        for (int c2 = c1 + 1; c2 <= maxC2; c2++) {
          if (topRow[c2] != '#') {
            continue;
          }
          int side = c2 - c1;
          char[] bottomRow = grid[r + side];
          if (c2 < bottomRow.length && bottomRow[c1] == '#' && bottomRow[c2] == '#') {
            count++;
          }
        }
      }
    }
    
    return count;
  }
  
}
