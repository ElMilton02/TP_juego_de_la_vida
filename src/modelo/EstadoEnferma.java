package modelo;

/**
 * Estado que representa una celda enferma.
 *
 * Una celda enferma se considera viva, pero no puede volver a
 * enfermarse (ya lo está) y, en la siguiente generación, pasa a
 * estar muerta.
 */
public class EstadoEnferma implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {
        return new EstadoMuerta();
    }

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public boolean puedeEnfermarse() {
        return false;
    }

    @Override
    public char obtenerSimbolo() {
        return 'E';
    }
}