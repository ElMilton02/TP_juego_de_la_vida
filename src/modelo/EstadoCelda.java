package modelo;

/**
 * Interfaz que define el comportamiento común de todos los estados
 * posibles de una celda del tablero (viva, enferma, latente, etc.).
 *
 * Cada estado concreto implementa sus propias reglas de transición
 * y responde a las consultas básicas sobre la celda.
 */
public interface EstadoCelda {
    EstadoCelda siguienteEstado(int vecinosVivos);
    boolean estaViva();
    boolean puedeEnfermarse();
    char obtenerSimbolo();
}
