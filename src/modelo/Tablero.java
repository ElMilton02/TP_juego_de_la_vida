package modelo;

import vecindario.Vecindario;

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

    public EstadoCelda[][] calcularSiguienteGeneracion(Vecindario vecindario) {

        EstadoCelda[][] siguientesEstados = new EstadoCelda[getFilas()][getColumnas()];

        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {

                int vecinosVivos = vecindario.contarVecinosVivos(this, i, j);
                siguientesEstados[i][j] = celdas[i][j].calcularSiguienteEstado(vecinosVivos);
            }
        }
        return siguientesEstados;
    }

    public void aplicarSiguienteGeneracion(EstadoCelda[][] siguientesEstados) {

        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                celdas[i][j].cambiarEstado(siguientesEstados[i][j]);
            }
        }
    }
}
