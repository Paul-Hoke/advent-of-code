package com.paul.day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DustyShedPart2 {
  
  static void main() {
    
    String filePath = "input/2026/day1/DustyShedTest.txt";
    int result = 0;
    
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
      
      String line;
      Map<Integer, Integer> idMap = new HashMap<>();
      List<Integer> topIdsList = new ArrayList<>();
      
      while ((line = br.readLine()) != null) {
        
        int id = Integer.parseInt(line.trim());
        
        idMap.merge(id, 1, Integer::sum);
      }
      
      topIdsList = idMap.entrySet().stream()
        
        // The only change here is we want the LEAST common
        //.sorted(Map.Entry.comparingByValue(Comparator.naturalOrder()))
        .sorted(Map.Entry.comparingByValue())
        .limit(3)
        .map(Map.Entry::getKey)
        .collect(Collectors.toList());
      
      result = topIdsList.stream()
        .reduce(1, (a,b) -> a * b);
      
    } catch (IOException e) {
      e.printStackTrace();
    }
    
    System.out.println("Result: " + result);
    
  }
  
}
