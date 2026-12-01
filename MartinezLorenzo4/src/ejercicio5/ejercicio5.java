package ejercicio5;
/*
 * Objetivo crear una calculadora
 * lorenzo martínez abelleira
 * 08/10/2026
 */
import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce un valor");
		double valor1= teclado.nextDouble();
		System.out.println("Introduce otro valor");
		double valor2= teclado.nextDouble();
		double resultado ;
		
		
		
		
		System.out.println("Estos es una calculadora");
		System.out.println("Para sumar pulsa 1 ");
		System.out.println("Para restar pulsa 2");
		System.out.println("Para multiplicar pulsa 3");
		System.out.println("Para dividir pulsa 4");
		int eleccion= teclado.nextInt();
		
		
		switch(eleccion) {
		case 1:
			resultado = valor1+valor2;
			System.out.println("Resultado:" +resultado);
			break;
		case 2:
			resultado = valor1-valor2;
			System.out.println("Resultado:" +resultado);
			break;
		case 3:
			resultado = valor1*valor2;
			System.out.println("Resultado:" +resultado);
			break;
		case 4: 
			resultado = valor1/valor2;
			System.out.println("Resultado:" +resultado);
			break;
		default: 
			System.out.println("Opcion no valida");
			break;
		
		
		}
		

	}

}
