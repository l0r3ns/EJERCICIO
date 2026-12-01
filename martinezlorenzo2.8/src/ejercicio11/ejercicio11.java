package ejercicio11;
/*
 * sumar pares e impares entre 100y 200
 */
public class ejercicio11 {

	public static void main(String[] args) {
		int sumapares=0,sumaimpares=0;
		for(int i=100;i<=200;i++) {
			if(i%2==0) {
				sumapares+=i;
			}else {
				sumaimpares+=i;
			}
			
		}
		System.out.println("La suma de todos los numeros pares entre 100 y 200 es: "+sumapares);
		System.out.println("La suma de todos los numeros impares entre 100 y 200 es: "+sumaimpares);
	}

}
