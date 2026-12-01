package ejercicio2;
/*
 * Lorenzo Martínez Abelleira
 * 12/11/2026
 * Comparador de cadena de caracteres
 */
import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe una cadena de caracteres: ");
		String cadena = teclado.nextLine();
		System.out.println("Escribe una cadena de caracteres: ");
		String cadena2 = teclado.nextLine();
		
		if(cadena.equalsIgnoreCase(cadena2)) {
			System.out.println("Ambas cadenas son iguales");
		}else {
			System.out.println("Ambas cadenas no son iguales");
		}

	}

}
