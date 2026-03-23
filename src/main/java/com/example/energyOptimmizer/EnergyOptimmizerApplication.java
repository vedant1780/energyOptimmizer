package com.example.energyOptimmizer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan("com.example.energyOptimmizer.model")
public class EnergyOptimmizerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EnergyOptimmizerApplication.class, args);
	}

}
