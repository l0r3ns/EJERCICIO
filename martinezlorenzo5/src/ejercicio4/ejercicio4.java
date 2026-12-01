package ejercicio4;

import java.util.Scanner;

/*
 * Lorenzo Martínez Abelleira
 * 14/10/2026
 * sumar numeros mayores que 0 y calcular la media
 */
public class ejercicio4 {

	public static void main(String[] args) {
		double media;
		int contador=0,suma=0,num=0;
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe numeros positivos (0) para salir");
		do {
			num = teclado.nextInt();
		if(num>0) {
			suma+=num;
			contador++;
		}else {
			System.out.println("El numero no es positivo");
		}
		}while(num !=0);
		
		System.out.println("Has puesto "+contador+" numeros.");
		System.out.println("La suma de todos los numeros positivos es: "+suma);
		media = suma/contador;
		System.out.println("La media de todos los numeros positivos es: "+media);
		
		System.out.println("Fin");
	}

}
