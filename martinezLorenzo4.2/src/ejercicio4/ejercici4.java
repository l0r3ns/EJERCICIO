package ejercicio4;

import java.util.Scanner;

public class ejercici4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Cuantos años tienes?");
		int edad=teclado.nextInt();
		System.out.println("Cual es tu nota");
		double nota= teclado.nextDouble();
		System.out.println("Cual es tu renta");
		int renta = teclado.nextInt();
		teclado.nextLine();
		System.out.println("Tiene el nivel de idioma?");
		String nivel =teclado.nextLine();
		boolean idioma;
		if(nivel.equalsIgnoreCase("si")) {
			idioma=true;
		}else {
			idioma=false;
		}
		String beca=accesoBecaUsa(edad, nota, renta, idioma);
		System.out.println(beca);

	}
	public static String accesoBecaUsa(int edad, double nota, int renta, boolean idioma) {
		String estado;
		if(!idioma) {
			estado="No apto";
			return estado;
		}else if(edad>30) {
			estado="No apto";
			return estado;
		}
		if(nota>9) {
			estado="Apto";
			return estado;
		}else if(nota<5) {
			estado="No apto";
			return estado;
		} 
		if(nota>5 && nota<9 && renta<20000) {
			estado="Apto";
			return estado;
		}else {
			estado="No apto";
			return estado;
		}
		
		
	}

}
