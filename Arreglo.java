//Crea un arreglo unidimensional de 10 enteros y calcula el promedio
public class Arreglo {
    public static void main(String[] args) {
        int[] enteros = { 10, 50, 80, 30, 60, 90, 20, 70, 40, 100 };
        int promedio = 0;

        // usamos un ciclo for con un contador
        for (int i = 0; i < enteros.length; i++) {
            promedio += enteros[i];
        }

        // Calcula el promedio
        promedio /= enteros.length;

        System.out.println("El promedio es: " + promedio);
    }
}
