package presentacion;

import java.util.Scanner;

import modelo.Tablero;
import juego.JuegoVida;
import vecindario.VecindarioSociable;

public class InterfazConsola {

    private Scanner teclado;

    public InterfazConsola() {
        teclado = new Scanner(System.in);
    }


    public void iniciar() {

        JuegoVida juego = null;
        int opcion = 0;

        while (opcion != 4) {

            System.out.println("\n===========================");
            System.out.println("      JUEGO DE LA VIDA");
            System.out.println("===========================");
            System.out.println("1. Crear tablero");
            System.out.println("2. Mostrar tablero");
            System.out.println("3. Avanzar una generacion");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            if (opcion == 1) {

                System.out.print("Cantidad de filas: ");
                int filas = teclado.nextInt();

                System.out.print("Cantidad de columnas: ");
                int columnas = teclado.nextInt();

                Tablero tablero = new Tablero(filas, columnas);

                juego = new JuegoVida(
                        tablero,
                        new VecindarioSociable()
                );

                System.out.println("Tablero creado correctamente.");

            } else if (opcion == 2) {

                if (juego != null) {
                    mostrarTablero(juego.getTablero());
                } else {
                    System.out.println("Primero debe crear un tablero.");
                }

            } else if (opcion == 3) {

                if (juego != null) {
                    juego.avanzarGeneracion();
                    mostrarTablero(juego.getTablero());
                } else {
                    System.out.println("Primero debe crear un tablero.");
                }

            } else if (opcion == 4) {

                System.out.println("Cerrando el juego...");

            } else {

                System.out.println("Opcion incorrecta.");
            }
        }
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
