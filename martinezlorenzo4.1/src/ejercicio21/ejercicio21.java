package ejercicio21;
/*
 * Lorenzo Martínez Abelleira 
 * 19/11/2026
 * Menu con opciones circulo
 */
import java.util.Scanner;

public class ejercicio21 {

	public static void main(String[] args) {
		int eleccion=0;
		do {
			
			eleccion=menu();
			switch(eleccion) {
			case 1:
				double radio=pideRadio();
				double circ=circunferencia(radio);
				System.out.println("La circuncerencia mide: "+circ);
				break;
			case 2:
				double radio2=pideRadio();
				double area=area(radio2);
				System.out.println("El area del circulo: "+area);
				break;
			case 3:
				double radio3=pideRadio();
				double vol=volumen(radio3);
				System.out.println("El volumen de la esfera es: "+vol);
				break;
			case 4:
				double radio4=pideRadio();
				double circ1=circunferencia(radio4);
				double area1=area(radio4);
				double vol1=volumen(radio4);
				System.out.println("La circuncerencia mide: "+circ1);
				System.out.println("El area del circulo: "+area1);
				System.out.println("El volumen de la esfera es: "+vol1);
				break;
			case 0:
				System.out.println();
				break;
			default:
				System.out.println("Caso Invalido");
			}
		}while(eleccion!=0);

	}
	public static int menu() {
		Scanner teclado = new Scanner(System.in);
		System.out.println("MENU: ");
		System.out.println("Pulse 1 para Cirunferencia");
		System.out.println("Pulse 2 para Area");
		System.out.println("Pulse 3 para Volumen");
		System.out.println("Pulse 4 para todas");
		System.out.println("Pulse 0 para salir");
		int eleccion = teclado.nextInt();
		return eleccion;
	}
	
	public static double pideRadio() {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Cual es el radio??");
		double radio = teclado.nextDouble();
		return radio;
	}
	
	public static double circunferencia(double r) {
		double circ = 2*r*Math.PI; 
		return circ;
	}
	
	public static double area(double r) {
		double ar=Math.PI*Math.pow(r, 2);
		return ar;
	}

	public static double volumen(double r) {
		double vol=(4/3)*Math.PI*Math.pow(r, 3);
		return vol;
	}
}
