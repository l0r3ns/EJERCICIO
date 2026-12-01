package Ejercicio3;
import java.util.Scanner;
public class Ejercicio3 {

	public static void main(String[] args) {
		 Scanner teclado = new Scanner(System.in);
		 double num1,num2;
		 System.out.println("Escibe un valor1");
		 num1=teclado.nextDouble();
		 System.out.println("Escribe otro valor2");
		 num2=teclado.nextDouble();
		 double cambio;
		 cambio= num1;
		 num1 = num2*-1;
		 num2= cambio*-1;
		 System.out.println("Loa valores intercambiados son: "+num1+ "y "+num2);
	}

}
