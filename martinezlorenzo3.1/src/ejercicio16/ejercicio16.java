package ejercicio16;
/*
 * Mostrar numeros repetidos iguales al valor del numero hasta 10 mediante arrays fill
 * Lorenzo Martínez Abelleira
 * 04/11/2026
 */
import java.util.Arrays;

public class ejercicio16 {

	public static void main(String[] args) {
		final int limite=11;
		int num[];
		num= new int[limite];
		for(int i=0;i<limite;i++) {
			Arrays.fill(num, 0,i,i);
			for(int g=0;g<i;g++) {
				System.out.println(num[g]);
				}	
			}
		
	}

}
