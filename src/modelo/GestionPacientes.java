package modelo;

import java.util.ArrayList;

public class GestionPacientes {
    private final ArrayList<Animal> pacientes;
    private final ArrayList<Dueño> dueños;
    private final NumeroFicha generadorFichas;

    public GestionPacientes() {
        pacientes = new ArrayList<Animal>();
        dueños = new ArrayList<Dueño>();
        generadorFichas = new NumeroFicha();
    }

    public Dueño agregarDueño(String nombre, String telefono) {
        Dueño dueño = buscarDueñoPorTelefono(telefono);
        if (dueño != null) {
            throw new IllegalArgumentException("Ese teléfono ya está registrado para " + dueño.getNombre() + ".");
        }
        dueño = new Dueño(nombre, telefono);
        dueños.add(dueño);
        return dueño;
    }

    public Dueño buscarDueñoPorTelefono(String telefono) {
        if (telefono == null) {
            return null;
        }
        for (Dueño dueño : dueños) {
            if (dueño.getTelefono().equals(telefono.trim())) {
                return dueño;
            }
        }
        return null;
    }

    public ArrayList<Dueño> getDueños() {
        return new ArrayList<Dueño>(dueños);
    }

    public Animal agregarPaciente(Animal paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo.");
        }
        if (!dueños.contains(paciente.getDueño())) {
            dueños.add(paciente.getDueño());
        }
        paciente.asignarNumFicha(generadorFichas.generarNumero());
        pacientes.add(paciente);
        return paciente;
    }

    public Animal agregarPaciente(String nombre, int edad, double peso, Dueño dueño, String especie) {
        Animal paciente;
        if ("perro".equalsIgnoreCase(especie)) {
            paciente = new Perro(nombre, edad, peso, dueño);
        } else if ("gato".equalsIgnoreCase(especie)) {
            paciente = new Gato(nombre, edad, peso, dueño);
        } else if ("conejo".equalsIgnoreCase(especie)) {
            paciente = new Conejo(nombre, edad, peso, dueño);
        } else {
            throw new IllegalArgumentException("Solo se registran perros, gatos y conejos.");
        }
        return agregarPaciente(paciente);
    }

    public Animal buscarPorFicha(int numFicha) {
        for (Animal paciente : pacientes) {
            if (paciente.getNumFicha() == numFicha) {
                return paciente;
            }
        }
        return null;
    }

    public ArrayList<Animal> buscarPorDueño(String nombreDueño) {
        ArrayList<Animal> encontrados = new ArrayList<Animal>();
        if (nombreDueño == null) {
            return encontrados;
        }
        for (Animal paciente : pacientes) {
            if (paciente.getDueño().getNombre().equalsIgnoreCase(nombreDueño.trim())) {
                encontrados.add(paciente);
            }
        }
        return encontrados;
    }

    public ArrayList<Animal> buscarPorDueño(Dueño dueño) {
        ArrayList<Animal> encontrados = new ArrayList<Animal>();
        if (dueño == null) {
            return encontrados;
        }
        for (Animal paciente : pacientes) {
            if (paciente.getDueño() == dueño) {
                encontrados.add(paciente);
            }
        }
        return encontrados;
    }

    public ArrayList<Animal> getPacientes() {
        return new ArrayList<Animal>(pacientes);
    }

    public void cargarPacientesIniciales() {
        Dueño andres = new Dueño("Andrés Mora", "0991234567");
        Dueño carla = new Dueño("Carla Vega", "0987654321");
        Dueño pedro = new Dueño("Pedro Ruiz", "0975551234");

        dueños.add(andres);
        dueños.add(carla);
        dueños.add(pedro);
        agregarPaciente(new Perro("Firulais", 12, 30, andres));
        agregarPaciente(new Gato("Misha", 3, 4.5, carla));
        agregarPaciente(new Conejo("Tambor", 2, 1.8, carla));
        agregarPaciente(new Perro("Rocky", 4, 12, pedro));
    }
}
