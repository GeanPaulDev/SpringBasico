package com.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

import com.demo.model.Persona;

public class App {

	public static void main(String[] args) {
		AbstractApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		Persona person =(Persona) context.getBean("personaId");
		System.out.print(person.getId()+" "+person.getNombres()+" "+person.getApellidos());
		context.close();

	}

}
