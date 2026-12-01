package ejercicio3;
/*
 * Lorenzo Martínez Abelleira
 * 12/11/2026
 * Tres primeros caracteres de nombre y apellidos juntos en mayuscula
 */
import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe tu nombre: ");
		String nombre = teclado.nextLine();
		System.out.println("Escribe tu primer apellido: ");
		String apellido1 = teclado.nextLine();
		System.out.println("Escribe tu segundo apellido: ");
		String apellido2 = teclado.nextLine();
		
		String usuario = nombre.substring(0,3)+apellido1.substring(0,3)+apellido2.substring(0,3);
		usuario=usuario.toUpperCase();
		System.out.println(usuario);
	}

}
