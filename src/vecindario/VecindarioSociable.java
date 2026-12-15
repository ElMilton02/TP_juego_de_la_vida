package vecindario;

import modelo.Tablero;

/**
 * Implementación de Vecindario que considera los 8 vecinos inmediatos
 * de una celda (vecindario de Moore): las celdas adyacentes en
 * horizontal, vertical y diagonal.
 *
 * Los vecinos que caen fuera de los límites del tablero se ignoran,
 * de modo que las celdas de los bordes y esquinas tienen menos vecinos.
 */
public class VecindarioSociable implements Vecindario {

    @Override
    public int contarVecinosVivos(
            Tablero tablero, int fila, int columna) {

        int contador = 0;

        // Recorremos las filas cercanas
        for (int i = fila - 1; i <= fila + 1; i++) {

            // Recorremos las columnas cercanas
            for (int j = columna - 1; j <= columna + 1; j++) {

                // Excluimos la propia celda
                if (!(i == fila && j == columna)) {

                    // Comprobamos que la posición exista
                    if (i >= 0 && i < tablero.getFilas()
                            && j >= 0 && j < tablero.getColumnas()) {

                        // Comprobamos si la celda está viva
                        if (tablero.getCelda(i, j).getEstado().estaViva()) {
                            contador++;
                        }
                    }
                }
            }
        }

        return contador;
    }
}
