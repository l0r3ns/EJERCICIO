package ejercicio16;
/*
 * Lorenzo Martinez Abelleira
 * 19/11/2026
 * Rellenar un vector con math.random
 */
import java.util.Arrays;
import java.util.Scanner;

public class ejercicio16 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("De cuantos numeros quieres que sea el vector");
		int lim=teclado.nextInt();
		
		double num[];
		num=rellenarVector(lim);
		for(int i=0;i<lim;i++) {
			System.out.println("Numero en la poscion "+(i+1)+" del vector: "+num[i]);
		}
		
	}

	public static double[] rellenarVector(int a) {
		double num[];
		num= new double[a];
		
		for(int i=0;i<a;i++) {
			num[i]=Math.random();
		}
		return num;
	}
}

