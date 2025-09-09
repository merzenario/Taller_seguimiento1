import java.util.InputMismatchException;
import java.util.Objects;
import java.util.Scanner;

// Inventario de productos (Lista simple): Crea un sistema con lista simple que 
// almacene productos (código, nombre, cantidad). Debe permitir agregar, buscar, 
// mostrar e incrementar cantidad
public class InventarioProductos {

    static class Producto {
        String codigo;
        String nombre;
        int cantidad;

        Producto(String codigo, String nombre, int cantidad) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.cantidad = cantidad;
        }

        @Override
        public String toString() {
            return String.format("[codigo=%s, nombre=%s, cantidad=%d]", codigo, nombre, cantidad);
        }
    }

    static class Nodo {
        Producto dato;
        Nodo siguiente;

        Nodo(Producto p) {
            this.dato = p;
        }
    }

    static class InventarioListaSimple {
        private Nodo cabeza;
        private int tamano = 0;

        public void agregar(Producto p) {
            validarProductoNuevo(p);
            Nodo n = new Nodo(p);
            n.siguiente = cabeza;
            cabeza = n;
            tamano++;
        }

        public Producto buscarPorCodigo(String codigo) {
            Objects.requireNonNull(codigo, "codigo no puede ser null");
            for (Nodo act = cabeza; act != null; act = act.siguiente) {
                if (act.dato.codigo.equalsIgnoreCase(codigo)) {
                    return act.dato;
                }
            }
            return null;
        }

        public boolean incrementarCantidad(String codigo, int delta) {
            if (delta <= 0)
                throw new IllegalArgumentException("El incremento debe ser > 0");
            Producto p = buscarPorCodigo(codigo);
            if (p == null)
                return false;
            long nueva = (long) p.cantidad + delta;
            if (nueva > Integer.MAX_VALUE)
                throw new ArithmeticException("Desbordamiento de cantidad");
            p.cantidad += delta;
            return true;
        }

        public void mostrar() {
            if (cabeza == null) {
                System.out.println("(inventario vacío)");
                return;
            }
            System.out.println("Inventario (" + tamano + " productos):");
            for (Nodo act = cabeza; act != null; act = act.siguiente) {
                System.out.println("  - " + act.dato);
            }
        }

        // Retorna el número de productos en el inventario
        public int size() {
            return tamano;
        }

        private void validarProductoNuevo(Producto p) {
            Objects.requireNonNull(p, "producto null");
            if (p.codigo == null || p.codigo.isBlank())
                throw new IllegalArgumentException("El código es obligatorio");
            if (p.nombre == null || p.nombre.isBlank())
                throw new IllegalArgumentException("El nombre es obligatorio");
            if (p.cantidad < 0)
                throw new IllegalArgumentException("La cantidad no puede ser negativa");
            if (buscarPorCodigo(p.codigo) != null)
                throw new IllegalArgumentException("Ya existe un producto con código " + p.codigo);
        }
    }

    @SuppressWarnings("UseSpecificCatch")
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            InventarioListaSimple inv = new InventarioListaSimple();

            while (true) {
                try {
                    System.out.println("\n---- Inventario ----");
                    System.out.println("1) Agregar producto");
                    System.out.println("2) Buscar producto por codigo");
                    System.out.println("3) Mostrar todos");
                    System.out.println("4) Incrementar cantidad");
                    System.out.println("5) Salir");
                    System.out.print("Elige una opción: ");
                    int op = Integer.parseInt(sc.nextLine().trim());

                    switch (op) {
                        case 1 -> {
                            System.out.print("Codigo: ");
                            String cod = sc.nextLine().trim();
                            System.out.print("Nombre: ");
                            String nom = sc.nextLine().trim();
                            System.out.print("Cantidad inicial (entero >= 0): ");
                            int cant = Integer.parseInt(sc.nextLine().trim());
                            inv.agregar(new Producto(cod, nom, cant));
                            System.out.println("✔ Producto agregado.");
                        }
                        case 2 -> {
                            System.out.print("Codigo a buscar: ");
                            String cod = sc.nextLine().trim();
                            Producto p = inv.buscarPorCodigo(cod);
                            System.out.println(p == null ? "✖ No encontrado." : "✔ Encontrado: " + p);
                        }
                        case 3 -> inv.mostrar();
                        case 4 -> {
                            System.out.print("Codigo a incrementar: ");
                            String cod = sc.nextLine().trim();
                            System.out.print("Cantidad a sumar: ");
                            int delta = Integer.parseInt(sc.nextLine().trim());
                            boolean ok = inv.incrementarCantidad(cod, delta);
                            System.out.println(
                                    ok ? "✔ Cantidad actualizada." : "✖ No existe un producto con ese código.");
                        }
                        case 5 -> {
                            System.out.println("Bye!");
                            return;
                        }
                        default -> System.out.println("Opción inválida.");
                    }
                } catch (NumberFormatException | InputMismatchException e) {
                    System.out.println("Entrada inválida: " + e.getMessage());
                    sc.nextLine();
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
}
