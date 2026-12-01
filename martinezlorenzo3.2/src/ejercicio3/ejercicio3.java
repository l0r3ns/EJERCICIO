package ejercicio3;
/*
 * Lorenzo Martínez Abelleira 
 * 10/11/2026
 * Matriz j k y contar mayor menor e igual que 0
 */
import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escribe el valor de q para la matriz");
		int q= teclado.nextInt();
		System.out.println("Escribe el valor de j para la matriz");
		int j= teclado.nextInt();
        int[][] num = new int[q][j];
        int cont0=0,contmayor=0,contmenor=0;
        for (int i = 0; i < j; i++) {
            for (int k = 0; k < q; k++) {
            	System.out.println("Escribe el valor para la matriz");
            	num[i][k]=teclado.nextInt();      
            }
        }
        for (int i = 0; i < j; i++) {
            for (int k = 0; k < q; k++) {
                if(num[i][k]<0) {
                	contmenor++;
                }else if(num[i][k]>0) {
                	contmayor++;
                }else if(num[i][k]==0) {
                	cont0++;
                }     
            }
        }
        
        System.out.println("Hay "+contmenor+" numeros menores que 0, "+contmayor+" mayores que 0 y "+cont0+" iguales que 0");

        

	}
}
