package ejercicio13;
/*
 * Lorenzo Martínez Abelleira
 * 18/11/2026
 * Calcular el descuento aplicado 
 */
import java.util.Scanner;

public class ejercicio13 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe cuanto le ha costado el producto: ");
		int precio=teclado.nextInt();
		System.out.println("Escribe cuanto costaba sin el descuento: ");
		int precioSinDescuento=teclado.nextInt();

		double descuento = CalcularDescuento(precio,precioSinDescuento);
		System.out.println("El descuento que se ha aplicado es de un "+descuento+" %");
	}
	
	public static double CalcularDescuento(double a,double b) {
		double descuento = 1-(a/b);
		return descuento*100;
		
	}

}
