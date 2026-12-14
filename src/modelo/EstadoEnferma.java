package modelo;

public class EstadoEnferma implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {
        return new EstadoMuerta();
    }

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public boolean puedeEnfermarse() {
        return false;
    }

    @Override
    public char obtenerSimbolo() {
        return 'E';
    }
}