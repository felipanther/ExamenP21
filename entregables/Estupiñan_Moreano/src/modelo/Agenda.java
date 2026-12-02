package modelo;

import java.util.ArrayList;

public class Agenda {
    private final String[] turnos = {
        "09:00", "10:00", "11:00", "12:00",
        "13:00", "14:00", "15:00", "16:00"
    };
    private final Animal[] pacientesPorTurno = new Animal[8];
    private final Atencion[] atencionesPorTurno = new Atencion[8];

    public ArrayList<String> getTurnosDisponibles() {
        ArrayList<String> disponibles = new ArrayList<String>();
        for (int i = 0; i < turnos.length; i++) {
            if (pacientesPorTurno[i] == null) {
                disponibles.add(turnos[i]);
            }
        }
        return disponibles;
    }

    public boolean asignarTurno(String hora, Animal paciente) {
        int indice = buscarTurno(hora);
        if (indice == -1 || paciente == null || pacientesPorTurno[indice] != null) {
            return false;
        }
        if (getTurnoDePaciente(paciente) != null) {
            return false;
        }
        pacientesPorTurno[indice] = paciente;
        return true;
    }

    public Atencion registrarAtencion(String hora) {
        return registrarAtencion(hora, 0);
    }

    public Atencion registrarAtencion(String hora, int cantidadVacunas) {
        return registrarAtencion(hora, true, cantidadVacunas);
    }

    public Atencion registrarAtencion(String hora, boolean consultaIncluida, int cantidadVacunas) {
        int indice = buscarTurno(hora);
        if (indice == -1 || pacientesPorTurno[indice] == null) {
            throw new IllegalArgumentException("No hay un paciente asignado a ese turno.");
        }
        if (atencionesPorTurno[indice] != null) {
            throw new IllegalArgumentException("Ese turno ya fue atendido.");
        }
        Atencion atencion = new Atencion(pacientesPorTurno[indice], consultaIncluida, cantidadVacunas);
        atencionesPorTurno[indice] = atencion;
        return atencion;
    }

    public String getTurnoDePaciente(Animal paciente) {
        if (paciente == null) {
            return null;
        }
        for (int i = 0; i < pacientesPorTurno.length; i++) {
            if (pacientesPorTurno[i] == paciente) {
                return turnos[i];
            }
        }
        return null;
    }

    public boolean tieneAtencion(String hora) {
        int indice = buscarTurno(hora);
        return indice != -1 && atencionesPorTurno[indice] != null;
    }

    public ArrayList<Atencion> getAtenciones() {
        ArrayList<Atencion> atenciones = new ArrayList<Atencion>();
        for (Atencion atencion : atencionesPorTurno) {
            if (atencion != null) {
                atenciones.add(atencion);
            }
        }
        return atenciones;
    }

    public double getTotalRecaudado() {
        double total = 0;
        for (Atencion atencion : getAtenciones()) {
            total += atencion.getTotal();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int contarAtencionesPorEspecie(String especie) {
        int cantidad = 0;
        if (especie == null) {
            return cantidad;
        }
        for (Atencion atencion : getAtenciones()) {
            if (atencion.getPaciente().getEspecie().equalsIgnoreCase(especie.trim())) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public int getTotalVacunas() {
        int total = 0;
        for (Atencion atencion : getAtenciones()) {
            total += atencion.getCantidadVacunas();
        }
        return total;
    }

    private int buscarTurno(String hora) {
        if (hora == null) {
            return -1;
        }
        for (int i = 0; i < turnos.length; i++) {
            if (turnos[i].equals(hora.trim())) {
                return i;
            }
        }
        return -1;
    }
}
