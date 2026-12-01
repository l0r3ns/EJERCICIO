package ejercicio5;
/*
 * Lorenzo Martínez Abelleira
 * 10/11/2026
 * Calcular brecha salarial hombre mujer
 */
import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        final int lim=2;
        System.out.print("Introduce el número de personas: ");
        int n = teclado.nextInt();


        int[][] matriz = new int[n][lim];

        for (int i = 0; i < n; i++) {
            System.out.println("Persona " + (i + 1) + ":");
            
   
            int genero;
            do {
                System.out.print("  Género (0 para varón, 1 para mujer): ");
                genero = teclado.nextInt();
                if (genero != 0 && genero != 1) {
                    System.out.println("  Valor inválido.");
                }
            } while (genero != 0 && genero != 1);

            System.out.print("  Sueldo: ");
            int sueldo = teclado.nextInt();

            matriz[i][0] = genero;
            matriz[i][1] = sueldo;
        }

      
        double sumaHombres = 0;
        int contadorHombres = 0;
        double sumaMujeres = 0;
        int contadorMujeres = 0;

        for (int i = 0; i < n; i++) {
            if (matriz[i][0] == 0) {
                sumaHombres += matriz[i][1];
                contadorHombres++;
            } else {
                sumaMujeres += matriz[i][1];
                contadorMujeres++;
            }
        }

       
        
        if (contadorHombres > 0) {
            double mediaHombres = sumaHombres / contadorHombres;
            System.out.println("Sueldo medio de varones: "+mediaHombres+" , el total de hombres es: "+contadorHombres);
        } else {
            System.out.println("No hay registros de varones.");
        }

        if (contadorMujeres > 0) {
            double mediaMujeres = sumaMujeres / contadorMujeres;
            System.out.println("Sueldo medio de mujeres: "+mediaMujeres+" , el total de mujeres es: "+contadorMujeres);
        } else {
            System.out.println("No hay registros de mujeres.");
        }

    
    }
}
