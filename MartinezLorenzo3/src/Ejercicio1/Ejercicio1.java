package Ejercicio1;

import java.util.Scanner;
/*
 * Lorenzo Martínez Abelleira
 * 06/10/2026
 * Ejericicio1
 */

public class Ejercicio1 {

	public static void main(String[] args) {
		
		
	Scanner teclado = new Scanner(System.in);
	System.out.println("Dime un numero: ");
	int num = teclado.nextInt();
	System.out.println("Dime otro numero: ");
	int num2 = teclado.nextInt();
	if (num<=num2) {
		if(num==num2) {
			System.out.println("El numero "+num2+" es igual que el numero "+num);
		}else{
			System.out.println("El numero "+num2+" es mayor que el numero "+num);
		}
	}else {
		System.out.println("El numero "+num+" es mayor que el numero "+num2);
	}
	System.out.println("FIn del programa");
}
}