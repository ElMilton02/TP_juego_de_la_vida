package modificadores;

import modelo.EstadoCelda;

public interface Modificador {

    EstadoCelda aplicar(
            EstadoCelda estadoActual,
            EstadoCelda siguienteEstado,
            int vecinosVivos
    );
}