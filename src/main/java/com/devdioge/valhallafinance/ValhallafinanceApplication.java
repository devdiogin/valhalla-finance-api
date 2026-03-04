package com.devdioge.valhallafinance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ValhallafinanceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ValhallafinanceApplication.class, args);
	}

}
