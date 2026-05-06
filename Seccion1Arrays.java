import java.util.Arrays;

public class Seccion1Arrays {

    public void ejercicio1_1() {
        System.out.println("--- Ejercicio 1.1: Creación, actualización y recuperación ---");
        // 1. Creación e inicialización con new
        int[] numeros = new int[5];
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        // 2. Actualización del tercer elemento 
        numeros[2] = 99;
        System.out.println("Tercer elemento actualizado a: " + numeros[2]);

        // 3. Recuperación del último elemento usando length
        int ultimoIndice = numeros.length - 1;
        System.out.println("Último elemento de la matriz: " + numeros[ultimoIndice]);
    }

    public void ejercicio1_2() {
        System.out.println("\n--- Ejercicio 1.2: Ordenamiento y Búsqueda ---");
        String[] nombres = {"Zacarías", "Ana", "Pedro", "María", "Luis"};
        
        System.out.println("Arreglo original: " + Arrays.toString(nombres));

        // 1. Ordenamiento con Arrays.sort()
        Arrays.sort(nombres);
        System.out.println("Arreglo ordenado: " + Arrays.toString(nombres));

        // 2. Búsqueda con Arrays.binarySearch()
        String nombreBuscado = "María";
        int posicion = Arrays.binarySearch(nombres, nombreBuscado);
        
        System.out.println("El nombre '" + nombreBuscado + "' se encuentra en el índice: " + posicion);
    }
}