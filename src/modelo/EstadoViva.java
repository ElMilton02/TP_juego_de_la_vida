package modelo;

public class EstadoViva implements EstadoCelda {

    @Override
    public EstadoCelda siguienteEstado(int vecinosVivos) {

        if (vecinosVivos < 2 || vecinosVivos > 3) {
            return new EstadoMuerta();
        }

        return new EstadoViva();
    }

    @Override
    public boolean estaViva() {
        return true;
    }

    @Override
    public boolean puedeEnfermarse() {
        return true;
    }

    @Override
    public char obtenerSimbolo() {
        return 'O';
    }
}