package ejercicio5;

import java.util.Scanner;

/*
 * Lorenzo Martínez Abelleira
 * calcular un factorial
 */
public class ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("De que numero quieres calcular su factorial");
		int num = teclado.nextInt();
		int factorial=1;
		for(int i=0;i<num;i++) {
		factorial*=(num-i);	
		}
		System.out.println("El factorial de "+num+" es "+factorial);
	}

}
