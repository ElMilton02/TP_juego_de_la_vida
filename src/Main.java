
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import modelo.Tablero;
import vecindario.VecindarioSociable;
import juego.JuegoVida;
import presentacion.InterfazConsola;
import presentacion.InterfazGrafica;

/**
 * Punto de entrada del programa.
 *
 * Al ejecutarse, muestra un diálogo para que el usuario elija entre
 * dos modos de ejecución del Juego de la Vida:
 *   - Consola: ejecución por línea de comandos.
 *   - Interfaz gráfica: ventana Swing con el tablero.
 * También permite salir sin iniciar nada.
 */
public class Main {

    public static void main(String[] args) {

        String[] opciones = {
            "Consola",
            "Interfaz grafica",
            "Salir"
        };

        int opcion = JOptionPane.showOptionDialog(
                null,
                "¿Como desea ejecutar el Juego de la Vida?",
                "Juego de la Vida",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (opcion == 0) {

            InterfazConsola interfaz = new InterfazConsola();
            interfaz.iniciar();

        } else if (opcion == 1) {

            // Creamos un tablero temporal para iniciar la GUI.
            Tablero tablero = new Tablero(1, 1);

            JuegoVida juego = new JuegoVida(
                    tablero,
                    new VecindarioSociable()
            );

            SwingUtilities.invokeLater(() -> {
                new InterfazGrafica(juego);
            });
        }
    }
}
