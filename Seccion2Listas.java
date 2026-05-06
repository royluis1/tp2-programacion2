import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Seccion2Listas {

    public void ejercicio2_1() {
        System.out.println("--- Ejercicio 2.1: Operaciones CRUD en ArrayList ---");
        ArrayList<String> lista = new ArrayList<>();

        // Create (Añadir)
        lista.add("Manzana");
        lista.add("Banana");
        lista.add("Naranja");
        System.out.println("Lista tras añadir: " + lista);

        // Update (Actualizar el segundo elemento, índice 1)
        lista.set(1, "Pera");
        System.out.println("Lista tras actualizar índice 1: " + lista);

        // Read (Recuperar el primer valor, índice 0)
        String primerValor = lista.get(0);
        System.out.println("Primer valor recuperado: " + primerValor);

        // Delete (Eliminar el último)
        lista.remove(lista.size() - 1);
        System.out.println("Lista tras eliminar el último elemento: " + lista);
    }

    public void ejercicio2_2() {
        System.out.println("\n--- Ejercicio 2.2: Listas Inmutables vs LinkedList ---");
        
        // Lista inmutable
        List<String> listaInmutable = List.of("Rojo", "Verde", "Azul");
        
        try {
            System.out.println("Intentando añadir a lista inmutable...");
            listaInmutable.add("Amarillo");
        } catch (UnsupportedOperationException e) {
            System.out.println("Excepción capturada: No se puede modificar una lista creada con List.of()");
        }

        // LinkedList (Mutable y eficiente para inserciones en el medio)
        LinkedList<String> listaMutable = new LinkedList<>(listaInmutable);
        System.out.println("LinkedList inicial: " + listaMutable);
        
        // Inserción en el medio
        listaMutable.add(1, "Amarillo");
        System.out.println("LinkedList tras insertar en el medio: " + listaMutable);
    }
}