import java.util.ArrayDeque;
import java.util.HashSet;

public class Seccion3ConjuntosYColas {

    public void ejercicio3_1() {
        System.out.println("--- Ejercicio 3.1: Unicidad en Sets (HashSet) ---");
        HashSet<Integer> numerosSet = new HashSet<>();

        // Intentar insertar el mismo número 3 veces
        numerosSet.add(10);
        numerosSet.add(10);
        numerosSet.add(10);
        numerosSet.add(25);
        numerosSet.add(5);

        System.out.println("Elementos en el Set (Nota que no hay duplicados y el orden varía): " + numerosSet);
        System.out.println("Tamaño del Set: " + numerosSet.size());

        // Comprobar existencia y eliminar
        System.out.println("¿Contiene el 10?: " + numerosSet.contains(10));
        numerosSet.remove(10);
        System.out.println("Set después de eliminar el 10: " + numerosSet);
    }

    public void ejercicio3_2() {
        System.out.println("\n--- Ejercicio 3.2: Colas de doble extremo con ArrayDeque ---");
        ArrayDeque<String> deque = new ArrayDeque<>();

        // Agregar a los extremos
        deque.addFirst("Centro");
        deque.addFirst("Inicio");
        deque.addLast("Fin");
        System.out.println("Deque actual: " + deque);

        // Recuperar y eliminar de los extremos
        String primerElemento = deque.removeFirst();
        String ultimoElemento = deque.removeLast();

        System.out.println("Elemento removido del inicio: " + primerElemento);
        System.out.println("Elemento removido del fin: " + ultimoElemento);
        System.out.println("Deque final: " + deque);
    }
}