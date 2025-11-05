package com.azienda.rest_01.bin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.azienda.rest_01.controller"})
public class Rest01Application {

	public static void main(String[] args) {
		SpringApplication.run(Rest01Application.class, args);
	}

}
