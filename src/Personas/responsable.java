/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Personas;

import java.time.LocalDate;

/**
 *
 * @author joanreciojimenez
 */
public class responsable extends Persona {
     private String especialidad;
    private int aniosExperiencia;

    public String getEspecialidad() {
        return especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    public responsable(String nombreCompleto,String identificacion, LocalDate fechaNacimiento,String telefono,String especialidad, int aniosExperiencia) {
        super(nombreCompleto,identificacion,fechaNacimiento,telefono);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String toString() {
        return "=== Responsable ===" +
           "\nIdentificación: " + getIdentificacion() +
           "\nNombre: " + getNombreCompleto() +
           "\nFecha de nacimiento: " + getFechaNacimiento() +
           "\nTeléfono: " + getTelefono() +
           "\nEspecialidad: " + especialidad +
           "\nAños de experiencia: " + aniosExperiencia;
    }
    
}
