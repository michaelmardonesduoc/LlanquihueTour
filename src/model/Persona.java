package model;

/**
 * Clase base que representa a una persona vinculada a Llanquihue Tour.
 * Contiene atributos comunes reutilizables por otras clases.
 */
public class Persona {

    private String nombre;
    private String telefono;
    private Direccion direccion;

    /**
     * Constructor de Persona.
     * @param nombre Nombre completo.
     * @param telefono Teléfono de contacto.
     * @param direccion Dirección de la persona.
     */
    public Persona(String nombre, String telefono, Direccion direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    /**
     * Retorna los datos básicos de la persona.
     * @return String con nombre, teléfono y dirección.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Teléfono: " + telefono + " | Dirección: " + direccion.toString();
    }
}