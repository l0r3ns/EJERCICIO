package ejercicio1;
/*
 * guardar 10 numeros arrays
 * Lorenzo Martínez Abelleira
 */
import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int tamano = 10;
		int num[];
		num= new int[tamano];
		for (int i=0;i<tamano  ;i++) {
			System.out.println("Escribe un numero ");
			num[i]=teclado.nextInt();
		}
		for (int i=0;i<tamano  ;i++) {
			System.out.println(num[i]);
		}
		
	}

}
