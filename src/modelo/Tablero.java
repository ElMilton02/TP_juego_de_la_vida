package modelo;

public class Tablero {

    private Celda[][] celdas;

    public Tablero(int filas, int columnas) {

        celdas = new Celda[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {

                celdas[i][j] = new Celda(new EstadoMuerta());

            }
        }
    }

    public int getFilas() {
        return celdas.length;
    }

    public int getColumnas() {
        return celdas[0].length;
    }

    public Celda getCelda(int fila, int columna) {
        return celdas[fila][columna];
    }

}
