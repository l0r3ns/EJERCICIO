package martinez;
/*
 * Lorenzo Martínez Abelleira
 * 29/10/2026
 * Contador de numeros desde 1 hasta 49
 */
import java.util.Scanner;

public class lorenzo2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int numero=0;
		int contador = 0;
		boolean interruptor=false;
		int decena1=0, decena2=0, decena3=0, decena4=0,decena5=0;
		int sumdecena1=0, sumdecena2=0, sumdecena3=0, sumdecena4=0,sumdecena5=0;
		do {
			while(interruptor== false) {
				System.out.println("Escibre un numero entre 1 y 49");
				numero=teclado.nextInt();
				if(numero<50) {
					interruptor=true;
				}else {
					System.out.println("El numero no esta dentro del parametro");
				}
			}
			interruptor=false;
			
			if(numero<0 && numero>10) {
				decena1++;
				 sumdecena1+=numero;
			}else if(numero<10 && numero>20) {
				decena2++;
				 sumdecena2+=numero;
			}else if(numero<20 && numero>30) {
				decena3++;
				 sumdecena3+=numero;
			}else if(numero<30 && numero>40) {
				decena4++;
				 sumdecena4+=numero;
			}else if(numero<40 && numero>50) {
				decena5++;
				 sumdecena5+=numero;
			}
			
			contador++;
		}while(numero!=0 || contador<25);
		
		double mediadecena1=(double)sumdecena1/decena1;
		double mediadecena2=(double)sumdecena2/decena2;
		double mediadecena3=(double)sumdecena3/decena3;
		double mediadecena4=(double)sumdecena4/decena4;
		double mediadecena5=(double)sumdecena5/decena5;
		
		System.out.println("Hay "+decena1+" numeros en la primera decena, su media es de: "+mediadecena1);
		System.out.println("Hay "+decena2+" numeros en la segunda decena, su media es de: "+mediadecena2);
		System.out.println("Hay "+decena3+" numeros en la tercera decena, su media es de: "+mediadecena3);
		System.out.println("Hay "+decena4+" numeros en la cuarta decena, su media es de: "+mediadecena4);
		System.out.println("Hay "+decena5+" numeros en la quinta decena, su media es de: "+mediadecena5);
	}

}
