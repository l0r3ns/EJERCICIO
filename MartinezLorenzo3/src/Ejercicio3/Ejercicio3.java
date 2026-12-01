package Ejercicio3;
/*
 * Lorenzo Martínez Abelleira
 * 06/10/2026
 * Ejercicio3
 */

import java.util.Scanner;
public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe tu edad: ");
		int edad = teclado.nextInt();
		teclado.nextLine();
		if (edad>=18) {
			System.out.println("Escribe tu nombre: ");
			
			String nombre = teclado.nextLine();	
			System.out.println("Escribe tus apellidos: ");
			
			String apellidos = teclado.nextLine();
			
			
			System.out.println("Nombre: "+nombre);
			System.out.println("Apellidos: "+apellidos);
			System.out.println("Edad: "+edad);
		}else {System.out.println("No tiene la edad requerida para realizar estos estudios.");}
	}

}
