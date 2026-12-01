package ejercicio5;
/*
 * calcular la media de 20 numeros
 * Lorenzo Martínez Abelleira
 */
import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int tamano = 20;
		int num[];
		num= new int[tamano];
		int contador=0, numero,suma=0;
		double media;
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
			suma+=num[i];
		}
		media= (double) suma/tamano;
		System.out.println("La media es: "+media);
	}

}
