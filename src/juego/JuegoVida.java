
package juego;

import modelo.Tablero;
import modelo.EstadoCelda;
import vecindario.Vecindario;

public class JuegoVida {

    private Tablero tablero;
    private Vecindario vecindario;

    public JuegoVida(Tablero tablero, Vecindario vecindario) {
        this.tablero = tablero;
        this.vecindario = vecindario;
    }

    public boolean avanzarGeneracion() {

        EstadoCelda[][] siguientesEstados = tablero.calcularSiguienteGeneracion(vecindario);

        boolean huboCambios = false;

        // Comparamos cada celda con su siguiente estado
        for (int i = 0; i < tablero.getFilas(); i++) {

            for (int j = 0; j < tablero.getColumnas(); j++) {

                if (tablero.getCelda(i, j).cambioEstado(siguientesEstados[i][j])) {

                    huboCambios = true;
                }
            }
        }

        // Aplicamos la siguiente generacion
        tablero.aplicarSiguienteGeneracion(siguientesEstados);

        return huboCambios;
    }

    public Tablero getTablero() {
        return tablero;
    }
}
