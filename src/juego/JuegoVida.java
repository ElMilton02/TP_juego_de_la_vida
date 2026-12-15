package juego;

import java.util.ArrayList;

import modelo.Tablero;
import modelo.Celda;
import modelo.EstadoCelda;
import vecindario.Vecindario;
import modificadores.Modificador;

/**
 * Clase que coordina la simulación del juego de la vida.
 *
 * Mantiene el tablero actual, la forma de contar vecinos (Vecindario)
 * y una lista de modificadores opcionales que pueden alterar el estado
 * siguiente de cada celda (por ejemplo, propagación de enfermedades).
 */
public class JuegoVida {

    private Tablero tablero;
    private Vecindario vecindario;
    private ArrayList<Modificador> modificadores;

    public JuegoVida(Tablero tablero, Vecindario vecindario) {
        this.tablero = tablero;
        this.vecindario = vecindario;
        this.modificadores = new ArrayList<>();
    }

    public void agregarModificador(Modificador modificador) {
        modificadores.add(modificador);
    }

    public boolean avanzarGeneracion() {

        EstadoCelda[][] siguientesEstados =
                new EstadoCelda[tablero.getFilas()][tablero.getColumnas()];

        // Primero calculamos todos los estados siguientes.
        for (int i = 0; i < tablero.getFilas(); i++) {

            for (int j = 0; j < tablero.getColumnas(); j++) {

                Celda celda = tablero.getCelda(i, j);

                int vecinosVivos =
                        vecindario.contarVecinosVivos(tablero, i, j);

                EstadoCelda siguienteEstado =
                        celda.calcularSiguienteEstado(vecinosVivos);

                // Aplicamos los modificadores.
                for (int k = 0; k < modificadores.size(); k++) {

                    siguienteEstado = modificadores.get(k).aplicar(
                            celda.getEstado(),
                            siguienteEstado,
                            vecinosVivos
                    );
                }

                siguientesEstados[i][j] = siguienteEstado;
            }
        }

        // Comprobamos si hubo cambios.
        boolean huboCambios = false;

        for (int i = 0; i < tablero.getFilas(); i++) {

            for (int j = 0; j < tablero.getColumnas(); j++) {

                if (tablero.getCelda(i, j).cambioEstado(
                        siguientesEstados[i][j])) {

                    huboCambios = true;
                }
            }
        }

        // Aplicamos todos los estados al tablero.
        tablero.aplicarSiguienteGeneracion(siguientesEstados);

        return huboCambios || (!modificadores.isEmpty() && hayCeldasQuePuedenEnfermarse());
    }

    private boolean hayCeldasQuePuedenEnfermarse() {

        for (int i = 0; i < tablero.getFilas(); i++) {

            for (int j = 0; j < tablero.getColumnas(); j++) {

                if (tablero.getCelda(i, j)
                        .getEstado()
                        .puedeEnfermarse()) {

                    return true;
                }
            }
        }

        return false;
    }

    public Tablero getTablero() {
        return tablero;
    }
}