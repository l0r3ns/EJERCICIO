package ejercicio2;

import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Que has comprado?");
		String producto=teclado.nextLine();
		System.out.println("Cuantos has comprado");
		int cantidad = teclado.nextInt();
		System.out.println("Cuanto vale la unidad");
		double precio=teclado.nextDouble();
		System.out.println("De cuanto es el descuento");
		int descuento= teclado.nextInt();
		
		double subtotal =productosDescuento(precio,cantidad,descuento);
		System.out.println("Usted ha adquirido "+cantidad+" "+producto+", a un precio de "+precio+" la unidad.");
		System.out.println("El precio a pagar es "+(cantidad*precio)+" $, pero al aplicarle el descuento de "+descuento+"% se queda en un total de "+subtotal+" $");

	}

	public static double productosDescuento(double precio, int cantidad, int descuento) {
		double preciofinal = precio*cantidad;
		double preciodescuento= preciofinal*((double)descuento/100);
		preciofinal-=preciodescuento;

		return preciofinal;
	}
}
