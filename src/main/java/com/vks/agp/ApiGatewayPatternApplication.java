package com.vks.agp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ApiGatewayPatternApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayPatternApplication.class, args);
	}

}
