package ejercicio7;
/*
 * Lorenzo Martínez Abelleira
 * 14/10/2026
 * Juego encontrar numero
 */
import java.util.Scanner;

public class ejercicio7 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int num=0;
		boolean acierto=false;
		int objetivo = (int)(Math.random()*50)+1;
		System.out.println("Escribe un numero hasta adivinar el objetivo");
		while(acierto==false) {
			num=teclado.nextInt();
			if(num<objetivo) {
				System.out.println("El objetivo es mayor que el numero proporcionado");
			}else if (num>objetivo) {
				System.out.println("El objetivo es menor que el numero proporcionado");
			}else if (num == objetivo) {
				acierto=true;
				System.out.println("Has encontrado el numero");
			}
		}
		
		
		
	}
}
