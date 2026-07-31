package com.tka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HospitalPatientApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalPatientApplication.class, args);
		System.err.println("Application Started......!");
	}

}
