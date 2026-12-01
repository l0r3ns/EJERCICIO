package ejericio6;

import java.util.Scanner;

public class ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Cual es el salario del jefe");
		int SalarioJefe = teclado.nextInt();
		System.out.println("Cual es el salario del encargado");
		int SalarioEncargado = teclado.nextInt();
		System.out.println("Cual es el salario de un oficinista");
		int SalarioOficinistas = teclado.nextInt();
		System.out.println("Cuantos oficinistas hay");
		int numeroOficinistas = teclado.nextInt();
		teclado.nextLine();
		System.out.println("Se han terminado los proyectos (cualquier respuesta diferente a si se contara como un no)");
		String respuesta=teclado.nextLine();
		boolean proyectosTerminados;
		if(respuesta.equalsIgnoreCase("Si")) {
			proyectosTerminados=true;
		}else {
			proyectosTerminados=false;
		}
		System.out.println("Cual es el presupuesto de una empresa");
		int presupuestoEmpresa=teclado.nextInt();
		
		boolean pasa= auditoriaEmpresa( SalarioJefe, SalarioEncargado, SalarioOficinistas, numeroOficinistas, proyectosTerminados, presupuestoEmpresa);
	}

	public static boolean auditoriaEmpresa( int SalarioJefe, int SalarioEncargado, int SalarioOficinistas,int numeroOficinistas, boolean proyectosTerminados, int presupuestoEmpresa) {
		if(!proyectosTerminados) {
			System.out.println(" No ha pasado la auditoría ya que no ha terminado los proyectos acordados");
			return false;
		}
		int sueldosf=SalarioJefe+SalarioEncargado+(SalarioOficinistas*numeroOficinistas);
		if(sueldosf>20000) {
			System.out.println("No ha pasado la auditoría ya que el gasto en personal es de "+sueldosf+" y excede el limite mensual de 20.000 euros");
			return false;
		}
		if(presupuestoEmpresa>100000) {
			System.out.println("No ha pasado la auditoría ya que el presupuesto asignado de "+presupuestoEmpresa+" excede el limite establecido de 100.000 euros");
			return false;
		}
		System.out.println("Enhorabuena!! Ha pasado la auditoría, nos vemos el año que viene");
		return true;
		
		    
	}
}
