package modelo;

public class Atencion {
    private final Animal paciente;
    private final boolean consultaIncluida;
    private final int cantidadVacunas;
    private final double valorConsulta;
    private final double valorVacunas;

    public Atencion(Animal paciente) {
        this(paciente, true, 0);
    }

    public Atencion(Animal paciente, int cantidadVacunas) {
        this(paciente, true, cantidadVacunas);
    }

    public Atencion(Animal paciente, boolean consultaIncluida, int cantidadVacunas) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo.");
        }
        this.paciente = paciente;
        this.consultaIncluida = consultaIncluida;
        this.cantidadVacunas = cantidadVacunas;
        this.valorConsulta = consultaIncluida ? paciente.calcularConsulta() : 0;
        this.valorVacunas = new Vacuna().calcularCosto(cantidadVacunas);
        if (!consultaIncluida && cantidadVacunas == 0) {
            throw new IllegalArgumentException("La atención debe incluir una consulta o al menos una vacuna.");
        }
    }

    public boolean isConsultaIncluida() {
        return consultaIncluida;
    }

    public Animal getPaciente() {
        return paciente;
    }

    public int getCantidadVacunas() {
        return cantidadVacunas;
    }

    public double getValorConsulta() {
        return valorConsulta;
    }

    public double getValorVacunas() {
        return valorVacunas;
    }

    public double getTotal() {
        return Math.round((valorConsulta + valorVacunas) * 100.0) / 100.0;
    }
}
