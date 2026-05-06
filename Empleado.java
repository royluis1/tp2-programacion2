// Ejercicio 5.1: Implementación de Comparable
public class Empleado implements Comparable<Empleado> {
    private String nombre;
    private int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }

    // Orden natural: Por edad
    @Override
    public int compareTo(Empleado otroEmpleado) {
        return Integer.compare(this.edad, otroEmpleado.getEdad());
    }
}