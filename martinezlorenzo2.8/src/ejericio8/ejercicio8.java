package ejericio8;

import java.util.Scanner;

/*
 * contar numeros negativos y positivos hasta que ponga 0
 */
public class ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int positivos=0;
		int negativos=0;
		int num;
		
		do{
			System.out.println("escribe un numero (0 para salir)");
			num=teclado.nextInt();
			
			if(num<0) {
				negativos++;
			
			}else if(num>0) {
				positivos++;
			}
		
		}while(num !=0);
		
		if(negativos>0) {
			System.out.println("El programa ha detectado un numero negativo");
		}
		System.out.println("Hay "+positivos+" numeros positivos");	
		System.out.println("Hay "+negativos+" numeros negativos");		

	}

}
