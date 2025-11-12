package com.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.demo.model.Persona;

@Configuration
public class AppConfig {
	
	@Bean("personaId")
	public Persona persona() {
		return new Persona();
	}

}
