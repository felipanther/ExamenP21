package modelo;

public class Gato extends Animal {
    private static final double PRECIO_CONSULTA = 20.00;

    public Gato(String nombre, int edad, double peso, Dueño dueño) {
        super(nombre, edad, peso, dueño);
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }

    @Override
    protected double getPrecioBaseConsulta() {
        return PRECIO_CONSULTA;
    }
}
