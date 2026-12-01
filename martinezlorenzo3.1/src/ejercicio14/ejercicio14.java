package ejercicio14;
/*
 * Mostrar numeros repetidos iguales al valor del numero hasta 10
 * Lorenzo Martínez Abelleira
 * 04/11/2026
 */
public class ejercicio14 {

	public static void main(String[] args) {
		final int limite=11;
		int num[];
		num= new int[limite];
		for(int i=0;i<limite;i++) {
			for(int g=0;g<i;g++) {
				num[g]=i;
				System.out.println(num[g]);
			}
		}
	}

}
