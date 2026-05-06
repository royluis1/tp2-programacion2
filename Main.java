public class Main {
    public static void main(String[] args) {
        System.out.println("========== SECCIÓN 1: ARRAYS ==========");
        Seccion1Arrays s1 = new Seccion1Arrays();
        s1.ejercicio1_1();
        s1.ejercicio1_2();

        System.out.println("\n========== SECCIÓN 2: LISTAS ==========");
        Seccion2Listas s2 = new Seccion2Listas();
        s2.ejercicio2_1();
        s2.ejercicio2_2();

        System.out.println("\n========== SECCIÓN 3: CONJUNTOS Y DEQUES ==========");
        Seccion3ConjuntosYColas s3 = new Seccion3ConjuntosYColas();
        s3.ejercicio3_1();
        s3.ejercicio3_2();

        System.out.println("\n========== SECCIÓN 4: MAPAS ==========");
        Seccion4Mapas s4 = new Seccion4Mapas();
        s4.ejercicio4_1();
        s4.ejercicio4_2();

        System.out.println("\n========== SECCIÓN 5: ORDENAMIENTO AVANZADO ==========");
        Seccion5Ordenamiento s5 = new Seccion5Ordenamiento();
        s5.ejecutarEjercicios();
    }
}