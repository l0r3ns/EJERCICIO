package ejercicio7;

import java.util.Scanner;

/*
 * leer y contar negativos y positivos
 */
public class ejercicio7 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int positivos=0;
		int negativos=0;
		int num,contador=0;
		
		while (contador<=100) {
			System.out.println("escribe un numero no nulo");
			num=teclado.nextInt();
			if(num!=0) {
				if(num<0) {
					negativos++;
				}else if(num>0) {
					positivos++;
				}
				contador++;
			}else {
				System.out.println("El numero es nulo");
			}
		}
		System.out.println("Hay "+positivos+" numeros positivos");	
		System.out.println("Hay "+negativos+" numeros negativos");		
	}

}
