package modelo;

public class NumeroFicha {
    private int siguienteNumero;

    public NumeroFicha() {
        siguienteNumero = 1;
    }

    public int generarNumero() {
        return siguienteNumero++;
    }
}
