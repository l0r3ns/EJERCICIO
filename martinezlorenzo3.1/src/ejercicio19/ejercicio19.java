package ejercicio19;
/*
 * Lorenzo Martinez Abelleira
 * 05/11/2026
 * Ordenar puntuaciones de ajedrez
 */
import java.util.Arrays;
import java.util.Scanner;

public class ejercicio19 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int limite=8;
		final int puntuacionmin=1000;
		final int puntuacionmax=2800;
		int num[];
		num= new int[limite];
		int contador=0;
		while(contador<limite) {
			System.out.println("Escribe una puntuacion");
			num[contador]=teclado.nextInt();
			if((num[contador]<puntuacionmax) && (num[contador]>puntuacionmin)) {
				contador++;
				
			}else {
				System.out.println("La puntuacion no esta dentro de los parametros");
			}
		}
		Arrays.sort(num);
		for (int i=0;i<limite;i++) {
			System.out.println("Posicion numero "+i+": "+num[num.length-i-1]);
		}
		
		
		
		
		
	}

}
