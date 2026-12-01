package ejercicio7;
/*
 * Contar con p y q array
 * Lorenzo Martínez Abelleira
 */
import java.util.Scanner;

public class ejercicio7 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int num[];
		System.out.println("escribe el tamaño del array");
		int p=teclado.nextInt();
		num= new int[p];
		System.out.println("escribe por donde empieza");
		int q=teclado.nextInt();
		
		for (int i=0;i<p  ;i++) {
			num[i]=q;
			q++;
			System.out.println(num[i]);
		}

	}

}
