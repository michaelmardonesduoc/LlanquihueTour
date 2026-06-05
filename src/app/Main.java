package app;

import model.Direccion;
import model.Guia;
import model.Persona;

/**
 * Clase principal del sistema Llanquihue Tour.
 * Crea instancias de prueba y muestra la información por consola.
 */
public class Main {

    public static void main(String[] args) {

        Direccion dir1 = new Direccion("Av. Los Boldos 100", "Llanquihue", "Los Lagos");
        Direccion dir2 = new Direccion("Calle Pérez 45", "Puerto Montt", "Los Lagos");
        Direccion dir3 = new Direccion("Ruta 5 Sur 200", "Frutillar", "Los Lagos");

        Persona cliente = new Persona("Ana Ramírez", "987654321", dir1);
        Guia guia1 = new Guia("Carlos Soto", "912345678", dir2, "Tour lacustre", 8);
        Guia guia2 = new Guia("María Fuentes", "934567890", dir3, "Ruta gastronómica", 5);

        System.out.println("=== Sistema Llanquihue Tour ===");
        System.out.println(cliente.toString());
        System.out.println(guia1.toString());
        System.out.println(guia2.toString());
    }
}