package ejercicio9;
/*
 * Lorenzo Martínez Abelleira
 * 03/11/2026
 * Mostrar la posicion del numero pedido al usuario
 */
import java.util.Scanner;

public class ejercicio9 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int limite=100;
		int num[];
		num= new int[limite];
		int muestra;
		System.out.println("Escribe un numero: ");
		muestra = teclado.nextInt();
		for(int i=0;i<limite;i++) {
			num[i]=(int) (1+Math.random()*10);
			if(muestra==num[i]) {
				System.out.println("El numero se encuentra en la posicion: "+i);
			}
		}

	}

}
