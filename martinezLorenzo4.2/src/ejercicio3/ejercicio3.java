package ejercicio3;

import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe el mes en numero");
		int mes = teclado.nextInt();
		String dia=indicamesDias(mes);
		System.out.println(dia);
	}
	
	public static String indicamesDias(int mes) {
		String dias;
		switch (mes) {
		
		case 1:
			dias="Enero, 31 dias";
			break;
		case 2:
			dias="Febrero, 28 dias";
			break;
		case 3:
			dias="Marzo, 31 dias";
			break;
		case 4:
			dias="Abril, 30 dias";
			break;
		case 5:
			dias="Mayo, 31 dias";
			break;
		case 6:
			dias="Junio, 30 dias";
			break;
		case 7:
			dias="Julio, 31 dias";
			break;
		case 8:
			dias="Agosto, 31 dias";
			break;
		case 9:
			dias="Septiembre, 30 dias";
			break;
		case 10:
			dias="Octubre, 31 dias";
			break;
		case 11:
			dias="Noviembre, 30 dias";
			break;
		case 12:
			dias="Diciembre, 31 dias";
			break;
		default:
			dias="Mes incorrecto";
			break;
		}
		
		return dias;
	}

}
