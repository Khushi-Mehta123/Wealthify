package com.example.wealthify;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class WealthifyApplication {

	public static void main(String[] args) {
		SpringApplication.run(WealthifyApplication.class, args);
	}

}
