package ejercicio12;

import java.util.Scanner;

/*
 * potencia sin enunciado matematico
 */
public class ejercicio12 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Escribe que numero quieres elevar");
		int num = teclado.nextInt();
		System.out.println("Escribe a cuanto quieres elevar el numero");
		int potencia = teclado.nextInt();
		int resultado=1;
		for(int i=0;i<potencia;i++) {
			resultado*=num;
		}
		System.out.println("EL numero elevado es "+resultado);
	}

}
