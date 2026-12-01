package ejercicio18;
/*
 * Numeros aleatorios del 0 al 9 con un array de 30 valores
 * Lorenzo Martínez Abelleira
 * 05/11/2026
 */
public class ejercicio18 {

	public static void main(String[] args) {
		final int limite=30;
		int num[];
		num= new int[limite];
		for(int i=0;i<limite;i++) {
			num[i]=(int)(Math.random()*10);
			System.out.println(num[i]);
		}

	}

}
