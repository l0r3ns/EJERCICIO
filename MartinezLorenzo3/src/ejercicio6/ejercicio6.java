package ejercicio6;

import java.util.Scanner;

public class ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe tu nombre: ");
		String nombre = teclado.nextLine();
		System.out.println("Escribe tus apellidos: ");
		String apellidos = teclado.nextLine();
		System.out.println("Escribe tu grado: ");
		String grado = teclado.nextLine();
		System.out.println("Escribe tu nota academica: ");
		double nota = teclado.nextDouble();
		
		System.out.println("Nombre: "+nombre);
		System.out.println("Apellidos: "+apellidos);
		System.out.println("Grado: "+grado);
		
		if(nota>=0.0 && nota<=10.0){
			
			if (nota<5.0) {
				System.out.println("Usted ha suspendido");
			}else if(nota<6.0) {
				System.out.println("Usted tiene un suficiente");
			}else if(nota<7.0) {
				System.out.println("Usted tiene un bien");
			}else if (nota<9.0) {
				System.out.println("Usted tiene un notable");
			}else if(nota<9.9){
				System.out.println("Usted tiene un sobresaliente");
			}else {
				System.out.println("Usted tiene matricula de honor");
			}		
		}else {System.out.println("La nota no cumple los parametros");}
	}

}
