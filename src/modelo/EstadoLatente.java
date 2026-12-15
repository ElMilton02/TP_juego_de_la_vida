package modelo;

/**
 * Estado que representa una celda latente.
 *
 * Una celda latente no se considera viva, pero puede "despertar"
 * y pasar a estar viva si se cumple la condición adecuada
 * (concretamente, si tiene exactamente un vecino vivo).
 * Mientras tanto, permanece latente en la siguiente generación.
 */
public class EstadoLatente implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {

        if (vecinosVivos == 1) {
            return new EstadoViva();
        }

        return new EstadoLatente();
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
        return 'L';
    }
}