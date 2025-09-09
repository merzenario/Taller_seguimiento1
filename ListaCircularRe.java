// Lista circular – recorrido: Crea una lista circular con 4 nombres de 
// compañeros y recórrela dos veces mostrando cada nodo
public class ListaCircularRe {

    static class Nodo {
        String nombre;
        Nodo sig;

        Nodo(String nombre) {
            this.nombre = nombre;
        }
    }

    static class ListaCircular {
        private Nodo cabeza;
        private Nodo cola;
        private int tam;

        // Agrega al final
        public void addLast(String nombre) {
            Nodo n = new Nodo(nombre);
            if (cabeza == null) {
                cabeza = cola = n;
                n.sig = n;
            } else {
                n.sig = cabeza;
                cola.sig = n;
                cola = n;
            }
            tam++;
        }

        // Recorre la lista dando x cantidad de vueltas
        public void recorrerVueltas(int vueltas) {
            if (cabeza == null) {
                System.out.println("(lista vacía)");
                return;
            }
            Nodo act = cabeza;
            int total = tam * vueltas;
            for (int i = 0; i < total; i++) {
                System.out.println("Paso " + (i + 1) + ": " + act.nombre);
                act = act.sig;
            }
        }

        public int size() {
            return tam;
        }
    }

    public static void main(String[] args) {
        ListaCircular lista = new ListaCircular();
        lista.addLast("Ana");
        lista.addLast("Luis");
        lista.addLast("Marta");
        lista.addLast("Sergio");

        System.out.println("Tamaño: " + lista.size()); // 4
        System.out.println("Recorrido de DOS vueltas:");
        lista.recorrerVueltas(2); // muestra 8 nombres
    }
}
