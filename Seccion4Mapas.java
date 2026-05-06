import java.util.HashMap;
import java.util.TreeMap;

public class Seccion4Mapas {

    public void ejercicio4_1() {
        System.out.println("--- Ejercicio 4.1: Manejo de HashMap ---");
        HashMap<Integer, String> usuariosMap = new HashMap<>();

        // Agregar
        usuariosMap.put(103, "Carlos");
        usuariosMap.put(101, "Ana");
        usuariosMap.put(102, "Beatriz");
        
        // Recuperar
        System.out.println("Usuario con ID 102: " + usuariosMap.get(102));

        // Actualizar
        usuariosMap.replace(103, "Carlos Editado");
        
        // Eliminar
        usuariosMap.remove(101);
        
        System.out.println("HashMap final: " + usuariosMap);
    }

    public void ejercicio4_2() {
        System.out.println("\n--- Ejercicio 4.2: Ordenamiento con TreeMap ---");
        TreeMap<Integer, String> usuariosTree = new TreeMap<>();

        // TreeMap ordena automáticamente por el orden natural de las claves (Integer)
        usuariosTree.put(103, "Carlos");
        usuariosTree.put(101, "Ana");
        usuariosTree.put(102, "Beatriz");

        System.out.println("Recorriendo TreeMap (Claves ordenadas ascendentemente):");
        for (Integer clave : usuariosTree.keySet()) {
            System.out.println("ID: " + clave + " -> Nombre: " + usuariosTree.get(clave));
        }
    }
}