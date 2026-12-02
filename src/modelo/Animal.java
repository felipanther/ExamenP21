package modelo;

public abstract class Animal {
    private String nombre;
    private int edad;
    private double peso;
    private int numFicha;
    private Dueño dueño;

    public Animal(String nombre, int edad, double peso, Dueño dueño) {
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setDueño(dueño);
    }

    public abstract String getEspecie();

    protected abstract double getPrecioBaseConsulta();

    protected double getRecargoConsulta() {
        return 0;
    }

    public double calcularConsulta() {
        double valor = getPrecioBaseConsulta() + getRecargoConsulta();
        if (edad >= 10) {
            valor *= 0.85;
        }
        return redondear(valor);
    }

    protected double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del paciente no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0 || Double.isNaN(peso) || Double.isInfinite(peso)) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.peso = peso;
    }

    public int getNumFicha() {
        return numFicha;
    }

    void asignarNumFicha(int numFicha) {
        if (numFicha <= 0 || this.numFicha != 0) {
            throw new IllegalArgumentException("El número de ficha no es válido.");
        }
        this.numFicha = numFicha;
    }

    public Dueño getDueño() {
        return dueño;
    }

    public void setDueño(Dueño dueño) {
        if (dueño == null) {
            throw new IllegalArgumentException("El paciente debe tener un dueño.");
        }
        this.dueño = dueño;
    }

    @Override
    public String toString() {
        return "Ficha " + numFicha + " - " + nombre + " (" + getEspecie() + ")";
    }
}
