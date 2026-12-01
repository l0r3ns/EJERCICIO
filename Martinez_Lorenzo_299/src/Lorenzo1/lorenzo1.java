package Lorenzo1;

import java.util.Scanner;

/*
 * Lorenzo Martínez Abelleira
 * 26/11/2026
 * Calculo de salarios
 */
public class lorenzo1 {

	public static void main(String[] args) {
		final int LIMITE=12;
		Scanner teclado = new Scanner(System.in);
		String nombre;
		int horas;
		boolean interruptor=false;
		double sueldo;
		double preciof=0;
		int horasf=0;
		int contador=0;
		//creamos bulce hasta que ponga fin o analizar 12
		do{
			System.out.println("Cual es tu nombre, escribe fin para salir");
			nombre=teclado.nextLine();
			if(!nombre.equalsIgnoreCase("fin")) {
				//comprobamos los limites de las horas
				do {
					System.out.println("Cuantas horas has trabajado");
					horas=teclado.nextInt();
					teclado.nextLine();
					if(horas>=1 && horas<=10) {
						interruptor=true;
					}else {
						System.out.println("Sistema de horas no valido, intenta de nuevo");
					}
				}while(interruptor==false);
				double precio=0;
				//Creamos bucle para saber el salario diario
				for(int j=0;j<horas;j++) {
					if(j<6) {
						precio+=20.33;
					}else if(j<9) {
						precio+=25.66;
					}else if(j<=10) {
						precio+=30;
					}
			
				}
				//sumamos los datos para mostrar el total al final 
				preciof+=precio;
				horasf+=horas;
				contador++;
				//Mostramos los datos de la persona
				System.out.printf("El salario diario de %s es de %.2f correspondientes a %d horas",nombre,precio,horas);
				System.out.println();
			}
		}while(contador<LIMITE && !nombre.equalsIgnoreCase("fin"));
		//Mostramos el total de horas el precios
		System.out.printf("Se han procesado %d horas con un importe total de %.2f",horasf,preciof);
	
	}
	


}
