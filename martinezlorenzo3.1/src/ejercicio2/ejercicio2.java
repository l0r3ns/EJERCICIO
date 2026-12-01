package ejercicio2;
/*
 * almacenar 10 numeros no nulos
 * Lorenzo Martínez Abelleira
 */
import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int tamano = 10;
		int num[];
		num= new int[tamano];
		int contador=0, numero;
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
		for (int i=0;i<tamano  ;i++) {
			System.out.println(num[i]);
		}
	}

}
