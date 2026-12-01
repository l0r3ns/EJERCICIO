package ejercicio9;

public class ejercicio9 {

	public static void main(String[] args) {
		int suma=0,producto=1;
		for(int i=1;i<=10;i++) {
			suma+=i;
			producto*=i;
		}
		System.out.println("La suma de los diez primeros numeros es: "+suma);
		System.out.println("La mutliplicacion de los diez primeros numeros es: "+producto);
	}

}
