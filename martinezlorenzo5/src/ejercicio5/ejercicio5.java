package ejercicio5;

import java.util.Scanner;

/*
 * Lorenzo Martínez Abelleira
 * 14/10/2026
 * media de numeros positivos y ceros
 */
public class ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		double mediapos, medianeg;
		int zeros=0, sumpos=0,sumneg=0,contadorpos=0,contadorneg=0,num;
		
		System.out.println("Escribe 10 numeros: ");
		for (int i=0; i<10; i++) {
			num=teclado.nextInt();
			if(num>0) {
				sumpos+=num;
				contadorpos++;
			}else if (num<0) {
				sumneg+=num;
				contadorneg++;
			}else if (num==0) {
				zeros++;
			}
		}
		mediapos = sumpos/(double)contadorpos++;
		System.out.println("La media de numeros positivos es: "+mediapos);
		
		medianeg = sumneg/(double)contadorneg++;
		System.out.println("La media de numeros negativos es: "+medianeg);
		
		System.out.println("Hay un total de "+zeros+" ceros");
	}

}
