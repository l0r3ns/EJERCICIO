package ejercicio2;
/*
 * Lorenzo Martínez Abelleira 
 * 10/11/2026
 * mostrar tablas de multiplicar
 */
public class ejercicio2 {

	public static void main(String[] args) {
		final int lim = 10;
        int[][] num = new int[lim][lim];
        int cont=1;
        for (int i = 0; i < lim; i++) {
            for (int j = 0; j < lim; j++) {
                num[i][j]=(j+1)*(i+1);
                
                System.out.print(num[i][j] + " ");
            }
            
            System.out.println();
        }

	}

}
