package model;

/**
 * Representa a un guía turístico de Llanquihue Tour.
 * Extiende la clase base Persona con atributos específicos del rol.
 */
public class Guia extends Persona {

    private String especialidad;
    private int aniosExperiencia;

    /**
     * Constructor de Guia.
     * @param nombre Nombre del guía.
     * @param telefono Teléfono de contacto.
     * @param direccion Dirección del guía.
     * @param especialidad Tipo de tour que realiza.
     * @param aniosExperiencia Años de experiencia en turismo.
     */
    public Guia(String nombre, String telefono, Direccion direccion,
                String especialidad, int aniosExperiencia) {
        super(nombre, telefono, direccion);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    /**
     * Retorna los datos completos del guía turístico.
     * @return String con información del guía.
     */
    @Override
    public String toString() {
        return "[Guía] " + super.toString() +
                " | Especialidad: " + especialidad +
                " | Experiencia: " + aniosExperiencia + " años";
    }
}