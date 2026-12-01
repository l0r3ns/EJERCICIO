package ejercicio12;
/*
 * Lorenzo Martínez Abelleira
 * 04/11/2026
 * Menu para mostrar datos y leer
 */
import java.util.Scanner;

public class ejercicio12 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int limite=10;
		int num[];
		num= new int[limite];
		
		System.out.println("Escribe 1 para mostrar valores, 2 para introducir valor, 3 salir");
		int opt= teclado.nextInt();
		do {
			switch(opt) {
				case 1: 
					for(int i=0; i<limite; i++) {
						System.out.println(num[i]);
					}
					break;
				case 2:
					for(int i=0; i<limite; i++) {
						System.out.println("Escribe un numero para la posicion "+i);
						num[i]=teclado.nextInt();
				
					}
					break;
				case 3:
					break;
			
				default:
					System.out.println("Escribe 1 para mostrar valores, 2 para introducir valor, 3 salir");
					opt= teclado.nextInt();
			}
		}while(opt!=3);

	}

}
