package modelo;

public class EstadoMuerta implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {

        if (vecinosVivos == 3) {
            return new EstadoViva();
        }

        return new EstadoMuerta();
    }

    @Override
    public boolean estaViva() {
        return false;
    }

    @Override
    public boolean puedeEnfermarse() {
        return false;
    }

    @Override
    public char obtenerSimbolo() {
        return '.';
    }
}