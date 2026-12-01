package ejercicio3;
/*
 * Objetivo crear un switch para ver la nota de un alumno
 * lorenzo martínez abelleira
 * 08/10/2026
 */
import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int nota;
		System.out.println("Escribe tu nota: ");
		nota = teclado.nextInt();
		switch(nota){
		case 0:
			System.out.println("Estas suspenso");
			break;
		case 1:
			System.out.println("Estas suspenso");
			break;
		case 2:
			System.out.println("Estas suspenso");
			break;
		case 3:
			System.out.println("Estas suspenso");
			break;
		case 4:
			System.out.println("Estas suspenso");
			break;
		case 5:
			System.out.println("Califición: Suficiente");
			break;
		case 6:
			System.out.println("Califición: Bien");
			break;
		case 7:
			System.out.println("Califición: Notable");
			break;
		case 8: 
			System.out.println("Califición: Notable");
			break;
		case 9:
			System.out.println("Califición: Sobresaliente");
			break;
		case 10:
			System.out.println("Califición: Matricula de honor");
			break;
		default:
			System.out.println("La nota no es valida");
			break;
		}

	}

}
