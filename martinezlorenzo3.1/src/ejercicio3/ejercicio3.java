package ejercicio3;
/*
 * Lorenzo Martínez Abelleira
 * de 10 numeros enteros coger el mayor y el menor
 */
import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int tamano = 10;
		int num[];
		num= new int[tamano];
		int contador=0, numero,max, min;
		while (contador<tamano) {
			System.out.println("escribe un numero no nulo");
			numero=teclado.nextInt();
			if(numero!=0) {
			num[contador]=numero;	
			contador++;
			}else {
				System.out.println("El numero es nulo");
			}
		}
		max=num[0];
		min=num[0];
		for (int i=0;i<tamano  ;i++) {
			if (max<num[i]) {
				max=num[i];
			}else if (min>num[i]) {
				min=num[i];
			}
		}
		
		System.out.println("El numero mas grande entre los proporiconados es: "+max);
		System.out.println("El numero mas pequeño entre los proporiconados es: "+min);
	}

}
