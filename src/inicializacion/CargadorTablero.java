package inicializacion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import modelo.Tablero;
import modelo.EstadoViva;
import modelo.EstadoEnferma;
import modelo.EstadoLatente;

/**
 * Clase encargada de leer un archivo de texto y construir a partir de él
 * un objeto Tablero con las celdas en su estado correspondiente.
 *
 * Formato esperado del archivo:
 *   - Primera línea: "<filas> <columnas>"
 *   - Siguientes "filas" líneas: una cadena de "columnas" caracteres,
 *     donde cada carácter representa el estado inicial de una celda:
 *       'O'/'o' -> Viva
 *       'E'/'e' -> Enferma
 *       'L'/'l' -> Latente
 *       '.'     -> (celda sin estado / vacía)
 */
public class CargadorTablero {

    public Tablero cargar(String ruta) throws IOException {

        BufferedReader lector = new BufferedReader(
                new FileReader(ruta)
        );

        try {

            // Leemos la primera linea: filas y columnas
            String primeraLinea = lector.readLine();

            if (primeraLinea == null) {
                throw new IOException("El archivo esta vacio.");
            }

            String[] dimensiones = primeraLinea.trim().split("\\s+");

            if (dimensiones.length != 2) {
                throw new IOException("Las dimensiones deben indicar filas y columnas.");
            }

            int filas;
            int columnas;

            try {
                filas = Integer.parseInt(dimensiones[0]);
                columnas = Integer.parseInt(dimensiones[1]);

            } catch (NumberFormatException e) {
                throw new IOException("Las dimensiones deben ser numeros enteros.");
            }

            if (filas <= 0 || columnas <= 0) {
                throw new IOException("Las dimensiones deben ser mayores que cero.");
            }

            // Creamos el tablero con las dimensiones leidas
            Tablero tablero = new Tablero(filas, columnas);

            // Leemos el contenido de cada fila
            for (int i = 0; i < filas; i++) {

                String linea = lector.readLine();

                if (linea == null) {
                    throw new IOException("El archivo tiene menos filas de las indicadas.");
                }

                if (linea.length() != columnas) {
                    throw new IOException("La fila " + (i + 1)
                            + " no tiene la cantidad correcta de columnas.");
                }

                // Recorremos los caracteres de la fila
                for (int j = 0; j < columnas; j++) {

                    char caracter = linea.charAt(j);

                    if (caracter == 'O' || caracter == 'o') {

                        tablero.getCelda(i, j)
                                .cambiarEstado(new EstadoViva());

                    } else if (caracter == 'E' || caracter == 'e') {

                        tablero.getCelda(i, j)
                                .cambiarEstado(new EstadoEnferma());

                    } else if (caracter == 'L' || caracter == 'l') {

                        tablero.getCelda(i, j)
                                .cambiarEstado(new EstadoLatente());

                    } else if (caracter != '.') {

                        throw new IOException("Caracter invalido en la fila "
                                + (i + 1) + ", columna " + (j + 1));
                    }
                }
            }

            // Comprobamos que no haya contenido adicional
            if (lector.readLine() != null) {
                throw new IOException("El archivo contiene filas adicionales.");
            }

            return tablero;

        } finally {
            lector.close();
        }
    }
}
