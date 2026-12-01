package ejercicio14;
/*
 * Lorenzo Martínez Abelleira
 * 18/11/2026
 * Crear una piramide*
 */
import java.util.Scanner;

public class ejercicio14 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Dime las filas que quiere que tenga la piramide");
		int filas= teclado.nextInt();
		teclado.nextLine();
		System.out.println("Dime los caracteres que quiere que tenga la piramide");
		String carac= teclado.nextLine();
		
		piramide(filas,carac);

	}
	public static void piramide(int a, String b) {
		int espacios=a-1;
		for(int i=0;i<a;i++) {
			for(int z=0; z<espacios;z++) {
				System.out.print(" ");
			}
			for(int j=0;j<=2*i;j++) {
				System.out.print(b);
					
			}
			
			System.out.println();
			espacios--;
		}
	}

}
