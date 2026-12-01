package ejercicio13;

import java.util.Scanner;

public class ejercicio13 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Escribe un numero que quieres que adivine (entre 1 y 100):");
        int objetivo = teclado.nextInt();
        boolean acierto = false;
        
        int min = 1;
        int max = 100;

        while (acierto == false) {
            
            int numero = (int) (Math.random() * (max - min + 1)) + min;
            System.out.println("¿Es este numero?: " + numero);

            if (objetivo == numero) {
                acierto = true;
            } else if (objetivo > numero) {
                System.out.println("Buscando un numero mas grande");
                min = numero + 1; 
            } else {
                System.out.println("Buscando un numero mas pequeño");
                max = numero - 1; 
            }
        }
        
        System.out.println("He encontrado el numero");
        
    }
}