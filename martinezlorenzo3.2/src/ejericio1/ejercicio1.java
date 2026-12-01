package ejericio1;
/*
 * Lorenzo Marinez Abelleira
 * 09/11/2026
 * Matriz del 1 al 25
 */
public class ejercicio1 {

    public static void main(String[] args) {
        final int lim = 5;
        int[][] num = new int[lim][lim];
        int cont=1;
        for (int i = 0; i < lim; i++) {
            for (int j = 0; j < lim; j++) {
                num[i][j]=cont++ ;
                
                System.out.print(num[i][j] + " ");
            }
            
            System.out.println();
        }
    }
}