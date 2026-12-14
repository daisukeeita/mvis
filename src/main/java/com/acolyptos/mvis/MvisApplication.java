package com.acolyptos.mvis;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MvisApplication {

  private final static Logger LOGGER = LoggerFactory.getLogger(MvisApplication.class);

  public static void main(String[] args) {
    LOGGER.info("Starting the application.");

    SpringApplication.run(MvisApplication.class, args);

    System.out.println("--------------------------");
    System.out.println("--------------------------");

    System.out.println("Checking the timezone application.");

    System.out.println("Current ZoneId: " + java.time.ZoneId.systemDefault());

    System.out.println(Instant.now());

    System.out.println("--------------------------");
    System.out.println("--------------------------");
  }

}
