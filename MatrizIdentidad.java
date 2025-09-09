//Matriz identidad: Crea una matriz 4x4 y rellénala con una matriz identidad (1 en 
//la diagonal y 0 en las demás posiciones)
public class MatrizIdentidad {
    public static void main(String[] args) {
        // tamaño de la matriz
        int n = 4;
        int[][] matriz = new int[n][n];

        // llenar la matriz identidad
        for (int i = 0; i < n; i++) {
            matriz[i][i] = 1;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
