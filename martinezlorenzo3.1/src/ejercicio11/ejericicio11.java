package ejercicio11;
/*
 * Contar del 1 al 100 y viceversa
 */
public class ejericicio11 {

	public static void main(String[] args) {
		final int limite=101;
		int num[];
		num= new int[limite];
		int num2[];
		num2= new int[limite];
		
		for(int i=0;i<limite;i++) {
			num[i]=i;
			System.out.println(num[i]);
		}
		for(int i=0;i<limite;i++) {
			num2[i]=num[num.length-i-1];
			System.out.println(num2[i]);
		}

	}

}
