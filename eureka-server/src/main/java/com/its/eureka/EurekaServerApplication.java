// filename: EurekaServerApplication.java
package com.its.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Entry point for the Eureka Service Discovery Server.
 * All microservices register here, enabling dynamic discovery.
 */
@SpringBootApplication
@EnableEurekaServer  // Activates the Eureka registry dashboard
public class EurekaServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
