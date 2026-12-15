package modelo;

/**
 * Estado que representa una celda viva.
 *
 * Una celda viva se considera viva, puede enfermarse y su transición
 * sigue la regla clásica de supervivencia del juego de la vida:
 * sobrevive si tiene 2 o 3 vecinos vivos; en caso contrario, muere.
 */
public class EstadoViva implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {

        if (vecinosVivos < 2 || vecinosVivos > 3) {
            return new EstadoMuerta();
        }

        return new EstadoViva();
    }

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public boolean puedeEnfermarse() {
        return true;
    }

    @Override
    public char obtenerSimbolo() {
        return 'O';
    }
}