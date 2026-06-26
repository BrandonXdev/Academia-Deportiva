/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package disciplinas;




public class Disciplina {
    private String nombre;
    private Categoria categoria;
    private Responsable responsable;
    private Participante[] participantes;
    private int capacidad;
 
    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Responsable getResponsable() {
        return responsable;
    }

    public Participante[] getParticipantes() {
        return participantes;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setResponsable(Responsable responsable) {
        this.responsable = responsable;
    }

    public Disciplina(String nombre, Categoria categoria, int capacidad) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.capacidad = capacidad;
        this.participantes = new Participante[capacidad];
    }

    @Override
    public String toString() {
        return "nombre: " + nombre + "\n categoria: " + categoria + "\n responsables: " + responsable +
                "\n capacidad=" + capacidad;
    } 
    
    public int contarParticipantes(){
        int contador = 0;
        for (int i = 0; i < participantes.length; i++) {
            if (participantes[i] != null ) {
                contador++;
            }
        }
        return contador;
    }
    
    public boolean espaciosDisponibles(){
        for (int i = 0; i < participantes.length; i++) {
            if (participantes[i] == null) {
                return true;
            }
        }
        return false;
    }
    
    public boolean capacidadMaxima(){
        if (contarParticipantes() == capacidad) {
            return true;
        }
        return false;
    }
    
}
