package com.example.Springdiscovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SpringdiscoveryApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringdiscoveryApplication.class, args);
	}

}
