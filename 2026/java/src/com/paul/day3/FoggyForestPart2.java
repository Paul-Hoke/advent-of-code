package com.paul.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FoggyForestPart2 {
  
  private record Tree(int r, int c) {}
  
  static void main() {
    String filePath = "input/2026/day3/FoggyForestTest.txt";
    // String filePath = "input/2026/day3/FoggyForest.txt";
    
    try {
      List<String> lines = Files.readAllLines(Path.of(filePath)).stream()
        .map(String::trim)
        .filter(line -> !line.isEmpty())
        .toList();
      
      long result = countAllSquares(lines);
      System.out.println("Result: " + result);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
  
  static long countAllSquares(List<String> lines) {
    int rows = lines.size();
    int cols = lines.stream().mapToInt(String::length).max().orElse(0);
    boolean[][] hasTree = new boolean[rows][cols];
    List<Tree> trees = new ArrayList<>();
    
    for (int r = 0; r < rows; r++) {
      String line = lines.get(r);
      for (int c = 0; c < line.length(); c++) {
        if (line.charAt(c) == '#') {
          hasTree[r][c] = true;
          trees.add(new Tree(r, c));
        }
      }
    }
    
    // Every square has a unique top-most (then left-most) corner A = (r1, c1).
    // Its adjacent corner B = (r2, c2) in the half-open quadrant (dr >= 0, dc > 0)
    // uniquely determines the remaining two corners via a 90-degree clockwise turn:
    //   D = (r1 + dc, c1 - dr)
    //   C = (r2 + dc, c2 - dr)
    long count = 0;
    int n = trees.size();
    for (int i = 0; i < n; i++) {
      Tree a = trees.get(i);
      for (int j = i + 1; j < n; j++) {
        Tree b = trees.get(j);
        int dc = b.c() - a.c();
        if (dc <= 0) {
          continue;
        }
        int dr = b.r() - a.r();
        
        int rD = a.r() + dc;
        int cD = a.c() - dr;
        int rC = b.r() + dc;
        int cC = b.c() - dr;
        
        if (rC < rows && cD >= 0 && hasTree[rD][cD] && hasTree[rC][cC]) {
          count++;
        }
      }
    }
    
    return count;
  }
  
}
