package ejercicio1;
/*
 * Lorenzo Martínez Abelleira
 * 12/11/2026
 * Mostrar por pantalla una cadena caracter por caracter
 */
import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe una cadena de caracteres: ");
		String cadena = teclado.nextLine();
		
		for(int i=0; i<cadena.length();i++) {
			System.out.println(cadena.charAt(i));
		}

	}

}
