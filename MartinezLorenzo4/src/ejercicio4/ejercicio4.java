package ejercicio4;
/*
 * Objetivo calcular la nota media de un alumno y redondear
 * lorenzo martínez abelleira
 * 08/10/2026
 */
import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double nota1,nota2,nota3,nota4;
		System.out.println("Escribe una nota");
		nota1 = teclado.nextDouble();
		System.out.println("Escribe otra nota");
		nota2 = teclado.nextDouble();
		System.out.println("Escribe otra nota");
		nota3 = teclado.nextDouble();
		System.out.println("Escribe otra nota");
		nota4 = teclado.nextDouble();

		
		double media = (nota1+nota2+nota3+nota4)/4;
		System.out.println("La media de las 4 notas es: "+media);
		
		System.out.println("El redondedo de la media hacia arriba de las 4 notas es: "+Math.ceil(media));
		System.out.println("El redondedo de la media hacia abajo de las 4 notas es: "+Math.floor(media));
		
		if(media>8) {
			System.out.println("Puedes acceder a cursos superiores");
			
		}else {System.out.println("La nota media no da para acceder a cursos superiores  ");}
		
	}

}
