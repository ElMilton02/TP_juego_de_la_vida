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

    public void avanzarGeneracion() {

        EstadoCelda[][] siguientesEstados = tablero.calcularSiguienteGeneracion(vecindario);
        tablero.aplicarSiguienteGeneracion(siguientesEstados);
    }

    public Tablero getTablero() {
        return tablero;
    }
}
