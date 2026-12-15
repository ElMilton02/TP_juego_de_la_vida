package modelo;

/**
 * Representa una celda individual del tablero.
 *
 * Cada celda mantiene su estado actual (viva, enferma, latente, etc.)
 * y delega en dicho estado el cálculo del estado que tendrá en la
 * siguiente generación.
 */
public class Celda {

    private EstadoCelda estado;

    public Celda(EstadoCelda estadoInicial) {
        this.estado = estadoInicial;
    }

    public EstadoCelda getEstado() {
        return estado;
    }

    public void cambiarEstado(EstadoCelda nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public EstadoCelda calcularSiguienteEstado(int vecinosVivos) {
        return estado.siguienteEstado(vecinosVivos);
    }

    public boolean cambioEstado(EstadoCelda siguienteEstado) {
        return !estado.getClass().equals(siguienteEstado.getClass());
    }
}
