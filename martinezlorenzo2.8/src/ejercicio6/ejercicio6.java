package ejercicio6;

import java.util.Scanner;

/*
 * leer numeros y decir si es negativo
 */
public class ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		boolean negativo= false;
		int num,contador=0;
		
		while (contador<=100) {
			System.out.println("escribe un numero no nulo");
			num=teclado.nextInt();
			if(num!=0) {
				if(num<0) {
					negativo=true;
				}
				contador++;
			}else {
				System.out.println("El numero es nulo");
			}
		}
		
		if(negativo==true) {
			System.out.println("El sistema ha detectado un negativo");
		}else {
			System.out.println("El sistema no ha detectado un negativo");
		}
		
	}
}


