package ejercicio18;
/*
 * Lorenzo Martínez Abelleira
 * 19/11/2026
 * Calcular letra DNI
 */
import java.util.Scanner;

public class ejercicio18 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe el DNi para calcular la letra");
		int dni=teclado.nextInt();
		String letra = letraDni(dni);
		System.out.println("Tu dni es: "+dni+letra);

	}
	public static String letraDni(int a) {
		String num[]= {"T","R","W","A","G","M","Y","F","P","D","X","B","N","J","Z","S","Q","V","H","L","C","K","E"};
		int posicion = (a%23);
		String letra=num[posicion];
		return letra;
	}
}
