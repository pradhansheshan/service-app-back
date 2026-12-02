package com.hs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServiceAppBackApplication {

	String name = "Rahul";

	public static void main(String[] args) {
		SpringApplication.run(ServiceAppBackApplication.class, args);
	}

}
