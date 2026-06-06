package com.wordsearch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.wordsearch"})
public class AlphabetSoupApplication {

	public static void main(String[] args) {
		SpringApplication.run(AlphabetSoupApplication.class, args);
	}

}
