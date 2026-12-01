package ejercicio4;
/*
 * Lorenzo Martínez Abelleira
 * 12/11/2026
 * Contar vocales
 */
import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe una cadena de caracteres: ");
		String cadena = teclado.nextLine();
		int contadorA=0,contadorE=0,contadorI=0,contadorO=0,contadorU=0;
		for(int i=0; i<cadena.length();i++) {
			if (cadena.charAt(i) == 'a' || cadena.charAt(i) == 'A') {
			    contadorA++; 
			}else if (cadena.charAt(i) == 'e' || cadena.charAt(i) == 'E') {
			    contadorE++; 
			}else if (cadena.charAt(i) == 'i' || cadena.charAt(i) == 'I') {
			    contadorI++; 
			}else if (cadena.charAt(i) == 'o' || cadena.charAt(i) == 'O') {
			    contadorO++; 
			}else if (cadena.charAt(i) == 'u' || cadena.charAt(i) == 'U') {
			    contadorU++; 
			}
		}
		System.out.println("La cadena tiene: "+contadorA+" letras A");
		System.out.println("La cadena tiene: "+contadorE+" letras E");
		System.out.println("La cadena tiene: "+contadorI+" letras I");
		System.out.println("La cadena tiene: "+contadorO+" letras O");
		System.out.println("La cadena tiene: "+contadorU+" letras U");

	}

}
