package modelo;

public class Perro extends Animal {
    private static final double PRECIO_CONSULTA = 25.00;
    private static final double PESO_PARA_RECARGO = 25.00;
    private static final double RECARGO_PERRO_GRANDE = 5.00;

    public Perro(String nombre, int edad, double peso, Dueño dueño) {
        super(nombre, edad, peso, dueño);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    protected double getPrecioBaseConsulta() {
        return PRECIO_CONSULTA;
    }

    @Override
    protected double getRecargoConsulta() {
        return getPeso() > PESO_PARA_RECARGO ? RECARGO_PERRO_GRANDE : 0;
    }
}
