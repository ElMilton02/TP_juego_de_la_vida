
package presentacion;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import juego.JuegoVida;
import modelo.Tablero;
import modelo.EstadoViva;
import vecindario.VecindarioSociable;
import inicializacion.CargadorTablero;
import modificadores.ModificadorEnfermedad;


public class InterfazGrafica extends JFrame {

    // Juego y componentes principales
    private JuegoVida juego;
    private PanelTablero panelTablero;
    private Timer timer;

    // Controles
    private JButton botonIniciar;
    private JButton botonPausar;
    private JButton botonPaso;
    private JButton botonReiniciar;

    private JSlider sliderVelocidad;
    private JLabel etiquetaVelocidad;
    private JLabel etiquetaEstadisticas;

    // Estado de la interfaz
    private boolean ejecutando;
    private int intervalo;
    private int generacionActual;

    // Constantes visuales
    private static final String DIRECTORIO_EJEMPLOS = "ejemplos";

    private static final int TAMANO_CELDA = 20;

    private static final Color COLOR_VIVA =
            new Color(34, 139, 34);

    private static final Color COLOR_MUERTA =
            new Color(240, 240, 240);

    private static final Color COLOR_ENFERMA =
            new Color(255, 69, 0);

    private static final Color COLOR_LATENTE =
            new Color(135, 206, 250);

    private static final Color COLOR_GRID =
            new Color(200, 200, 200);


    // Constructor
    public InterfazGrafica(JuegoVida juego) {
        this.juego = juego;
        this.ejecutando = false;
        this.intervalo = 500;
        this.generacionActual = 0;

        configurarVentana();
        crearTimer();
        crearComponentes();

        setVisible(true);

        // Al abrir la interfaz, mostramos las opciones de inicialización.
        SwingUtilities.invokeLater(() -> mostrarMenuInicial());
    }


    // Configuración de la ventana
    private void configurarVentana() {

        setTitle("Juego de la Vida - Conway's Game of Life");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        ajustarTamanoVentana();

        setLocationRelativeTo(null);
    }


    // Crear componentes
    private void crearComponentes() {

        // Tablero central
        panelTablero = new PanelTablero();

        JScrollPane scrollPane =
                new JScrollPane(panelTablero);

        add(scrollPane, BorderLayout.CENTER);

        // Controles inferiores
        JPanel panelControles = crearPanelControles();

        add(panelControles, BorderLayout.SOUTH);

        // Menú superior
        JMenuBar barraMenu = crearBarraMenu();

        setJMenuBar(barraMenu);
    }


    // Crear panel de controles
    private JPanel crearPanelControles() {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );


