package Ejercicio4;

import java.util.Scanner;

/* 
 * Programa que recibe un número double y le aplica 
 * las funciones Math.ceil, Math.floor y Math.round, 
 * imprimiendo los resultados y explicando la lógica de cada uno.
 */
public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce un número decimal (tipo double): ");
        double numero = scanner.nextDouble();

        // Aplicación de funciones de Math
        double valorCeil = Math.ceil(numero);
        double valorFloor = Math.floor(numero);
        long valorRound = Math.round(numero);

        // Visualización de resultados explicados
        System.out.println("\n--- RESULTADOS Y EXPLICACIÓN ---");
        System.out.println("Número introducido: " + numero);
        
        System.out.println("Math.ceil(" + numero + ") = " + valorCeil);
        System.out.println("-> Explicación: Redondea siempre hacia arriba al entero más cercano o igual.");

        System.out.println("Math.floor(" + numero + ") = " + valorFloor);
        System.out.println("-> Explicación: Redondea siempre hacia abajo al entero más cercano o igual.");

        System.out.println("Math.round(" + numero + ") = " + valorRound);
        System.out.println("-> Explicación: Redondea al entero más próximo (si el decimal es >= .5 redondea hacia arriba, si no, hacia abajo).");

        scanner.close();
        // Liberar recursos
    }
}