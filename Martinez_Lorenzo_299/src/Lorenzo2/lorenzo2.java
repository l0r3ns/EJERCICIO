package Lorenzo2;
/*
 * Lorenzo Martínez Abelleira
 * 26/11/2026
 * Calculo de temperaturas
 */
public class lorenzo2 {

	public static void main(String[] args) {
		double temperaturas[]= {25.55, 0.68, 25.47, 14.35, 8.15, 8.74, 4.58, 16.12, 30.98, 16.13, 23.28, 16.99, 7.84, 27.53, -3.64, 29.53, 6.04, 11.08, 12.27, 19.28, 27.43, 21.63, 30.19, 26.8, 20.65, 2.88, 9.56, 4.59, 2.24, 4.2, 25.25};
		//llamamos a todas las funciones
		double minima = mintemp(temperaturas);
		double media = tempmedia(temperaturas);
		double terctemp = tercero(temperaturas);
		//Mostramos los datos por pantalla
		System.out.println("La temperatura minima es: "+minima);
		System.out.println("La media de las temperaturas es: "+media);
		if(terctemp==0) {
			System.out.println("NO hay una tercera temperatura por debajo de la media");
		}else {
			System.out.println("La tercera temperatura por debajo de la media es: "+terctemp);
		}
		
	}

	public static double mintemp(double array[]) {
		//Calculamos el minimo de las temperaturas
		double min=array[0];
		int diamin;
		for(int i = 0;i<array.length;i++) {
			if(min>array[i]) {
				min=array[i];
				diamin=i;
			}
		}
		
		return min;
	}
	
	public static double tempmedia(double array[]) {
		//Calculamos la media de las temperaturas
		double suma=0;
		for(int i = 0;i<array.length;i++) {
			if(i%2==0) {
				suma+=array[i];
			}
		}
		double media=suma/array.length;
		return media;
	}
	
	public static double tercero(double array[]) {
		//Calculamos la tercera temperatura por debajo de la media
		int contador=0;
		int contadorf=0;
		double tercero=0;
		double media= tempmedia(array);
		do {
			if(array[contadorf]<media) {
				contador++;
				if(contador==3) {
					tercero=array[contadorf];
				}
				
			}
			contadorf++;
		}while(contador<3 && contadorf<array.length);
		return tercero;
	}
	
}
