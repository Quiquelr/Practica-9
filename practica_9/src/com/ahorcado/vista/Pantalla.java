package com.ahorcado.vista;

import java.util.Scanner;

public class Pantalla {
	
	private Scanner scanner;
	
	public Pantalla() {
		this.scanner = new Scanner(System.in);
	}
	
	public String pedirNombre(int numJugador) {
		System.out.print("Introduce el nombre del Jugador " + numJugador + ": ");
		return scanner.nextLine();
	}
	
	public String pedirPalabraSecreta(String nombre) {
		System.out.println("\nTURNO DE " + nombre.toUpperCase());
		System.out.print("Introduce la palabra secreta para adivinar: ");
		String palabra = scanner.nextLine();
		
		while(palabra.trim().isEmpty() || !palabra.matches("[a-zA-Z]+")) {
			System.out.print("ERROR. Introduce de nuevo la palabra secreta: ");
			palabra = scanner.nextLine();
		}
		
		return palabra;
	}
	
	public Character pedirLetra(String nombre) {
		System.out.print(nombre + ", introduce una letra: ");
		String letra = scanner.nextLine();			
		
		while(letra.isEmpty() || letra.length() != 1) {
			System.out.println("ERROR. Introduce una letra: ");
			letra = scanner.next();
		}
		
		return letra.charAt(0);
	}
	
	public void limpiarPantalla() {        
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
	
	public void mostrarEstado(int fallos, String progreso) {
        System.out.println("\n" + getDibujoAhorcado(fallos));
        System.out.println("Palabra: " + progreso);
    }
	
	public void mostrarMensaje(String mensaje) {
		System.out.println(mensaje);
	}
	
	public void mostrarMarcador(String p1, int s1, String p2, int s2) {
        System.out.println("\n=== MARCADOR GLOBAL ===");
        System.out.println(p1 + ": " + s1 + " victorias");
        System.out.println(p2 + ": " + s2 + " victorias");
        System.out.println("=======================\n");
    }
	
	private String getDibujoAhorcado(int fallos) {
       switch(fallos) {
       		case 0:
       			return "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========";                 			
       		case 1:
       			return "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========";       			
       		case 2:
       			return "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========";       			
       		case 3:
       			return "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========";       			
       		case 4:
       			return "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========";       			
       		case 5:
       			return "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========";       			
       		case 6:
       			return "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n=========";
       		default:
       			return "ERROR";
        }
    }
	
	
	
	
	
	

}
