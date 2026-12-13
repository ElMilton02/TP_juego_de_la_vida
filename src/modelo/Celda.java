package modelo;

public class Celda {

    private EstadoCelda estado;

    public Celda(EstadoCelda estadoInicial) {
        this.estado = estadoInicial;
    }

    public EstadoCelda getEstado() {
        return estado;
    }

    public void cambiarEstado(EstadoCelda nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public EstadoCelda calcularSiguienteEstado(int vecinosVivos) {
        return estado.siguienteEstado(vecinosVivos);
    }

    public boolean cambioEstado(EstadoCelda siguienteEstado) {
        return !estado.getClass().equals(siguienteEstado.getClass());
    }
}
