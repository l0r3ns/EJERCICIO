package ejercicio12;
/*
 * Lorenzo Martínez Abelleira
 * 18/11/2026
 * Convertir km a millas
 */
import java.util.Scanner;

public class ejercicio12 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe cuantos km ha recorrido: ");
		int km=teclado.nextInt();
		double kilometros=kmamillas(km);
		System.out.println("Ha recorrido un total de "+kilometros+" millas");
	}
	public static double kmamillas(int km) {
		double millas= km/1.60934 ;
	
		return millas;
	}

}