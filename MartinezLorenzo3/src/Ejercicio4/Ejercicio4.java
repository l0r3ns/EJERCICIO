package Ejercicio4;
/*
 * Lorenzo Martínez Abelleira
 * 06/10/2026
 * Ejercicio4
 */

import java.util.Scanner;
public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe tu nombre: ");
		String nombre = teclado.nextLine();
		System.out.println("Escribe tus apellidos: ");
		String apellidos = teclado.nextLine();
		System.out.println("Escribe el importe1: ");
		int importe1 = teclado.nextInt();
		System.out.println("Escribe el importe2: ");
		int importe2 = teclado.nextInt();
		System.out.println("Escribe el importe3: ");
		int importe3 = teclado.nextInt();
		System.out.println("Escribe el importe4: ");
		int importe4 = teclado.nextInt();
		
		double importeMedio = (importe1+importe2+importe3+importe4)/(double)4;
		
		
		System.out.println("Nombre: "+nombre);
		System.out.println("Apellidos: "+apellidos);
		System.out.println("Importe gastado 1: "+importe1);
		System.out.println("Importe gastado 2: "+importe2);
		System.out.println("Importe gastado 3: "+importe3);
		System.out.println("Importe gastado 4: "+importe4);
		System.out.println("Importe medio: "+importeMedio);
		
		if ((importe1+importe2+importe3+importe4)>=300) {
			System.out.println("Usted ha sido premiado con un bono de descuento de 50 euros!!");
		}else {System.out.println("Lo sentimos pero sus compras no han alcanzado los 300 euros este mes, no dispone de descuento.");}
	}

}
