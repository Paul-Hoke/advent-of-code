package com.paul.study;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

public class StudyMain {
  
  public static void main(String[] args) throws InterruptedException {
    
    ChildClass childClass = ChildClass.builder()
      .privateString("Private String")
      .privateFinalString("Private Final")
      .build();
    
    childClass.publicString = "Public String";
    //childClass.publicFinalString = "asdfasdf";
    
    MyFunctionalInterface mfi1 = (int x, int y) -> x * y;
    
    printTheThing(mfi1);
    
    ExecutorService service = Executors.newFixedThreadPool(3);
    SynchronizedMethods summation = new SynchronizedMethods();
    summation.calculate();
    
    IntStream.range(0, 1000)
      .forEach(something -> service.submit(summation::calculate));
    service.awaitTermination(1000, TimeUnit.MILLISECONDS);
    
    System.out.println(summation.getSum());
    
    service.shutdown();
    
    System.out.println("done");
    
  }
  
  public static void printTheThing(MyFunctionalInterface mfi) {
    System.out.println("Applied Function result is" + mfi.applyFunction(5,5));
  }
  
}
