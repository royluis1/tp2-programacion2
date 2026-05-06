import java.util.ArrayList;
import java.util.Collections;

public class Seccion5Ordenamiento {

    public void ejecutarEjercicios() {
        System.out.println("--- Ejercicio 5.1 y 5.2: Ordenamiento de Objetos ---");
        
        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Xavier", 45));
        empleados.add(new Empleado("Ana", 30));
        empleados.add(new Empleado("Beto", 25));

        System.out.println("Lista original (Orden de inserción):");
        System.out.println(empleados);

        // Ejercicio 5.1: Orden Natural (Comparable - Por Edad)
        Collections.sort(empleados);
        System.out.println("\nLista ordenada por Orden Natural (Edad):");
        System.out.println(empleados);

        // Ejercicio 5.2: Orden Personalizado (Comparator - Por Nombre)
        Collections.sort(empleados, new ComparadorNombre());
        System.out.println("\nLista ordenada por Orden Personalizado (Nombre):");
        System.out.println(empleados);
    }
}