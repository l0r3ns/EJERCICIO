package ejercicio8;
/*
 * calcular mayor o menor de un numero aleatorio
 * Lorenzo Martínez Abelleira
 * 03/11/2026
 */
import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int limite=100;
		double num[];
		double prueba;
		int muestra=0;
		num= new double[limite];
		for(int i=0;i<limite;i++) {
			num[i]=Math.random();
			System.out.println("Escribe un numero: ");
			prueba = teclado.nextDouble();
			if(prueba<=num[i]) {
				muestra++;
			}
		}
		System.out.println("Hay "+muestra+"numeros mayores o iguales en la lista");

		
	}

}
