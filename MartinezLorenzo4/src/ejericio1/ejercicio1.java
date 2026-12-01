package ejericio1;
/*
 * objetivo contratar dependiendo de la edad y el salario
 * lorenzo martínez abelleira
 * 08/10/2026
 */
import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe tu nombre: ");
		String nombre = teclado.nextLine();
		System.out.println("Escribe tus apellidos: ");
		String apellidos = teclado.nextLine();
		System.out.println("Escribe edad: ");
		int edad = teclado.nextInt();
		System.out.println("Escribe tu salario: ");
		int salario = teclado.nextInt();
		
		if (edad>=45 || salario>=30000) {
		System.out.println("Usted no cumple nuestro perfil.");	
		}else {
			System.out.println("Escribe tus años de experiencia: ");
			int xp = teclado.nextInt();
			System.out.println("Escribe tu cantidad de proyectos: ");
			int proyectos = teclado.nextInt();
			if(xp>=2 && proyectos>=3) {
				System.out.println("En horabuena. Ha sido contratado");	
			}else {System.out.println("Usted no cumple nuestro perfil.");}
		}
		 
		
		
	}

}
