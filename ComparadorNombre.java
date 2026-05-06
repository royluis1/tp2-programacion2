import java.util.Comparator;

// Ejercicio 5.2: Orden personalizado con Comparator
public class ComparadorNombre implements Comparator<Empleado> {
    
    // Orden personalizado: Por nombre (Alfabéticamente)
    @Override
    public int compare(Empleado e1, Empleado e2) {
        return e1.getNombre().compareTo(e2.getNombre());
    }
}