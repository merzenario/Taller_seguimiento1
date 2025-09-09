import java.util.Scanner;

public class MatrizListaDiagonal {

    static class Nodo {
        int valor;
        Nodo sig;

        Nodo(int v) {
            this.valor = v;
        }
    }

    static class ListaSimple {
        private Nodo cabeza, cola;
        private int tam;

        public void addLast(int v) {
            Nodo n = new Nodo(v);
            if (cabeza == null) {
                cabeza = cola = n;
            } else {
                cola.sig = n;
                cola = n;
            }
            tam++;
        }

        // verifica tamaño
        public int size() {
            return tam;
        }

        public void mostrar() {
            if (cabeza == null) {
                System.out.println("(lista vacía)");
                return;
            }
            Nodo aux = cabeza;
            System.out.print("[");
            while (aux != null) {
                System.out.print(aux.valor);
                aux = aux.sig;
                if (aux != null)
                    System.out.print(" -> ");
            }
            System.out.println("]");
        }
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int[][] matriz = new int[3][3];

            System.out.println("Ingrese 9 enteros para la matriz 3x3:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print("mat[" + i + "][" + j + "]: ");
                    matriz[i][j] = Integer.parseInt(sc.nextLine().trim());
                }
            }

            System.out.println("\nMatriz 3x3:");
            for (int i = 0; i < 3; i++) {
                System.out.printf("%4d %4d %4d%n", matriz[i][0], matriz[i][1], matriz[i][2]);
            }

            ListaSimple lista = new ListaSimple();
            for (int i = 0; i < 3; i++) {
                lista.addLast(matriz[i][i]);
            }

            System.out.println("\nDiagonal principal en lista simplemente enlazada:");
            lista.mostrar();
            System.out.println("Tamaño de la lista: " + lista.size());
        } catch (NumberFormatException e) {
            e.printStackTrace(); // imprime detalles del error
        }
    }
}
