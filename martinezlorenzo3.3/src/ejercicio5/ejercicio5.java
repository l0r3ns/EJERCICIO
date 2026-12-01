package ejercicio5;
/*
 * Lorenzo Martínez Abelleira
 * 21/11/2026
 * Comprobar si es palindromo
 */
import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
		
		//String nuevo = new StringBuilder(frase).reverse().toString();
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe una cadena de caracteres: ");
		String cadena = teclado.nextLine();
		String cadenalimpia=cadena.replace(" ", "");;
		cadenalimpia=cadenalimpia.toLowerCase();
		boolean interruptor=false;
		int contador=0;
		do {
			if(cadenalimpia.charAt(contador)==cadenalimpia.charAt(cadenalimpia.length()-1-contador)) {
				contador++;
			}else {
				interruptor=true;
			}
		}while(interruptor==false && contador<cadenalimpia.length());
		
		if(contador==cadenalimpia.length()) {
			System.out.println("La cadena es palindromo");
		}else {
			System.out.println("La cadena no es palindromo");
		}
	}

}
	