package com.paul.study;

import lombok.Data;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Data
public class ParentClass {
  
  private final String privateFinalString;
  private String privateString;
  public String publicString;
  public final String publicFinalString;
  
}
