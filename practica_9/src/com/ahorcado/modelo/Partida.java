package com.ahorcado.modelo;

import java.util.ArrayList;
import java.util.List;

public class Partida {
	
	private String palabraSecreta;
	private List<Character> progreso;
	private int fallos;
	private final int MAX_FALLOS = 6;
	private List<Character> letrasUsadas;
	
	public Partida(String palabraSecreta) {
		this.palabraSecreta = palabraSecreta.toUpperCase();
		this.progreso = new ArrayList<>();
		this.letrasUsadas = new ArrayList<>();
		this.fallos = 0;
		
		for(int i=0; i < palabraSecreta.length(); i++) {
			progreso.add('_');
		}
	}
	
	public boolean adivinarLetra(Character letra) {
		
		letra = Character.toUpperCase(letra);
		
		if(letrasUsadas.contains(letra)) {
			return false; //ya se ha usado la letra
		}
		
		letrasUsadas.add(letra);
		
		boolean acierto = false;
		
		
		for(int i=0; i < palabraSecreta.length(); i++) {
			if(palabraSecreta.charAt(i) == letra) {
				progreso.set(i, letra);
				acierto = true;
			}
		}
		
		if(!acierto) {
			fallos++;
		}
		
		return acierto;
		
	}
	
	public boolean estaPerdida() {
		return fallos >= MAX_FALLOS;
	}
	
	public boolean estaGanada() {
		for(Character letra: progreso){
			if(letra == '_') 
				return false;
		}
		
		return true;
	}
	
	public String verProgeso() {
		StringBuilder builder = new StringBuilder();
		for(Character letra: progreso) {
			builder.append(letra).append(" ");
		}
		
		return builder.toString();
	}
	
	public int getFallos() {
		return fallos;
	}
	
	public String getPalabraSecreta() {
		return palabraSecreta;
	}
	

}
