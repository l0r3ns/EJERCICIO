package ejercicio10;

import java.util.Scanner;

/*
 * leer notas
 */
public class ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int nota;
		boolean sobresaliente=false;
		do{
			System.out.println("escribe la nota(-1 para salir)");
			nota=teclado.nextInt();
			if(nota>=0 && nota<=10) {
				if(nota==10) {
					sobresaliente=true;
				}
			}else {
				System.out.println("La nota no esta entre 1 y 10");
			}
						
		}while(nota != -1);
		
		if(sobresaliente == true) {
			System.out.println("Hay un 10 entre las notas");
		}else {
			System.out.println("No hay un 10 entre las notas");

		}
	}

}
