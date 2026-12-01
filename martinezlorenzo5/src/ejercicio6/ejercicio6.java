package ejercicio6;

import java.util.Scanner;

/*
 * Lorenzo Martínez Abelleira
 * 14/10/2026
 * Leer un número y mostrar su cuadrado, repetir el proceso hasta que se introduzca un número negativo.
 */
public class ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Math.pow(0, 0);
		double num=0,raiz=0;
		System.out.println("Escribe un numero (pon un numero negativo para salir");
		while(num>=0){
			num= teclado.nextDouble();
			raiz= Math.pow(num, 2);
			if(num>0) {
			System.out.println("El cuadrado del numero proporcionado es: "+raiz);
			}
		}
	}

}
