package com.fdmgroup.CVGenerator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.fdmgroup.CVGenerator.security.JwtProperties;

@SpringBootApplication
public class CvGeneratorBackendNewApplication {

	public static void main(String[] args) {
		SpringApplication.run(CvGeneratorBackendNewApplication.class, args);
	}

}
