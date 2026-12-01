package ejercicio6;
/*
 * m, n numeros repetidos arraus
 * Lorenzo Martínez Abelleira
 */
import java.util.Scanner;

public class ejercicio6 {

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
