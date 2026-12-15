package modificadores;

import java.util.Random;

import modelo.EstadoCelda;
import modelo.EstadoEnferma;

/**
 * Modificador que introduce la posibilidad de que una celda viva
 * contraiga una enfermedad.
 *
 * Se aplica sobre el estado propuesto por las reglas base: si la
 * celda era viva y iba a seguir siendo susceptible de enfermarse
 * (es decir, habría sobrevivido), existe una probabilidad del 25%
 * de que pase a estar enferma en lugar de continuar viva.
 */
public class ModificadorEnfermedad implements Modificador {

    private Random aleatorio;

    public ModificadorEnfermedad() {
        aleatorio = new Random();
    }

    @Override
    public EstadoCelda aplicar(EstadoCelda estadoActual, EstadoCelda siguienteEstado, int vecinosVivos) {

        // Solo puede enfermarse una célula viva
        // que normalmente habría sobrevivido.
        if (estadoActual.puedeEnfermarse() && siguienteEstado.puedeEnfermarse()) {

            int numero = aleatorio.nextInt(100);

            if (numero < 25) {
                return new EstadoEnferma();
            }
        }

        return siguienteEstado;
    }
}