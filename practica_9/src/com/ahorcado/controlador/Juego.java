package com.ahorcado.controlador;

import com.ahorcado.modelo.Jugador;
import com.ahorcado.modelo.Partida;
import com.ahorcado.vista.Pantalla;

public class Juego {
	
	private Jugador j1;
	private Jugador j2;
	private Pantalla pantalla;
	
	public Juego() {
		this.pantalla = new Pantalla();
	}
	
	public void empezarJuego() {
		pantalla.mostrarMensaje("--- JUEGO DEL AHORCADO (MEJOR DE 5) ---");
		
		j1 = new Jugador(pantalla.pedirNombre(1));
		j2 = new Jugador(pantalla.pedirNombre(2));
		
		int partidasJugadas = 0;
		final int GANAR = 5;
		
		//Rondas
		while(j1.getVictorias() < GANAR && j1.getVictorias() < GANAR) {
			
			partidasJugadas++;
			
			//definir cuando es adivinador o retador
			//rondas pares adivina jugador 1 y reta jugador 2
			//rondas impares viceversa
			Jugador retador;
			Jugador adivinador;
			
			if(partidasJugadas % 2 == 0) {
				retador = j1;
				adivinador = j2;
			}else {
				retador = j2;
				adivinador = j1;
			}
			
			jugarRonda(retador, adivinador);					
			
			pantalla.mostrarMarcador(j1.getNombre(), j1.getVictorias(), j2.getNombre(), j2.getVictorias());			
		}
		
		if(j1.getVictorias() == GANAR) {
			pantalla.mostrarMensaje( j1.getNombre() + " ha GANADO el juego!!!!");
		}else {
			pantalla.mostrarMensaje( j2.getNombre() + " ha GANADO el juego!!!!");
		}		
			
	}
	
	private void jugarRonda(Jugador retador, Jugador adivinador) {
		
		String palabra = pantalla.pedirPalabraSecreta(retador.getNombre());
		pantalla.limpiarPantalla();
		
		Partida partida = new Partida(palabra);
		
		while(!partida.estaGanada() && !partida.estaPerdida()) {
			
			pantalla.mostrarEstado(partida.getFallos(), partida.verProgeso());
			Character letra = pantalla.pedirLetra(adivinador.getNombre());
			
			boolean acierto = partida.adivinarLetra(letra);
			
			if(acierto) {
				pantalla.mostrarMensaje("CORRECTO :)");
			}else {
				pantalla.mostrarMensaje(" INCORRECTO :( Has perdido una vida");
			}
			
		}
		
		if(partida.estaGanada()) {
			pantalla.mostrarEstado(partida.getFallos(), partida.verProgeso());
			pantalla.mostrarMensaje( adivinador.getNombre() + " ha adivinado la palabra!!");
			adivinador.ganarRonda();				
		}else {
			pantalla.mostrarEstado(partida.getFallos(), partida.verProgeso());
			pantalla.mostrarMensaje( adivinador.getNombre() + " ha perdido todas las vidas!!");
			retador.ganarRonda();
		}
		
	}

}
