package presentacion;

import java.util.Random;
import java.util.Scanner;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;

import modelo.Tablero;
import modificadores.ModificadorEnfermedad;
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

                    Tablero tablero = crearTableroAleatorio(filas, columnas, porcentaje);

                    juego = new JuegoVida(tablero, new VecindarioSociable());

                    System.out.println("\nTablero creado correctamente.");
                    mostrarTablero(juego.getTablero());
                    configurarModificadores(juego);
                    menuEjecucion(juego);

                } else {
                    System.out.println("Los valores ingresados no son validos.");
                }

            } else if (opcion == 2) {

                juego = cargarTablero();

                if (juego != null) {

                    System.out.println("\nTablero cargado correctamente.");
                    mostrarTablero(juego.getTablero());
                    configurarModificadores(juego);
                    menuEjecucion(juego);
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

        File carpeta = new File("ejemplos");

        if (!carpeta.exists() || !carpeta.isDirectory()) {
            System.out.println("No se encontro la carpeta ejemplos.");
            return null;
        }

        File[] archivos = carpeta.listFiles();

        if (archivos == null) {
            System.out.println("No se pudieron leer los archivos de la carpeta.");
            return null;
        }

        ArrayList<File> archivosDisponibles = new ArrayList<>();

        for (int i = 0; i < archivos.length; i++) {

            if (archivos[i].isFile() && archivos[i].getName().toLowerCase().endsWith(".txt")) {
                archivosDisponibles.add(archivos[i]);
            }
        }

        if (archivosDisponibles.isEmpty()) {
            System.out.println("No hay archivos .txt disponibles.");
            return null;
        }

        for (int i = 0; i < archivosDisponibles.size(); i++) {
            System.out.println((i + 1) + ". " + archivosDisponibles.get(i).getName());
        }

        System.out.println("0. Volver");
        System.out.print("Seleccione un archivo: ");

        int opcion = teclado.nextInt();

        if (opcion == 0) {
            return null;
        }

        if (opcion < 1 || opcion > archivosDisponibles.size()) {
            System.out.println("Opcion incorrecta.");
            return null;
        }

        File archivoSeleccionado = archivosDisponibles.get(opcion - 1);

        CargadorTablero cargador = new CargadorTablero();

        try {

            Tablero tablero = cargador.cargar(archivoSeleccionado.getPath());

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

                char simbolo = tablero.getCelda(i, j)
                        .getEstado()
                        .obtenerSimbolo();

                System.out.print(simbolo + " ");
            }

            System.out.println();
        }
    }

    private void menuEjecucion(JuegoVida juego) {

        int opcion = 0;

        while (opcion != 3) {

            System.out.println("\n========== EJECUTAR SIMULACION ==========");
            System.out.println("1. Ejecutar N generaciones");
            System.out.println("2. Ejecutar indefinidamente");
            System.out.println("3. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            if (opcion == 1) {

                ejecutarGeneraciones(juego);

            } else if (opcion == 2) {

                ejecutarIndefinidamente(juego);

            } else if (opcion == 3) {

                System.out.println("Volviendo al menu principal...");

            } else {

                System.out.println("Opcion incorrecta.");
            }
        }
    }

    private void ejecutarGeneraciones(JuegoVida juego) {

        System.out.print("Cantidad de generaciones: ");
        int cantidad = teclado.nextInt();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }

        for (int i = 1; i <= cantidad; i++) {

            boolean huboCambios = juego.avanzarGeneracion();

            System.out.println("\nGeneracion " + i + ":");

            mostrarTablero(juego.getTablero());

            if (!huboCambios) {

                System.out.println(
                        "\nLa simulacion se detuvo porque el tablero no presenta cambios."
                );

                break;
            }
        }

        System.out.println("\nFin de la simulacion.");
    }

    private void configurarModificadores(JuegoVida juego) {

        System.out.println("\n--- MODIFICADORES ---");
        System.out.println("1. Activar enfermedad");
        System.out.println("0. Continuar sin modificadores");
        System.out.print("Seleccione una opcion: ");

        int opcion = teclado.nextInt();

        if (opcion == 1) {
            juego.agregarModificador(new ModificadorEnfermedad());
            System.out.println("Modificador de enfermedad activado.");

        } else {
            System.out.println("Continuando sin modificadores.");
        }
    }

    private void ejecutarIndefinidamente(JuegoVida juego) {

        System.out.print("Intervalo entre generaciones (milisegundos): ");
        int intervalo = teclado.nextInt();

        if (intervalo <= 0) {
            System.out.println("El intervalo debe ser mayor que cero.");
            return;
        }

        int generacion = 0;
        boolean continuar = true;

        while (continuar) {

            generacion++;

            boolean huboCambios = juego.avanzarGeneracion();

            System.out.println("\nGeneracion " + generacion + ":");
            mostrarTablero(juego.getTablero());

            if (!huboCambios) {

                System.out.println(
                        "\nLa simulacion se detuvo porque el tablero no presenta cambios."
                );

                continuar = false;

            } else {

                try {

                    Thread.sleep(intervalo);

                } catch (InterruptedException e) {

                    System.out.println("\nLa simulacion fue interrumpida.");

                    Thread.currentThread().interrupt();
                    continuar = false;
                }
            }
        }

        System.out.println("\nFin de la simulacion.");
    }

}
