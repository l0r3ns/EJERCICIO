package ejercicio8;
/*
 * Lorenzo Martínez Abelleira
 * 14/10/2026
 * aplicacion de senderismo
 */
import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe tu nombre");
		String nombre = teclado.nextLine();
		System.out.println("Escribe tus apellidos");
		String apellidos = teclado.nextLine();
		boolean requesito=false;
		int edad;
		System.out.println("Escribe tu edad");
		while(requesito==false) {
			edad=teclado.nextInt();
			if (edad>=18 && edad<=45) {	
				requesito= true;		
				
			}else {
				System.out.println("La edad debe de ser entre 18 y 45");
			}
		}
		
		System.out.println("Cuantas rutas has realizado?");
		int numrutas= teclado.nextInt();
		System.out.println("Cual fue la distancia de la ultima ruta?");
		double distanciamax= teclado.nextDouble();
		double sumadistancia = distanciamax;
		String ciudad,ciudadfinal="";
		for (int i=0; i<5;i++) {
			System.out.println("Escribe la distancia de una de tus ultimas rutas");
			double distancia=teclado.nextDouble();
			teclado.nextLine();
			System.out.println("Escribe la ciudad");
			ciudad = teclado.nextLine();
			sumadistancia+=distancia;
			
			if (distancia>distanciamax) {
				distanciamax=distancia;
				 ciudadfinal=ciudad;
			}
			
		}
		double distanciamedia= sumadistancia/(double)5;
		
		System.out.println("Nombre: "+nombre);
		System.out.println("Apellidos: "+apellidos);
		System.out.println("Numero de rutas realizadas: "+numrutas);
		
		System.out.println("Distancia media (5 ultimas rutas): "+distanciamedia );
		System.out.println("Distancia mas larga de las ultimas rutas: "+distanciamax);
		System.out.println("Ciudad de la ruta mas larga: "+ciudadfinal);
		

	}

}
