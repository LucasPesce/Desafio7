package desafio7;

/**
 *
 * @author LUC
 */
public class Tarea {
    private String nombre;
    private boolean completada;

    public Tarea(String nombre) {
        this.nombre = nombre;
        this.completada = false;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    @Override
    public String toString() {
        // Devuelve un formato visual que cambia según el estado.
        if (completada) {
            return "[X] " + nombre; // Tarea completada
        } else {
            return "[ ] " + nombre; // Tarea pendiente
        }
    }
    
}
