package com.appthrust.template;

import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {
  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }

  @GetMapping({"/", "/healthz"})
  public Map<String, Object> root() {
    return Map.of(
      "service", "spring-boot",
      "databaseConfigured", System.getenv("DATABASE_URL") != null
    );
  }
}
