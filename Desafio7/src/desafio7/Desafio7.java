package desafio7;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
/**
 *
 * @author LUC
 */
public class Desafio7 {

    public static void main(String[] args) {
        // SwingUtilities.invokeLater asegura que la interfaz gráfica se ejecute en el hilo correcto.
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                // --- LANZAR LA VENTANA DEL EJERCICIO 1: CONVERSOR ---
                
                // 1. Creamos la primera ventana.
                JFrame ventanaConversor = new JFrame("Ejercicio 1 - Conversor de Temperatura");
                
                // Usamos DISPOSE_ON_CLOSE para que la app no se cierre al cerrar esta ventana.
                ventanaConversor.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                
                // Creamos una instancia de tu panel del conversor (asumiendo que se llama Ejercicio1).
                Ejercicio1 panelConversor = new Ejercicio1(); 
                
                // Lo añadimos a la ventana.
                ventanaConversor.setContentPane(panelConversor);
                
                // Ajustamos tamaño, centramos y hacemos visible.
                ventanaConversor.pack();
                ventanaConversor.setLocationRelativeTo(null); 
                ventanaConversor.setVisible(true);

                
                /*===========================================================================================================*/

                
                // --- LANZAR LA VENTANA DEL EJERCICIO 2: GESTOR DE TAREAS ---
                
                // 1. Creamos la segunda ventana, completamente independiente.
                JFrame ventanaTareas = new JFrame("Ejercicio 2 - Gestor de Tareas");
                
                // También usamos DISPOSE_ON_CLOSE aquí.
                ventanaTareas.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                
                // Creamos una instancia de tu panel del gestor de tareas (asumiendo que se llama EjercicioTareas).
                Ejercicio2 panelTareas = new Ejercicio2(); 
                
                // Lo añadimos a la ventana.
                ventanaTareas.setContentPane(panelTareas);
                
                // Ajustamos tamaño y lo posicionamos ligeramente desplazado para que no se superponga.
                ventanaTareas.pack();
                ventanaTareas.setLocation(ventanaConversor.getX() + 50, ventanaConversor.getY() + 50);
                ventanaTareas.setVisible(true);
            }
        });
    }
}