package modelo;

public class Clinica {
    private final GestionPacientes gestionPacientes;
    private final Agenda agenda;
    private final Usuario usuario;

    public Clinica() {
        gestionPacientes = new GestionPacientes();
        gestionPacientes.cargarPacientesIniciales();
        agenda = new Agenda();
        usuario = new Usuario("Valeria", "Recepción");
    }

    public GestionPacientes getGestionPacientes() {
        return gestionPacientes;
    }

    public Agenda getAgenda() {
        return agenda;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}
