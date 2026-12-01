package ejercicio4;
/*
 * Lorenzo Martínez Abelleira
 * Media, minimo y maximo de notas 6 alumnos
 * 10/11/2026
 */
import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		final int Alumnos = 4;
        final int Asignaturas = 5;
        int[][] num = new int[Alumnos][Asignaturas];
        String[] nombreAlumnos = {"Alumno1", "Alumno2", "Alumno3", "Alumno4"};
        
        

  
        for (int i = 0; i < Alumnos; i++) {
            System.out.println("Introduce las notas para " + nombreAlumnos[i] + ":");
            for (int j = 0; j < Asignaturas; j++) {
                System.out.print("  Asignatura " + (j + 1) + ": ");
                num[i][j] = teclado.nextInt();
            }
        }


        for (int i = 0; i < Alumnos; i++) {
            int minima = num[i][0];
            int maxima = num[i][0];
            int suma = 0;

            for (int j = 0; j < Asignaturas; j++) {
                suma += num[i][j];
                
                if (num[i][j] < minima) {
                    minima = num[i][j];
                }
                if (num[i][j] > maxima) {
                    maxima = num[i][j];
                }
            }

          
            double media = (double) suma / Asignaturas;

            System.out.println(nombreAlumnos[i] + ":");
            System.out.println("La Nota Mínima es : " + minima);
            System.out.println("La nota Máxima es: " + maxima);
            System.out.println("La nota media es: "+media);
        }
	}

}
