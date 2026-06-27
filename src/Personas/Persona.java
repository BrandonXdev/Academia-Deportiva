/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Personas;

import java.time.LocalDate;
import java.time.Period;
 
public abstract class Persona {
 private String nombreCompleto;
 private String identificacion ;
 private LocalDate fechaNacimiento;
 private String telefono;

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public int getEdad(){
       return Period.between(fechaNacimiento, LocalDate.now()).getYears();  
   }

    public Persona(String nombreCompleto, String identificacion, LocalDate fechaNacimiento, String telefono) {
        this.nombreCompleto = nombreCompleto;
        this.identificacion = identificacion;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return  "\n Nombre Completo: " + nombreCompleto + "\n identificacion: " + identificacion + "\n Fecha Nacimiento: " + fechaNacimiento + "\n telefono: " + telefono;
    }
 
}
