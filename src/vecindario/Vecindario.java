package vecindario;

import modelo.Tablero;

/**
 * Interfaz que define la forma de contar los vecinos vivos de una celda.
 *
 * Al abstraer el conteo de vecinos en una interfaz se permite utilizar
 * distintas estrategias (por ejemplo, vecindario de Moore o de von Neumann)
 * sin modificar el resto de la lógica del juego.
 */
public interface Vecindario {

    int contarVecinosVivos(Tablero tablero, int fila, int columna);

}
