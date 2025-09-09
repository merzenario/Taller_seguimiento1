// Lista doble – inserción al final: Implementa una lista doblemente enlazada que 
// permita insertar nodos al final y recorrerla de inicio a fin.
public class ListaDobleInsercion {

    // <T> para que una lista pueda almacenar cualquier tipo de dato
    static class Nodo<T> {
        T valor;
        Nodo<T> sig;

        Nodo(T v) {
            this.valor = v;
        }
    }

    static class ListaDoble<T> implements Iterable<T> {
        private Nodo<T> cabeza; // first
        private Nodo<T> cola; // last
        private int tam;

        // agg al final
        public void addLast(T v) {
            Nodo<T> n = new Nodo<>(v);
            if (cabeza == null) {
                cabeza = cola = n;
            } else {
                cola.sig = n;
                cola = n;
            }
            tam++;
        }

        // Recorre de inicio a fin e imprime
        public void recorrerInicioFin() {
            if (cabeza == null) {
                System.out.println("(lista vacía)");
                return;
            }
            Nodo<T> a = cabeza;
            System.out.print("[");
            while (a != null) {
                System.out.print(a.valor);
                a = a.sig;
                if (a != null)
                    System.out.print(" <-> ");
            }
            System.out.println("]");
        }

        public int size() {
            return tam;
        }

        // Implementa el método iterator() para permitir foreach
        @Override
        public java.util.Iterator<T> iterator() {
            return new java.util.Iterator<>() {
                Nodo<T> it = cabeza;

                @Override
                public boolean hasNext() {
                    return it != null;
                }

                @Override
                public T next() {
                    T v = it.valor;
                    it = it.sig;
                    return v;
                }
            };
        }
    }

    public static void main(String[] args) {
        ListaDoble<Integer> lista = new ListaDoble<>();
        lista.addLast(10);
        lista.addLast(20);
        lista.addLast(30);
        lista.addLast(40);

        System.out.println("Tamaño: " + lista.size()); // 4
        System.out.println("Recorrido inicio -> fin:");
        lista.recorrerInicioFin(); // [10 <-> 20 <-> 30 <-> 40]


    }
}
