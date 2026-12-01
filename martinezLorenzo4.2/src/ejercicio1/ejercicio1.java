package ejercicio1;

import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe el primer nombre para comparar");
		String nombre=teclado.nextLine();
		System.out.println("Escribe el segundo nombre para comparar");
		String nombre2=teclado.nextLine();
		
		boolean identicos = iguales(nombre,nombre2);
		if(identicos) {
			System.out.println("Los dos nombres son iguales");
		}else {
			System.out.println("Los dos nombres son diferentes");
		}

	}
	
	public static boolean iguales(String nombre, String nombre2) {
		if(nombre.equalsIgnoreCase(nombre2)) {
			return true;
		}else {
			return false;
		}
		
	}
}
