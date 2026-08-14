// filename: IssueServiceApplication.java
package com.its.issueservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main entry point for Issue Service.
 *
 * @SpringBootApplication = combines 3 annotations:
 *   @Configuration     — marks this as a config class
 *   @EnableAutoConfiguration — auto-configures Spring Boot
 *   @ComponentScan     — scans all classes in this package
 *
 * @EnableDiscoveryClient — registers this service with Eureka Server
 *   so other services (User, Project) can find it by name
 *
 * @EnableFeignClients — enables Feign interfaces for calling
 *   other microservices without writing HTTP code manually
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class IssueServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(IssueServiceApplication.class, args);
    }
}
