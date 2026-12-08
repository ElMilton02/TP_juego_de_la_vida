package vecindario;

import modelo.Tablero;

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
