package Ejercicio2;
/*
 * Lorenzo Martínez Abelleira
 * 06/10/2026
 * Ejercicio2
 */

import java.util.Scanner;
public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe tu nombre: ");
		String nombre = teclado.nextLine();
		System.out.println("Escribe tu edad: ");
		int edad = teclado.nextInt();
		System.out.println("Escribe tu nota academica: ");
		double nota = teclado.nextDouble();
		
		if (edad>=18) {
		if(nota>=7) {
		System.out.println(nombre+", usted ha sido admitido en el curso, cumple las condiciones requeridas.");	
		}else {System.out.println(nombre+",lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos minimos.");}
		}else{System.out.println(nombre+",lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos minimos.");}
	}

}
