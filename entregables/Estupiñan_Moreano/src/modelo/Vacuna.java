package modelo;

public class Vacuna {
    private static final double PRECIO = 12.00;

    public double calcularCosto(int cantidad) {
        if (cantidad < 0 || cantidad > 3) {
            throw new IllegalArgumentException("Se pueden registrar de cero a tres vacunas.");
        }
        return cantidad * PRECIO;
    }

    public double getPrecio() {
        return PRECIO;
    }
}
