package modelo;

public interface EstadoCelda {
    EstadoCelda siguienteEstado(int vecinosVivos);
    boolean estaViva();
    boolean puedeEnfermarse();
    char obtenerSimbolo();
}
