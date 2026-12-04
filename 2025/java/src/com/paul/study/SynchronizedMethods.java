package com.paul.study;

import lombok.Data;

@Data
public class SynchronizedMethods {
  
  private int sum = 0;
  
  public void calculate() {
    setSum(getSum() + 1);
  }
  
  // standard setters and getters
}
