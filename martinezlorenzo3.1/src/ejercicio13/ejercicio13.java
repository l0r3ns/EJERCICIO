package ejercicio13;
/*
 * Lorenzo Martínez Abelleira
 * 01/11/2026
 * Sumar v valores al numero i p veces
 */
import java.util.Scanner;

public class ejercicio13 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int num[];
		System.out.println("escribe el tamaño del array");
		int p=teclado.nextInt();
		num= new int[p];
		
		System.out.println("Por que numero quieres empezar");
		int I=teclado.nextInt();
		System.out.println("De cuanto en cuanto quieres sumar");
		int v=teclado.nextInt();
		
		for(int i=0;i<p;i++) {
			num[i]=I+v*i;
			System.out.println(num[i]);
		}
	}

}