        // Botones
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 5)
        );

        botonIniciar = new JButton("Iniciar");

        botonIniciar.setToolTipText(
                "Ejecutar la simulación continuamente"
        );

        botonIniciar.addActionListener(e -> iniciar());


        botonPausar = new JButton("Pausar");

        botonPausar.setEnabled(false);

        botonPausar.setToolTipText(
                "Pausar la simulación"
        );

        botonPausar.addActionListener(e -> pausar());


        botonPaso = new JButton("Paso");

        botonPaso.setToolTipText(
                "Ejecutar una generación"
        );

        botonPaso.addActionListener(e -> ejecutarPaso());


        botonReiniciar = new JButton("Reiniciar");

        botonReiniciar.setToolTipText(
                "Cargar otro tablero o generar uno aleatorio"
        );

        botonReiniciar.addActionListener(e -> reiniciar());


        panelBotones.add(botonIniciar);
        panelBotones.add(botonPausar);
        panelBotones.add(botonPaso);
        panelBotones.add(botonReiniciar);


        // Control de velocidad
        JPanel panelVelocidad = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
        );

        panelVelocidad.add(new JLabel("Velocidad: "));

        sliderVelocidad = new JSlider(50, 2000, 500);

        sliderVelocidad.setMajorTickSpacing(500);
        sliderVelocidad.setMinorTickSpacing(100);
        sliderVelocidad.setPaintTicks(true);

        sliderVelocidad.addChangeListener(e -> {

            intervalo = sliderVelocidad.getValue();

            timer.setDelay(intervalo);

            etiquetaVelocidad.setText(intervalo + " ms");
        });

        etiquetaVelocidad = new JLabel(intervalo + " ms");

        panelVelocidad.add(sliderVelocidad);
        panelVelocidad.add(etiquetaVelocidad);


        // Estadísticas
        JPanel panelEstadisticas = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
        );

        etiquetaEstadisticas = new JLabel(
                obtenerEstadisticas()
        );

        etiquetaEstadisticas.setFont(
                new Font("Monospaced", Font.BOLD, 12)
        );

        panelEstadisticas.add(etiquetaEstadisticas);


        panel.add(panelBotones);
        panel.add(panelVelocidad);
        panel.add(panelEstadisticas);

        return panel;
    }


    // Crear barra de menú
    private JMenuBar crearBarraMenu() {

        JMenuBar barraMenu = new JMenuBar();


        // Menú Archivo
        JMenu menuArchivo = new JMenu("Archivo");

        JMenuItem itemCargar =
                new JMenuItem("Cargar desde archivo...");

        itemCargar.setAccelerator(
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_O,
                        InputEvent.CTRL_DOWN_MASK
                )
        );

        itemCargar.addActionListener(
                e -> mostrarDialogoSeleccionArchivo()
        );


        JMenuItem itemAleatorio =
                new JMenuItem("Generar aleatorio...");

        itemAleatorio.setAccelerator(
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_N,
                        InputEvent.CTRL_DOWN_MASK
                )
        );

        itemAleatorio.addActionListener(
                e -> generarAleatorio()
        );


        JMenuItem itemSalir = new JMenuItem("Salir");

        itemSalir.addActionListener(e -> dispose());


        menuArchivo.add(itemCargar);
        menuArchivo.add(itemAleatorio);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);


        // Menú Ayuda
        JMenu menuAyuda = new JMenu("Ayuda");

        JMenuItem itemReglas =
                new JMenuItem("Reglas del juego");

        itemReglas.addActionListener(
                e -> mostrarReglas()
        );


        JMenuItem itemAcercaDe =
                new JMenuItem("Acerca de...");

        itemAcercaDe.addActionListener(
                e -> mostrarAcercaDe()
        );


        menuAyuda.add(itemReglas);
        menuAyuda.add(itemAcercaDe);


        barraMenu.add(menuArchivo);
        barraMenu.add(menuAyuda);

        return barraMenu;
    }


    // Crear temporizador
    private void crearTimer() {

        timer = new Timer(intervalo, e -> {

            avanzarGeneracion();

        });
    }


    // Iniciar simulación
    private void iniciar() {

        if (!ejecutando) {

            ejecutando = true;

            timer.start();

            actualizarControles();

            actualizarEstadisticas();
        }
    }


    // Pausar simulación
    private void pausar() {

        ejecutando = false;

        timer.stop();

        actualizarControles();

        actualizarEstadisticas();
    }


    // Ejecutar una generación
    private void ejecutarPaso() {

        if (!ejecutando) {

            avanzarGeneracion();
        }
    }


    // Avanzar una generación y actualizar la pantalla
    private void avanzarGeneracion() {

        boolean puedeContinuar = juego.avanzarGeneracion();

        generacionActual++;

        panelTablero.repaint();

        actualizarEstadisticas();

        if (!puedeContinuar) {

            pausar();

            JOptionPane.showMessageDialog(
                    this,
                    "El tablero se ha estabilizado en la generación "
                            + generacionActual,
                    "Simulación finalizada",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }


    // Actualizar estado de los botones
    private void actualizarControles() {

        botonIniciar.setEnabled(!ejecutando);

        botonPausar.setEnabled(ejecutando);

        botonPaso.setEnabled(!ejecutando);
    }


    // Reiniciar
    private void reiniciar() {

        pausar();

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Desea cargar un nuevo tablero?\n\n"
                        + "Sí: cargar archivo\n"
                        + "No: generar tablero aleatorio",
                "Reiniciar",
                JOptionPane.YES_NO_CANCEL_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {

            mostrarDialogoSeleccionArchivo();

        } else if (opcion == JOptionPane.NO_OPTION) {

            generarAleatorio();
        }
    }


    // Mostrar archivos de ejemplo disponibles
    private void mostrarDialogoSeleccionArchivo() {
        File directorioEjemplos = new File(DIRECTORIO_EJEMPLOS);

        if (!directorioEjemplos.exists() || !directorioEjemplos.isDirectory()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No se encontró la carpeta ejemplos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JFileChooser selector = new JFileChooser(directorioEjemplos);

        selector.setDialogTitle("Seleccionar ejemplo");
        selector.setFileSelectionMode(JFileChooser.FILES_ONLY);
        selector.setAcceptAllFileFilterUsed(false);
        selector.setFileFilter(
                new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt")
        );

        int resultado = selector.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivo = selector.getSelectedFile();

            try {
                File archivoCanonico = archivo.getCanonicalFile();
                File directorioCanonico = directorioEjemplos.getCanonicalFile();

                // Comprobamos que el archivo pertenezca directamente a ejemplos.
                if (!archivoCanonico.getParentFile().equals(directorioCanonico)
                        || !archivoCanonico.getName().toLowerCase().endsWith(".txt")) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Solo se pueden cargar archivos .txt de la carpeta ejemplos.",
                            "Archivo no permitido",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                cargarArchivo(archivoCanonico.getPath());

            } catch (IOException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo acceder al archivo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }


    // Cargar archivo utilizando nuestro CargadorTablero
    private void cargarArchivo(String ruta) {

        try {

            CargadorTablero cargador = new CargadorTablero();

            Tablero tablero = cargador.cargar(ruta);

            JuegoVida nuevoJuego = crearJuego(tablero, true);

            establecerNuevoJuego(nuevoJuego);

            JOptionPane.showMessageDialog(
                    this,
                    "Tablero cargado correctamente.\n\n"
                            + "Archivo: "
                            + new File(ruta).getName()
                            + "\nDimensiones: "
                            + tablero.getFilas()
                            + " x "
                            + tablero.getColumnas(),
                    "Carga exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al cargar el archivo:\n"
                            + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // Generar tablero aleatorio
    
    private void generarAleatorio() {

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

        JTextField campoFilas = new JTextField("20");
        JTextField campoColumnas = new JTextField("30");
        JTextField campoProbabilidad = new JTextField("0.3");

        JCheckBox activarEnfermedad = new JCheckBox(
                "Activar células enfermas"
        );

        panel.add(new JLabel("Filas:"));
        panel.add(campoFilas);

        panel.add(new JLabel("Columnas:"));
        panel.add(campoColumnas);

        panel.add(new JLabel("Probabilidad de células vivas (0.0 - 1.0):"));
        panel.add(campoProbabilidad);

        panel.add(new JLabel("Modificador de enfermedad:"));
        panel.add(activarEnfermedad);

        int resultado = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Generar tablero aleatorio",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (resultado == JOptionPane.OK_OPTION) {

            try {

                int filas = Integer.parseInt(campoFilas.getText());
                int columnas = Integer.parseInt(campoColumnas.getText());

                double probabilidad = Double.parseDouble(
                        campoProbabilidad.getText()
                );

                if (filas <= 0 || columnas <= 0
                        || Double.isNaN(probabilidad)
                        || Double.isInfinite(probabilidad)
                        || probabilidad < 0
                        || probabilidad > 1) {

                    throw new IllegalArgumentException(
                            "Los valores ingresados no son válidos."
                    );
                }

                Tablero tablero = new Tablero(filas, columnas);
                Random aleatorio = new Random();

                for (int i = 0; i < filas; i++) {

                    for (int j = 0; j < columnas; j++) {

                        if (aleatorio.nextDouble() < probabilidad) {

                            tablero.getCelda(i, j).cambiarEstado(
                                    new EstadoViva()
                            );
                        }
                    }
                }

                JuegoVida nuevoJuego = crearJuego(
                        tablero,
                        activarEnfermedad.isSelected()
                );

                establecerNuevoJuego(nuevoJuego);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Las filas, columnas y probabilidades "
                        + "deben tener valores numéricos válidos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

            } catch (IllegalArgumentException e) {

                JOptionPane.showMessageDialog(
                        this,
                        e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }




    // Establecer un juego nuevo en la interfaz
    private void establecerNuevoJuego(JuegoVida nuevoJuego) {

        pausar();

        juego = nuevoJuego;

        generacionActual = 0;

        panelTablero.actualizarTablero();

        actualizarEstadisticas();

        ajustarTamanoVentana();
    }


    // Ajustar tamaño según las dimensiones del tablero
    private void ajustarTamanoVentana() {

        Tablero tablero = juego.getTablero();

        int ancho = tablero.getColumnas() * TAMANO_CELDA + 100;

        int alto = tablero.getFilas() * TAMANO_CELDA + 250;

        setSize(
                Math.max(ancho, 600),
                Math.max(alto, 500)
        );

        setLocationRelativeTo(null);
    }


    // Contar células vivas
    private int contarCeldasVivas() {

        int contador = 0;

        Tablero tablero = juego.getTablero();

        for (int i = 0; i < tablero.getFilas(); i++) {

            for (int j = 0; j < tablero.getColumnas(); j++) {

                if (tablero.getCelda(i, j)
                        .getEstado().estaViva()) {

                    contador++;
                }
            }
        }

        return contador;
    }


    // Obtener estadísticas
    private String obtenerEstadisticas() {

        return "Generación: " + generacionActual
                + "  |  Células vivas: " + contarCeldasVivas()
                + "  |  Estado: "
                + (ejecutando ? "Ejecutando" : "Pausado");
    }


    // Actualizar estadísticas
    private void actualizarEstadisticas() {

        etiquetaEstadisticas.setText(
                obtenerEstadisticas()
        );
    }


    // Mostrar información del programa
    private void mostrarAcercaDe() {

        JOptionPane.showMessageDialog(
                this,
                "Juego de la Vida - Conway's Game of Life\n\n"
                        + "Simulador de autómata celular\n"
                        + "Implementación en Java con interfaz gráfica\n\n"
                        + "Trabajo Práctico Especial\n"
                        + "Programación 2",
                "Acerca de",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private JuegoVida crearJuego(
        Tablero tablero,
        boolean activarEnfermedad) {

        JuegoVida nuevoJuego = new JuegoVida(
                tablero,
                new VecindarioSociable()
        );

        if (activarEnfermedad) {

            nuevoJuego.agregarModificador(
                    new ModificadorEnfermedad()
            );
        }

        return nuevoJuego;
    }
    // Mostrar reglas
    private void mostrarReglas() {

        String reglas =
                "REGLAS BÁSICAS:\n"
                        + "• Viva con menos de 2 vecinos: muere.\n"
                        + "• Viva con 2 o 3 vecinos: sobrevive.\n"
                        + "• Viva con más de 3 vecinos: muere.\n"
                        + "• Muerta con 3 vecinos: nace.\n\n"
                        + "ESTADOS ADICIONALES:\n"
                        + "• Enferma: cuenta como viva y luego muere.\n"
                        + "• Latente: cuenta como muerta.\n"
                        + "• Latente con 1 vecino vivo: se vuelve viva.";

        JOptionPane.showMessageDialog(
                this,
                reglas,
                "Reglas del juego",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void mostrarMenuInicial() {
        String[] opciones = {
                "Crear tablero",
                "Cargar ejemplo"
        };

        int opcion = JOptionPane.showOptionDialog(
                this,
                "¿Cómo desea iniciar la simulación?",
                "Juego de la Vida",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (opcion == 0) {
            generarAleatorio();
        } else if (opcion == 1) {
            mostrarDialogoSeleccionArchivo();
        } else {
            dispose();
        }
    }

    // Panel personalizado para dibujar el tablero
    private class PanelTablero extends JPanel {

        public PanelTablero() {

            actualizarTablero();
        }


        // Actualizar dimensiones del panel
        public void actualizarTablero() {

            Tablero tablero = juego.getTablero();

            int ancho = tablero.getColumnas() * TAMANO_CELDA;

            int alto = tablero.getFilas() * TAMANO_CELDA;

            setPreferredSize(
                    new Dimension(ancho, alto)
            );

            revalidate();

            repaint();
        }


        // Dibujar el tablero
        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2d = (Graphics2D) g;

            g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            Tablero tablero = juego.getTablero();

            for (int i = 0; i < tablero.getFilas(); i++) {

                for (int j = 0; j < tablero.getColumnas(); j++) {

                    dibujarCelda(g2d, i, j);
                }
            }
        }


        // Dibujar una celda individual
        private void dibujarCelda(Graphics2D g, int fila, int columna) {

            int x = columna * TAMANO_CELDA;

            int y = fila * TAMANO_CELDA;

            char simbolo = juego.getTablero()
                    .getCelda(fila, columna)
                    .getEstado()
                    .obtenerSimbolo();

            g.setColor(obtenerColor(simbolo));

            g.fillRect(
                    x,
                    y,
                    TAMANO_CELDA,
                    TAMANO_CELDA
            );

            g.setColor(COLOR_GRID);

            g.drawRect(
                    x,
                    y,
                    TAMANO_CELDA,
                    TAMANO_CELDA
            );
        }


        // Obtener color según el estado
        private Color obtenerColor(char simbolo) {

            if (simbolo == 'O') {

                return COLOR_VIVA;

            } else if (simbolo == 'E') {

                return COLOR_ENFERMA;

            } else if (simbolo == 'L') {

                return COLOR_LATENTE;
            }

            return COLOR_MUERTA;
        }
    }
}
