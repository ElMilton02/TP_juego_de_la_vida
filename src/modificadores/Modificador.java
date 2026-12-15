package modificadores;

import modelo.EstadoCelda;

/**
 * Interfaz que define el comportamiento de un modificador.
 *
 * Un modificador permite alterar el estado propuesto para una celda
 * en la siguiente generación, después de aplicar las reglas normales
 * del juego. De este modo se pueden introducir comportamientos
 * adicionales (por ejemplo, propagación de enfermedades) sin tocar
 * la lógica base de los estados.
 */
public interface Modificador {

    EstadoCelda aplicar(
            EstadoCelda estadoActual,
            EstadoCelda siguienteEstado,
            int vecinosVivos
    );
}