package com.example.URL.ShortnerService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.security.SecureRandom;

@SpringBootApplication
public class Application {

	@Bean
	SecureRandom secureRandom() {
		return new SecureRandom();
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
