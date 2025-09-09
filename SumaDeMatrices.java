
import java.util.Scanner;

// Suma de matrices: Pide al usuario dos matrices 2x2 y muéstralas sumadas
public class SumaDeMatrices {
    public static void main(String[] args) {
        // try con recursos para cerrar el scanner automaticamente
        try (Scanner sc = new Scanner(System.in)) {
            int[][] A = new int[2][2];
            int[][] B = new int[2][2];
            int[][] C = new int[2][2];

            // Llenar la matriz A
            System.out.print("Ingresar numeros de la matriz A: ");
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print("Matriz A [" + i + "][" + j + "]: ");
                    A[i][j] = sc.nextInt();
                }
            }

            // Llenar la matriz B
            System.out.print("Ingresar numeros de la matriz B: ");
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print("Matriz B [" + i + "][" + j + "]: ");
                    B[i][j] = sc.nextInt();
                }
            }

            // Sumar las matrices A y B, y almacenar el resultado en C
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    C[i][j] = A[i][j] + B[i][j];
                    // imprimir el resultado de la suma
                    System.out.print(C[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
