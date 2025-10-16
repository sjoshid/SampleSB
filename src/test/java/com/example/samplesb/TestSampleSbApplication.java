package com.example.samplesb;

import org.springframework.boot.SpringApplication;

public class TestSampleSbApplication {

  public static void main(String[] args) {
    SpringApplication.from(SampleSbApplication::main).with(TestcontainersConfiguration.class)
        .run(args);
  }

}
