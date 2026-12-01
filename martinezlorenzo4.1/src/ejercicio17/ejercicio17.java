package ejercicio17;
/*
 * Lorenzo Martínez Abelleira
 * 19/11/2026
 * Culcular si el numerp es primo, 0 para salir 
 */
import java.util.Scanner;

public class ejercicio17 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int num=0;
		boolean primo;
		do {
			System.out.println("Escribe un numero para comprobar si es primo");
			num=teclado.nextInt();
			primo=esPrimo(num);
			if(primo==true && num!=0) {
				System.out.println("El numero es primo");
			}else if(num!=0){
				System.out.println("El numero no es primo");
			}
		}while(num!=0);
		

	}
	public static boolean esPrimo(int a) {
		boolean primo=true;
		for(int i=2;i<a;i++) {
			if(a%i==0) {
				primo=false;
			}
			
		}
		
		return primo;
	}

}
