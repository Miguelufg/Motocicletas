package com.proyecto.motoss;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication(scanBasePackages = {
	    "com.motos.controller",
	    "com.motos.service",
	    "com.motos.repository",
	    "com.motos.model"
	})
@EnableJpaRepositories(basePackages = "com.motos.repository")
@EntityScan(basePackages = "com.motos.model")
public class MotosApplication {
    public static void main(String[] args) {
        SpringApplication.run(MotosApplication.class, args);
    }
}