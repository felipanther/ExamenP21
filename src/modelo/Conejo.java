package modelo;

public class Conejo extends Animal {
    private static final double PRECIO_CONSULTA = 18.00;

    public Conejo(String nombre, int edad, double peso, Dueño dueño) {
        super(nombre, edad, peso, dueño);
    }

    @Override
    public String getEspecie() {
        return "Conejo";
    }

    @Override
    protected double getPrecioBaseConsulta() {
        return PRECIO_CONSULTA;
    }
}
