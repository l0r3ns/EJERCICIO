package Ejercicio1;
import java.util.Scanner;

public class Ejercicio1 {
	public static void main(String[] args) {
        // Creamos el Scanner para poder leer los datos
        Scanner teclado = new Scanner(System.in);

        // Creamos todas las variables
        String nombre;
        String apellidos;
        String fechaNacimiento;
        double salarioBruto;
        int longevidadEmpresa;

        // Leemos los datos que nos proporciona el usuario
        System.out.println("Introduce el nombre: ");
        nombre = teclado.nextLine();

        System.out.println("Introduce los apellidos: ");
        apellidos = teclado.nextLine();

        System.out.println("Introduce la fecha de nacimiento: ");
        fechaNacimiento = teclado.nextLine();

        System.out.println("Introduce tu salario: ");
        salarioBruto = teclado.nextDouble();
        teclado.nextLine();
        System.out.println("Introduce los años que llevas en la empresa: ");
        longevidadEmpresa = teclado.nextInt();
        teclado.nextLine();
       
        double salarioNeto = salarioBruto-(salarioBruto*0.15);
        
        double aumento = longevidadEmpresa * 0.02;
        double salarioFinal = salarioNeto +salarioNeto*aumento;
        System.out.println("Estimad@ "+nombre + apellidos);
        System.out.println(", su salario bruto es "+salarioBruto);
        System.out.println(", teniendo en cuenta un IRPF del 15% su salario neto es"+salarioNeto);
        System.out.println("Debido a sus "+longevidadEmpresa+" años trabajando en la empresa su salario se incrementará en un 2% por cada año");
        System.out.println("El aumento es de"+aumento+" y su salario total es "+salarioFinal);
        
}
}