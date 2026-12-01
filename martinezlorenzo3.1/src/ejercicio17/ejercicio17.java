package ejercicio17;

import java.util.Scanner;

public class ejercicio17 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int limite=10;
		int num[];
		num= new int[limite];
		int num2[];
		num2= new int[limite];
		
		for(int i=0;i<20;i++) {
			if(i<10) {
				System.out.println("Escribe un numero");
				num[i]=teclado.nextInt();
			}else {
				System.out.println("Escribe un numero");
				num2[i-10]=teclado.nextInt();
			}
		}
		
		for(int i=0;i<10;i++) {
			if(num[i]==num2[i]) {
				System.out.println("Los numeros "+num[i]+" y "+num2[i]+" son iguales");
			}else {
				System.out.println("Los numeros "+num[i]+" y "+num2[i]+" no son iguales");
			}
		}
		
		
	}

}
