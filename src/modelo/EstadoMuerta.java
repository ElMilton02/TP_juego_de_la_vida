package modelo;

/**
 * Estado que representa una celda muerta.
 *
 * Una celda muerta no está viva y, en principio, no puede enfermarse.
 * Sin embargo, puede "revivir" y pasar a estar viva si se cumple la
 * condición adecuada (concretamente, si tiene exactamente tres
 * vecinos vivos). Mientras tanto, permanece muerta en la siguiente
 * generación.
 */
public class EstadoMuerta implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {

        if (vecinosVivos == 3) {
            return new EstadoViva();
        }

        return new EstadoMuerta();
    }

    @Override
    public boolean estaViva() {
        return false;
    }

    @Override
    public boolean puedeEnfermarse() {
        return false;
    }

    @Override
    public char obtenerSimbolo() {
        return '.';
    }
}