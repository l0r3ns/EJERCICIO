package ejercicio4;

import java.util.Scanner;

/*
 * Lorenzo Martínez Abelleira
 * 
 */
public class ejercicio4 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Hasta que numero quieres sumar?");
		int num = teclado.nextInt();
		
		for(int i=0;i<=num;i++) {
			System.out.println(i);
		}
	}

}
