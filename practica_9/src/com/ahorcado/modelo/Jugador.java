package com.ahorcado.modelo;

public class Jugador {
	
	private String nombre;
	private int victorias;	
	
	public Jugador(String nombre) {
		super();
		this.nombre = nombre;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public int getVictorias() {
		return victorias;
	}
	
	public void setVictorias(int victorias) {
		this.victorias = victorias;
	}
	
	public void ganarRonda() {
		this.victorias++;
	}
	
	

}
