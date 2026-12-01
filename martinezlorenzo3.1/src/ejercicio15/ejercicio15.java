package ejercicio15;
/*
 * Lorenzo Martínez Abelleira
 * 04/11/2026
 * Array de n numeros que contengan el numero m
 */
import java.util.Scanner;

public class ejercicio15 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int num[];
		System.out.println("escribe el tamaño del array");
		int n=teclado.nextInt();
		num= new int[n];
		System.out.println("escribe un numero no nulo");
		int m=teclado.nextInt();
		
		for (int i=0;i<n  ;i++) {
			num[i]=m;
			System.out.println(num[i]);
		}

	}

}
