package ejercicio4;
/*
 * mostrar positivos y negativos
 * Lorenzo Martínez Abelleira
 */
import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int tamano = 20;
		int num[],positivo[],negativo[];
		num= new int[tamano];
		int contadormenos=0,contadormas=0;
		positivo = new int[tamano];
		negativo = new int[tamano];
		for (int i=0;i<tamano  ;i++) {
			System.out.println("Escribe un numero ");
			num[i]=teclado.nextInt();
			if(num[i]>=0) {
				positivo[contadormas]=num[i];
				contadormas++;
			}else if(num[i]<0) {
				negativo[contadormenos]=num[i];
				contadormenos++;
			}
		}
		
		
		System.out.println("Positivos: ");
		for (int i=0;i<contadormas  ;i++) {
			System.out.println(positivo[i]);
		}
		
		System.out.println("Negativos: ");
		for (int i=0;i<contadormenos  ;i++) {
			System.out.println(negativo[i]);
		}
	}

}
