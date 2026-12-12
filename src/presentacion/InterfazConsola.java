
package presentacion;

import java.util.Random;
import java.util.Scanner;
import java.io.IOException;

import modelo.Tablero;
import modelo.EstadoViva;
import juego.JuegoVida;
import vecindario.VecindarioSociable;
import inicializacion.CargadorTablero;

public class InterfazConsola {

    private Scanner teclado;
    private Random aleatorio;

    public InterfazConsola() {
        teclado = new Scanner(System.in);
        aleatorio = new Random();
    }

    public void iniciar() {

        JuegoVida juego = null;
        int opcion = 0;

        while (opcion != 3) {

            System.out.println("\n===========================");
            System.out.println("      JUEGO DE LA VIDA");
            System.out.println("===========================");
            System.out.println("1. Crear tablero");
            System.out.println("2. Cargar tablero");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            if (opcion == 1) {

                System.out.print("Cantidad de filas: ");
                int filas = teclado.nextInt();

                System.out.print("Cantidad de columnas: ");
                int columnas = teclado.nextInt();

                System.out.print("Porcentaje de aparicion de celulas vivas (0-100): ");
                int porcentaje = teclado.nextInt();

                if (filas > 0 && columnas > 0
                        && porcentaje >= 0 && porcentaje <= 100) {

                    Tablero tablero = crearTableroAleatorio(
                            filas, columnas, porcentaje
                    );

                    juego = new JuegoVida(
                            tablero,
                            new VecindarioSociable()
                    );

                    System.out.println("\nTablero creado correctamente.");
                    mostrarTablero(juego.getTablero());

                } else {

                    System.out.println("Los valores ingresados no son validos.");
                }

            } else if (opcion == 2) {

                juego = cargarTablero();

                if (juego != null) {
                    System.out.println("\nTablero cargado correctamente.");
                    mostrarTablero(juego.getTablero());
                }

            } else if (opcion == 3) {

                System.out.println("Cerrando el juego...");

            } else {

                System.out.println("Opcion incorrecta.");
            }
        }
    }

    private JuegoVida cargarTablero() {

        System.out.println("\n========== CARGAR TABLERO ==========");
        System.out.println("1. tablero1.txt");
        System.out.println("2. tablero2.txt");
        System.out.println("3. tablero3.txt");
        System.out.println("4. Volver");
        System.out.print("Seleccione un archivo: ");

        int opcion = teclado.nextInt();

        String ruta = null;

        if (opcion == 1) {
            ruta = "ejemplos/tablero1.txt";

        } else if (opcion == 2) {
            ruta = "ejemplos/tablero2.txt";

        } else if (opcion == 3) {
            ruta = "ejemplos/tablero3.txt";

        } else if (opcion == 4) {
            return null;

        } else {
            System.out.println("Opcion incorrecta.");
            return null;
        }

        CargadorTablero cargador = new CargadorTablero();

        try {

            Tablero tablero = cargador.cargar(ruta);

            return new JuegoVida(
                    tablero,
                    new VecindarioSociable()
            );

        } catch (IOException e) {

            System.out.println("No se pudo cargar el tablero: " + e.getMessage());
            return null;
        }
    }

    private Tablero crearTableroAleatorio(
            int filas, int columnas, int porcentaje) {

        Tablero tablero = new Tablero(filas, columnas);

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {

                int numero = aleatorio.nextInt(100);

                if (numero < porcentaje) {

                    tablero.getCelda(i, j)
                            .cambiarEstado(new EstadoViva());
                }
            }
        }

        return tablero;
    }

    private void mostrarTablero(Tablero tablero) {

        System.out.println("\nEstado actual del tablero:");

        for (int i = 0; i < tablero.getFilas(); i++) {

            for (int j = 0; j < tablero.getColumnas(); j++) {

                if (tablero.getCelda(i, j).getEstado().estaViva()) {
                    System.out.print("O ");
                } else {
                    System.out.print(". ");
                }
            }

            System.out.println();
        }
    }
}
