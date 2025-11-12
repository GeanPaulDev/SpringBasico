package com.demo.model;

import org.springframework.beans.factory.annotation.Value;

public class Persona {
	
	@Value("1")
	private int id;
	@Value("GeanPaul Anotaciones")
	private String nombres;
	@Value("Arambulo Aquijes Anotaciones")
	private String apellidos;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombres() {
		return nombres;
	}
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	

}
