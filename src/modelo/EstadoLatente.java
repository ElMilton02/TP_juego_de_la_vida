package modelo;

public class EstadoLatente implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {

        if (vecinosVivos == 1) {
            return new EstadoViva();
        }

        return new EstadoLatente();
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
        return 'L';
    }
}