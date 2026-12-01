package Ejercicio2;
import java.util.Scanner;
public class Ejercicio2 {

	public static void main(String[] args) {
		double dinero;
		double cambio;
		 Scanner teclado = new Scanner(System.in);
		 System.out.println("Escribe los euros para pasarlo a pesetas");
		 dinero = teclado.nextDouble();
		 cambio = dinero *(166.386);
		 System.out.println("La nueva cantidad son"+cambio+" pesetas");
		 System.out.println("Escribe las pesetas para pasarlo a euros");
		 cambio = dinero /(166.386);
		 System.out.println("La nueva cantidad son"+cambio+" euros");
	}

}
