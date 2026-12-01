package ejercicio10;
/*
 * Lorenzo Martínez Abelleira
 * 03/11/2026
 * Calcular mayor menos y media de p alturas
 */
import java.util.Scanner;

public class ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		double num[];
		System.out.println("Cuantas alturas quieres evaluar");
		int p=teclado.nextInt();
		num= new double[p];
		double sumadatos=0, max, min;
		int contmax=0,contmin=0;
		for(int i=0; i<p;i++) {
			System.out.println("escribe una altura");
			num[i]=teclado.nextDouble();
			sumadatos+=num[i];
			
		}
		
		double media= (double)sumadatos/p;
		max=num[0];
		min=num[0];
		for(int i=0; i<p;i++) {
			if(num[i]>=max) {
				max=num[i];
			}
			if(num[i]<=min) {
				min=num[i];
			}
			if(num[i]>media) {
				contmax++;
			}else if(num[i]<media) {
				contmin++;
			}
		}
		
		System.out.println("La media es: "+media);
		System.out.println("La altura mas alta es: "+max);
		System.out.println("Hay "+contmax+" alturas por encima de la media");
		System.out.println("La altura mas baja es: "+min);
		System.out.println("Hay "+contmin+" alturas por debajo de la media");
	}

}
