import java.util.Objects;

// Lista simple – eliminar: Implementa un método para eliminar un nodo con un 
//valor específico
public class ListaSimpleEliminar {

    // <T> para que una lista pueda almacenar cualquier tipo de dato
    static class Nodo<T> {
        T valor;
        Nodo<T> sig;
        Nodo(T v) { this.valor = v; }
    }

    static class ListaSimple<T> {
        private Nodo<T> cabeza;
        private Nodo<T> cola;
        private int tam;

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

        // Mostrar contenido
        public void mostrar() {
            Nodo<T> a = cabeza;
            System.out.print("[");
            while (a != null) {
                System.out.print(a.valor);
                a = a.sig;
                if (a != null) System.out.print(" -> ");
            }
            System.out.println("]");
        }

        // verifica tamaño
        public int size() { return tam; }
    
        public boolean eliminar(T valor) {
            if (cabeza == null) return false;

            // Caso especial eliminar cabeza
            if (Objects.equals(cabeza.valor, valor)) {
                cabeza = cabeza.sig;
                if (cabeza == null) cola = null;
                tam--;
                return true;
            }

            // Buscar el nodo a eliminar
            Nodo<T> ant = cabeza;
            while (ant.sig != null && !Objects.equals(ant.sig.valor, valor)) {
                ant = ant.sig;
            }

            if (ant.sig == null) return false;

            if (ant.sig == cola) cola = ant;
            ant.sig = ant.sig.sig;
            tam--;
            return true;
        }

        public int eliminarTodos(T valor) {
            int borrados = 0;

            // Elimina nodos al inicio que coincidan
            while (cabeza != null && Objects.equals(cabeza.valor, valor)) {
                cabeza = cabeza.sig;
                borrados++;
                tam--;
            }
            if (cabeza == null) {
                cola = null;
                return borrados;
            }

            //  Elimina nodos en el resto de la lista
            Nodo<T> ant = cabeza;
            Nodo<T> act = cabeza.sig;
            while (act != null) {
                if (Objects.equals(act.valor, valor)) {
                    ant.sig = act.sig;
                    if (act == cola) cola = ant;
                    borrados++;
                    tam--;
                    act = ant.sig;
                } else {
                    ant = act;
                    act = act.sig;
                }
            }
            return borrados;
        }
    }

    public static void main(String[] args) {
        ListaSimple<Integer> lista = new ListaSimple<>();
        lista.addLast(5);
        lista.addLast(1);
        lista.addLast(3);
        lista.addLast(1);
        lista.addLast(9);

        System.out.print("Inicial: ");
        lista.mostrar(); // imprime [5 -> 1 -> 3 -> 1 -> 9]

        System.out.println("Eliminar primera ocurrencia de 1: " + lista.eliminar(1));
        lista.mostrar(); // imprime [5 -> 3 -> 1 -> 9]

        System.out.println("Eliminar todas las ocurrencias de 1: " + lista.eliminarTodos(1));
        lista.mostrar(); // imprime [5 -> 3 -> 9]

        System.out.println("Tamaño final: " + lista.size());
    }
}

