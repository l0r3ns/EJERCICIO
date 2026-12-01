package ejercicio19;
/*
 * Lorenzo Martinez Abelleira
 * 19/11/2026
 * Aplicar el teorema de pitagoras
 */
import java.util.Scanner;

public class ejercicio19 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe el primer numero para calcular la ecuacion de pitagoras");
		int num1=teclado.nextInt();
		System.out.println("Escribe el segundo numero para calcular la ecuacion de pitagoras");
		int num2=teclado.nextInt();
		System.out.println("Escribe el resultado para comprobar la ecuacion de pitagoras");
		int num3=teclado.nextInt();
		
		boolean iguales=ecuacion(num1,num2,num3);
		if(iguales) {
			System.out.println("La ecuacion se cumple");
		}else {
			System.out.println("La ecuacion no se cumple");
		}
	}
	public static boolean ecuacion(int a,int b, int c) {
		boolean pitagoras;
		if((a*a)+(b*b)==(c*c)){
			return true;
		}else {
			return false;
		}
	}

}
