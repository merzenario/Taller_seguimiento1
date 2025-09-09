import java.util.Scanner;

// Transpuesta: Dada una matriz 3x2, genera su matriz transpuesta (2x3)
public class Transpuesta {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            final int f1 = 3;
            final int c1 = 2;

            int[][] n = new int[f1][c1];

            // Llenar y leer la matriz1
            System.out.println("Ingrese los elementos de la matriz 1 (3x2): ");
            for (int i = 0; i < f1; i++) {
                for (int j = 0; j < c1; j++) {
                    System.out.print("Elemento [" + i + "][" + j + "]: ");
                    n[i][j] = sc.nextInt();
                    while (!sc.hasNextInt()) {
                        System.out.print("Por favor ingrese un elemento valido: ");
                        sc.next();
                    }

                }
            }

            // crear la matriz transpuesta
            int[][] T = new int[c1][f1];
            for (int i = 0; i < f1; i++) {
                for (int j = 0; j < c1; j++) {
                    T[j][i] = n[i][j];
                }
            }

            // Mostrar la matriz1
            System.out.println("Matriz 1 (3x2): ");
            imprimirMatriz(n);

            // Mostrar la matriz transpuesta
            System.out.println("Matriz Transpuesta (2x3): ");
            imprimirMatriz(T);
        }
    }

    // Metodo para imprimir matrices
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                System.out.print(matriz1[j] + " ");
            }
            System.out.println();
        }
    }

}
