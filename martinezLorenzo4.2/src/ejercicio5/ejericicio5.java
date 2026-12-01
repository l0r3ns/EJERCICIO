package ejercicio5;

import java.util.Scanner;

public class ejericicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Cual es tu nombre");
		String nombre=teclado.nextLine();
		System.out.println("Cual es tu dorsal");
		int dorsal=teclado.nextInt();
		
		String posicion=posicion(dorsal);
		
		System.out.println(nombre+", con dorsal "+dorsal+" juega como "+posicion);

	}
	public static String posicion(int dorsal) {
		String pos;
		if(dorsal==1) {
			pos = "portero";
		}else if(dorsal>1 && dorsal<6) {
			pos="defensa";
		}else if (dorsal>5 && dorsal<9) {
			pos="centrocampista";
		}else if(dorsal>8 && dorsal<12) {
			pos="delantero";
		}else if(dorsal>11 && dorsal<17) {
			pos="suplente";
		}else {
			pos= "dorsal no valido";
		}
		

		return pos;
	}
}
