# Juego de la Vida

Implementación en Java del autómata celular de John Conway, con extensiones que incorporan estados adicionales y nuevas reglas de evolución.

Trabajo Práctico Especial (modalidad libre) de **Programación 2** — TUDAI.


## Descripción

Este proyecto implementa una simulación del Juego de la Vida de Conway, en la que una población de células, ubicadas en un tablero de `n x m`, evoluciona a través de generaciones siguiendo determinadas reglas.

La aplicación cuenta con soporte para múltiples estados de células y dos interfaces de usuario: una interfaz de línea de comandos (CLI) y una interfaz gráfica (GUI).

El diseño orientado a objetos separa las responsabilidades del sistema y permite extender el comportamiento del juego mediante nuevos estados y modificadores, sin modificar el código existente.

### Características principales

- Simulación del Juego de la Vida clásico.
- Estados extendidos: célula Enferma y célula Latente.
- Interfaz de línea de comandos (CLI).
- Interfaz gráfica (GUI) desarrollada con Java Swing.
- Carga de configuraciones desde archivos.
- Generación de tableros aleatorios.
- Detección automática de estabilización.
- Control de velocidad de simulación.
- Activación o desactivación del modificador de enfermedad.
- Manejo de errores: archivo inexistente, formato inválido y parámetros inválidos.

## Reglas del Juego

### Reglas básicas

**Célula Viva (`O`)**

- Con menos de 2 vecinos vivos → muere por soledad.
- Con 2 o 3 vecinos vivos → sobrevive.
- Con más de 3 vecinos vivos → muere por sobrepoblación.

**Célula Muerta (`.`)**

- Con exactamente 3 vecinos vivos → revive.
- Con cualquier otro número → permanece muerta.

### Estados adicionales

**Célula Enferma (`E`)**

- Se considera viva al contar los vecinos.
- Una célula viva tiene un 25 % de probabilidad de enfermarse cuando sobrevive, si el modificador de enfermedad está activado.
- Una célula enferma muere en la siguiente generación.

**Célula Latente (`L`)**

- Se considera muerta al contar los vecinos.
- Con exactamente 1 vecino vivo → revive.
- Con cualquier otro número → permanece latente.

### Paso de una generación

1. Si no hubo cambios respecto de la generación anterior en todo el tablero, la simulación se detiene.
2. Se calcula el próximo estado de **todas** las células usando el estado actual del tablero (ninguna célula se actualiza en el momento).
3. Una vez calculados todos los nuevos estados, se actualiza el tablero completo con la nueva generación.

## Estructura del Proyecto

El código fuente se encuentra organizado dentro de la carpeta `src/`.

```text
TP_juego_de_la_vida/
├── src/
│   ├── modelo/
│   │   ├── Celda.java
│   │   ├── EstadoCelda.java
│   │   ├── EstadoViva.java
│   │   ├── EstadoMuerta.java
│   │   ├── EstadoEnferma.java
│   │   ├── EstadoLatente.java
│   │   └── Tablero.java
│   │
│   ├── vecindario/
│   │   ├── Vecindario.java
│   │   └── VecindarioSociable.java
│   │
│   ├── juego/
│   │   └── JuegoVida.java
│   │
│   ├── modificadores/
│   │   ├── Modificador.java
│   │   └── ModificadorEnfermedad.java
│   │
│   ├── presentacion/
│   │   ├── InterfazConsola.java
│   │   └── InterfazGrafica.java
│   │
│   ├── inicializacion/
│   │   └── CargadorTablero.java
│   │
│   └── Main.java
│
└── ejemplos/
    ├── tablero1.txt
    ├── tablero2.txt
    └── tablero3.txt
```

## Requisitos

- Java JDK 8 o superior.
- No se requieren dependencias externas.

## Compilación

Desde la carpeta principal del proyecto.

PowerShell (Windows):

```powershell
javac -d bin (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName)
```

Linux / macOS:

```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
```

Este comando compila los archivos Java y coloca las clases generadas dentro de la carpeta `bin/`.

## Ejecución

```powershell
java -cp bin Main
```

Al ejecutarlo, se presenta un menú inicial que permite seleccionar entre:

- **Consola:** ejecuta el juego mediante una interfaz de texto.
- **Interfaz gráfica:** abre la aplicación visual.

También se puede abrir el proyecto en un IDE y ejecutar la clase `Main`.

## Formato de Archivos

Los archivos de configuración permiten cargar tableros previamente definidos. Son archivos de texto plano con el siguiente formato:

```text
<filas> <columnas>
<línea 1>
<línea 2>
...
<línea N>
```

Cada carácter representa el estado de una célula:

| Símbolo | Estado |
|---|---|
| `.` | Célula muerta |
| `O` | Célula viva |
| `E` | Célula enferma |
| `L` | Célula latente |

Por ejemplo:

```text
5 5
.....
..O..
..O..
..O..
.....
```

Si el archivo no existe, las dimensiones no coinciden con el contenido o aparece un símbolo desconocido, el programa informa el error y no inicia la simulación.

## Archivos de Ejemplo Incluidos

El proyecto incluye diferentes configuraciones para probar el funcionamiento del juego:

- `ejemplos/tablero1.txt`
- `ejemplos/tablero2.txt`
- `ejemplos/tablero3.txt`

Estos archivos pueden cargarse desde las opciones disponibles en las interfaces del programa.

## Diseño

### Decisiones de diseño

- **Separación modelo / presentación:** las reglas viven en `modelo`, `juego` y `modificadores`; las interfaces de consola y gráfica solo muestran el tablero y delegan las acciones.
- **Polimorfismo y delegación (patrón State):** cada `Celda` delega en su `EstadoCelda` el cálculo del próximo estado, por lo que no hay condicionales por tipo de estado.
- **Extensión sin modificación:** `EstadoEnferma` y `EstadoLatente` se agregaron como nuevas clases de estado, sin modificar las clases de la solución original.
- **Cálculo en dos fases:** se calcula el próximo estado de todas las celdas con la generación actual y recién después se actualiza el tablero, para que el orden de recorrido no afecte el resultado.
- **Principios SOLID:**
  - *Responsabilidad única:* cada paquete y clase cumple una sola función (vecindario, modificadores, carga de archivos, presentación).
  - *Abierto/cerrado:* nuevos estados, vecindarios o modificadores se agregan sin tocar el código existente.
  - *Inversión de dependencias:* `JuegoVida` y `Tablero` dependen de abstracciones (`EstadoCelda`, `Vecindario`, `Modificador`) y no de implementaciones concretas.

## Cómo extender el juego

### Agregar un nuevo estado de celda

1. Crear una clase en `modelo` que extienda `EstadoCelda` e implemente su próximo estado y si cuenta como viva.
2. Asociar un símbolo al nuevo estado en `CargadorTablero` para poder usarlo en archivos.
3. (Opcional) Agregar su representación visual en `InterfazConsola` e `InterfazGrafica`.

No es necesario modificar los estados existentes.

### Agregar un nuevo modificador

1. Crear una clase en `modificadores` que implemente `Modificador`.
2. Registrarla en `JuegoVida`.

### Cambiar las reglas de vecindad

Crear una nueva clase en `vecindario` que implemente `Vecindario` (por ejemplo, un tablero toroidal donde los bordes se conectan) y utilizarla al crear el juego.

### Agregar una nueva interfaz

Crear una nueva clase en `presentacion` que utilice `JuegoVida` y `Tablero` sin modificar el modelo.