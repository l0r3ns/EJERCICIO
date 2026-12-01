package ejercicio15;
/*
 * Lorenzo Martínez Abelleira
 * 18/11/2026
 * Calcular suma y media de un array
 */
import java.lang.reflect.Array;

public class ejercicio15 {

	public static void main(String[] args) {
		final int tamano = 50;
		int num[];
		num= new int[tamano];
		
		for(int i=0;i<tamano;i++) {
			num[i]=i+50;
		}
		
		int suma = sumaArray(num);
		double media = mediaArray(num,suma);

		System.out.println("La suma de los numeros es: "+suma);
		System.out.println("La media de los numeros es: "+media);
	}
	
	public static int sumaArray(int array[]) {
		//Calculamos la media del array
		int suma=0;
		for(int i=0;i<array.length;i++) {
			suma+=array[i];
		}
		return suma;
		
	}
	
	public static double mediaArray(int array[], int a) {
		//Calculamos la media
		double media= a/array.length;
		
		return media;
	}

}

