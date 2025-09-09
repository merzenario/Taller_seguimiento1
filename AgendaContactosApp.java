import java.util.Scanner;

// Agenda de contactos (Lista doble): Implementa una lista doblemente 
// enlazada para gestionar contactos (nombre, teléfono, correo). Debe permitir:
// Agregar contacto
// Buscar contacto
// Eliminar contacto
// Mostrar todos los contactos

public class AgendaContactosApp {

    static class Contacto {
        private final String nombre;
        private final String telefono;
        private final String correo;

        public Contacto(String nombre, String telefono, String correo) {
            this.nombre = nombre;
            this.telefono = telefono;
            this.correo = correo;
        }

        public String getNombre() {
            return nombre;
        }

        public String getTelefono() {
            return telefono;
        }

        public String getCorreo() {
            return correo;
        }

        // sobrescribiendo el método toString()
        @Override
        public String toString() {
            return String.format("%-20s | %-12s | %-30s", nombre, telefono, correo);
        }
    }

    static class ListaDobleContactos {
        private static class Nodo {
            Contacto data;
            Nodo prev, next;

            Nodo(Contacto c) {
                this.data = c;
            }
        }

        private Nodo head, tail;
        private int size;

        // Agregar al final
        public void agregar(Contacto c) {
            Nodo n = new Nodo(c);
            if (head == null) {
                head = tail = n;
            } else {
                tail.next = n;
                n.prev = tail;
                tail = n;
            }
            size++;
        }

        public Contacto buscarPorNombre(String nombre) {
            for (Nodo cur = head; cur != null; cur = cur.next) {
                if (cur.data.getNombre().equalsIgnoreCase(nombre)) {
                    return cur.data;
                }
            }
            return null;
        }

        public boolean eliminarPorNombre(String nombre) {
            for (Nodo cur = head; cur != null; cur = cur.next) {
                if (cur.data.getNombre().equalsIgnoreCase(nombre)) {
                    // Reconectar vecinos
                    if (cur.prev != null)
                        cur.prev.next = cur.next;
                    else
                        head = cur.next;
                    if (cur.next != null)
                        cur.next.prev = cur.prev;
                    else
                        tail = cur.prev;
                    size--;
                    return true;
                }
            }
            return false;
        }

        public int size() {
            return size;
        }

        // Mostrar todos en orden
        public void mostrarTodos() {
            if (head == null) {
                System.out.println("(Agenda vacía)");
                return;
            }
            System.out.println("=".repeat(70));
            System.out.printf("%-20s | %-12s | %-30s%n", "NOMBRE", "TELEFONO", "CORREO");
            System.out.println("-".repeat(70));
            for (Nodo cur = head; cur != null; cur = cur.next) {
                System.out.println(cur.data);
            }
            System.out.println("=".repeat(70));
            System.out.println("Total contactos: " + size);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ListaDobleContactos agenda = new ListaDobleContactos();
            int opcion;

            do {
                System.out.println("\n----- AGENDA DE CONTACTOS😎 -----");
                System.out.println("1) Agregar contacto 👤");
                System.out.println("2) Buscar contacto por nombre 🔍");
                System.out.println("3) Eliminar contacto por nombre ❌");
                System.out.println("4) Mostrar lista de contactos 📋");
                System.out.println("5) Salir");
                System.out.print("Elige una opción: ");

                while (!sc.hasNextInt()) {
                    System.out.print("Opción inválida, Intenta de nuevo: ");
                    sc.next();
                }
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1 -> {
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine().trim();
                        System.out.print("Teléfono: ");
                        String tel = sc.nextLine().trim();
                        System.out.print("Correo: ");
                        String mail = sc.nextLine().trim();
                        if (nombre.isEmpty()) {
                            System.out.println("Por favor ingresa un nombre.");
                        } else {
                            agenda.agregar(new Contacto(nombre, tel, mail));
                            System.out.println("Contacto agregado.");
                        }
                    }
                    case 2 -> {
                        System.out.print("Nombre a buscar: ");
                        String nombre = sc.nextLine().trim();
                        Contacto c = agenda.buscarPorNombre(nombre);
                        if (c == null)
                            System.out.println("No se encontró el contacto.");
                        else {
                            System.out.println("\nResultado:");
                            System.out.printf("%-20s | %-12s | %-30s%n", "NOMBRE", "TELEFONO", "CORREO");
                            System.out.println("-".repeat(70));
                            System.out.println(c);
                        }
                    }
                    case 3 -> {
                        System.out.print("Nombre a eliminar: ");
                        String nombre = sc.nextLine().trim();
                        boolean ok = agenda.eliminarPorNombre(nombre);
                        System.out.println(ok ? "Contacto eliminado." : "No se encontró ese nombre.");
                    }
                    case 4 -> agenda.mostrarTodos();
                    case 5 -> System.out.println("¡Bye, Bye!");
                    default -> System.out.println("Opción no válida.");
                }
            } while (opcion != 5);
        }
    }
}
