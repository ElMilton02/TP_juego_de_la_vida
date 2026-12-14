package modificadores;

import java.util.Random;

import modelo.EstadoCelda;
import modelo.EstadoEnferma;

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