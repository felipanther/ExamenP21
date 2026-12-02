package interfaz;

import modelo.Animal;
import modelo.Atencion;
import modelo.Clinica;
import modelo.Dueño;
import modelo.GestionPacientes;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

public class InterfazClinica extends JFrame {
    private final Clinica clinica;
    private final GestionPacientes gestion;

    private final JComboBox<Dueño> dueñosMascota = new JComboBox<Dueño>();
    private final JComboBox<Dueño> dueñosTratamiento = new JComboBox<Dueño>();
    private final JComboBox<Animal> mascotasTratamiento = new JComboBox<Animal>();
    private final JComboBox<String> turnosDisponibles = new JComboBox<String>();
    private final JComboBox<String> tipoTratamiento =
            new JComboBox<String>(new String[]{"Solo consulta", "Solo vacuna", "Consulta y vacuna"});
    private final JComboBox<String> especies =
            new JComboBox<String>(new String[]{"Perro", "Gato", "Conejo", "Exótico"});

    private final JTextField nombreDueño = new JTextField();
    private final JTextField telefonoDueño = new JTextField();
    private final JTextField nombreMascota = new JTextField();
    private final JTextField edadMascota = new JTextField();
    private final JTextField pesoMascota = new JTextField();
    private final JTextField numeroFichaTurno = new JTextField();
    private final JSpinner cantidadVacunas = new JSpinner(new SpinnerNumberModel(1, 1, 3, 1));
    private final JTextArea resumen = new JTextArea();
    private final JTextArea listaTurnos = new JTextArea();

    public InterfazClinica() {
        clinica = new Clinica();
        gestion = clinica.getGestionPacientes();
        setTitle("Clínica Veterinaria San Roque");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 540);
        setLocationRelativeTo(null);

        JTabbedPane pestañas = new JTabbedPane();
        pestañas.addTab("Registrar dueño", crearPanelDueño());
        pestañas.addTab("Registrar mascota", crearPanelMascota());
        pestañas.addTab("Asignar turno", crearPanelTurnos());
        pestañas.addTab("Tratamiento", crearPanelTratamiento());
        pestañas.addTab("Información del día", crearPanelResumen());
        add(pestañas);

        actualizarDueños();
        actualizarTurnos();
        actualizarResumen();
    }

    private JPanel crearPanelDueño() {
        JPanel formulario = crearFormulario();
        agregarCampo(formulario, "Nombre del dueño:", nombreDueño);
        agregarCampo(formulario, "Teléfono:", telefonoDueño);

        JButton registrar = new JButton("Registrar dueño");
        registrar.addActionListener(evento -> registrarDueño());
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(formulario, BorderLayout.NORTH);
        panel.add(registrar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelMascota() {
        JPanel formulario = crearFormulario();
        agregarCampo(formulario, "Dueño registrado:", dueñosMascota);
        agregarCampo(formulario, "Nombre de la mascota:", nombreMascota);
        agregarCampo(formulario, "Especie:", especies);
        agregarCampo(formulario, "Edad en años (0 o más):", edadMascota);
        agregarCampo(formulario, "Peso en kg (mayor que 0):", pesoMascota);

        JButton registrar = new JButton("Registrar mascota");
        registrar.addActionListener(evento -> registrarMascota());
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(formulario, BorderLayout.NORTH);
        panel.add(registrar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelTurnos() {
        JPanel formulario = crearFormulario();
        agregarCampo(formulario, "Número de ficha:", numeroFichaTurno);
        agregarCampo(formulario, "Turno disponible:", turnosDisponibles);

        JButton asignar = new JButton("Asignar turno");
        asignar.addActionListener(evento -> asignarTurno());
        listaTurnos.setEditable(false);
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(formulario, BorderLayout.NORTH);
        panel.add(new JScrollPane(listaTurnos), BorderLayout.CENTER);
        panel.add(asignar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelTratamiento() {
        JPanel formulario = crearFormulario();
        agregarCampo(formulario, "Dueño:", dueñosTratamiento);
        agregarCampo(formulario, "Mascota registrada:", mascotasTratamiento);
        agregarCampo(formulario, "Tipo de tratamiento:", tipoTratamiento);
        agregarCampo(formulario, "Cantidad de vacunas (1 a 3):", cantidadVacunas);

        dueñosTratamiento.addActionListener(evento -> actualizarMascotasTratamiento());
        tipoTratamiento.addActionListener(evento -> actualizarControlVacunas());

        JButton registrar = new JButton("Registrar tratamiento y cobro");
        registrar.addActionListener(evento -> registrarTratamiento());
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(formulario, BorderLayout.NORTH);
        panel.add(registrar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelResumen() {
        resumen.setEditable(false);
        JButton actualizar = new JButton("Actualizar información");
        actualizar.addActionListener(evento -> actualizarResumen());
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(resumen), BorderLayout.CENTER);
        panel.add(actualizar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearFormulario() {
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        return formulario;
    }

    private void agregarCampo(JPanel formulario, String etiqueta, java.awt.Component campo) {
        formulario.add(new JLabel(etiqueta));
        formulario.add(campo);
    }

    private void registrarDueño() {
        try {
            Dueño dueño = gestion.agregarDueño(nombreDueño.getText(), telefonoDueño.getText());
            actualizarDueños();
            nombreDueño.setText("");
            telefonoDueño.setText("");
            JOptionPane.showMessageDialog(this, "Dueño registrado: " + dueño.getNombre());
        } catch (IllegalArgumentException error) {
            mostrarError(error.getMessage());
        }
    }

    private void registrarMascota() {
        Dueño dueño = (Dueño) dueñosMascota.getSelectedItem();
        if (dueño == null) {
            mostrarError("Primero registre o seleccione un dueño.");
            return;
        }

        String especie = (String) especies.getSelectedItem();
        if ("Exótico".equals(especie)) {
            int opcion = JOptionPane.showConfirmDialog(
                    this,
                    "Los animales exóticos se derivan a un especialista y no se registran en la clínica.\n¿Desea derivar este caso?",
                    "Derivar a especialista",
                    JOptionPane.YES_NO_OPTION);
            if (opcion == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "Caso derivado a un especialista en animales exóticos.");
            }
            return;
        }

        try {
            int edad = Integer.parseInt(edadMascota.getText().trim());
            double peso = Double.parseDouble(pesoMascota.getText().trim().replace(',', '.'));
            Animal paciente = gestion.agregarPaciente(
                    nombreMascota.getText(),
                    edad,
                    peso,
                    dueño,
                    especie);
            nombreMascota.setText("");
            edadMascota.setText("");
            pesoMascota.setText("");
            actualizarResumen();
            JOptionPane.showMessageDialog(
                    this,
                    "Mascota registrada. Número de ficha: " + paciente.getNumFicha());
        } catch (NumberFormatException error) {
            mostrarError("La edad debe ser un número entero y el peso un número válido.");
        } catch (IllegalArgumentException error) {
            mostrarError(error.getMessage());
        }
    }

    private void asignarTurno() {
        String hora = (String) turnosDisponibles.getSelectedItem();
        if (hora == null) {
            mostrarError("No hay turnos disponibles.");
            return;
        }
        try {
            int ficha = Integer.parseInt(numeroFichaTurno.getText().trim());
            Animal paciente = gestion.buscarPorFicha(ficha);
            if (paciente == null) {
                mostrarError("No existe un paciente con la ficha " + ficha + ".");
                return;
            }
            if (!clinica.getAgenda().asignarTurno(hora, paciente)) {
                mostrarError("No se pudo asignar el turno. Verifique la ficha y el horario.");
                return;
            }
            numeroFichaTurno.setText("");
            actualizarTurnos();
            JOptionPane.showMessageDialog(
                    this,
                    paciente.getNombre() + " (ficha " + paciente.getNumFicha() + ") tiene el turno de las " + hora + ".");
        } catch (NumberFormatException error) {
            mostrarError("Ingrese un número de ficha válido.");
        }
    }

    private void registrarTratamiento() {
        Dueño dueño = (Dueño) dueñosTratamiento.getSelectedItem();
        Animal paciente = (Animal) mascotasTratamiento.getSelectedItem();
        if (dueño == null || paciente == null) {
            mostrarError("Seleccione un dueño y una mascota registrada.");
            return;
        }

        String turno = clinica.getAgenda().getTurnoDePaciente(paciente);
        if (turno == null) {
            mostrarError("El paciente no existe en la agenda. Asigne primero un turno usando su número de ficha.");
            return;
        }
        if (clinica.getAgenda().tieneAtencion(turno)) {
            mostrarError("Este paciente ya tiene una atención registrada para su turno.");
            return;
        }

        String tipo = (String) tipoTratamiento.getSelectedItem();
        boolean incluyeConsulta = !"Solo vacuna".equals(tipo);
        int vacunas = "Solo consulta".equals(tipo) ? 0 : (Integer) cantidadVacunas.getValue();

        try {
            Atencion atencion = clinica.getAgenda().registrarAtencion(turno, incluyeConsulta, vacunas);
            actualizarResumen();
            actualizarTurnos();
            JOptionPane.showMessageDialog(
                    this,
                    "Tratamiento registrado para " + paciente.getNombre()
                            + "\nConsulta: $" + String.format("%.2f", atencion.getValorConsulta())
                            + "\nVacunas: $" + String.format("%.2f", atencion.getValorVacunas())
                            + "\nTotal: $" + String.format("%.2f", atencion.getTotal()));
        } catch (IllegalArgumentException error) {
            mostrarError(error.getMessage());
        }
    }

    private void actualizarDueños() {
        Dueño seleccionadoMascota = (Dueño) dueñosMascota.getSelectedItem();
        Dueño seleccionadoTratamiento = (Dueño) dueñosTratamiento.getSelectedItem();
        dueñosMascota.removeAllItems();
        dueñosTratamiento.removeAllItems();
        for (Dueño dueño : gestion.getDueños()) {
            dueñosMascota.addItem(dueño);
            dueñosTratamiento.addItem(dueño);
        }
        seleccionarDueño(dueñosMascota, seleccionadoMascota);
        seleccionarDueño(dueñosTratamiento, seleccionadoTratamiento);
        actualizarMascotasTratamiento();
    }

    private void seleccionarDueño(JComboBox<Dueño> combo, Dueño seleccionado) {
        if (seleccionado == null) {
            return;
        }
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i) == seleccionado) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void actualizarMascotasTratamiento() {
        Dueño dueño = (Dueño) dueñosTratamiento.getSelectedItem();
        mascotasTratamiento.removeAllItems();
        for (Animal paciente : gestion.buscarPorDueño(dueño)) {
            mascotasTratamiento.addItem(paciente);
        }
    }

    private void actualizarControlVacunas() {
        cantidadVacunas.setEnabled(!"Solo consulta".equals(tipoTratamiento.getSelectedItem()));
    }

    private void actualizarTurnos() {
        String seleccionado = (String) turnosDisponibles.getSelectedItem();
        turnosDisponibles.removeAllItems();
        boolean conservaSeleccion = false;
        for (String hora : clinica.getAgenda().getTurnosDisponibles()) {
            turnosDisponibles.addItem(hora);
            if (hora.equals(seleccionado)) {
                conservaSeleccion = true;
            }
        }
        if (conservaSeleccion) {
            turnosDisponibles.setSelectedItem(seleccionado);
        }

        StringBuilder texto = new StringBuilder("Estado de los turnos (09:00 a 17:00):\n\n");
        for (int hora = 9; hora <= 16; hora++) {
            String formatoHora = String.format("%02d:00", hora);
            Animal paciente = buscarPacienteEnTurno(formatoHora);
            if (paciente == null) {
                texto.append(formatoHora).append(" - Libre\n");
            } else {
                texto.append(formatoHora)
                        .append(" - Ocupado: ficha ")
                        .append(paciente.getNumFicha())
                        .append(" - ")
                        .append(paciente.getNombre());
                if (clinica.getAgenda().tieneAtencion(formatoHora)) {
                    texto.append(" (atendido)");
                }
                texto.append('\n');
            }
        }
        listaTurnos.setText(texto.toString());
    }

    private Animal buscarPacienteEnTurno(String hora) {
        for (Atencion atencion : clinica.getAgenda().getAtenciones()) {
            if (hora.equals(clinica.getAgenda().getTurnoDePaciente(atencion.getPaciente()))) {
                return atencion.getPaciente();
            }
        }
        for (Animal paciente : gestion.getPacientes()) {
            if (hora.equals(clinica.getAgenda().getTurnoDePaciente(paciente))) {
                return paciente;
            }
        }
        return null;
    }

    private void actualizarResumen() {
        ArrayList<Atencion> atenciones = clinica.getAgenda().getAtenciones();
        StringBuilder texto = new StringBuilder();
        texto.append("INFORMACIÓN DEL DÍA\n\n");
        texto.append("Recaudación total: $")
                .append(String.format("%.2f", clinica.getAgenda().getTotalRecaudado()))
                .append('\n');
        texto.append("Atenciones realizadas: ").append(atenciones.size()).append('\n');
        texto.append("Perros atendidos: ")
                .append(clinica.getAgenda().contarAtencionesPorEspecie("Perro")).append('\n');
        texto.append("Gatos atendidos: ")
                .append(clinica.getAgenda().contarAtencionesPorEspecie("Gato")).append('\n');
        texto.append("Conejos atendidos: ")
                .append(clinica.getAgenda().contarAtencionesPorEspecie("Conejo")).append('\n');
        texto.append("Vacunas aplicadas: ").append(clinica.getAgenda().getTotalVacunas()).append("\n\n");
        texto.append("Pacientes atendidos:\n");
        if (atenciones.isEmpty()) {
            texto.append("Todavía no hay atenciones registradas.");
        } else {
            for (Atencion atencion : atenciones) {
                Animal paciente = atencion.getPaciente();
                texto.append("Ficha ").append(paciente.getNumFicha())
                        .append(" - ").append(paciente.getNombre())
                        .append(" (").append(paciente.getEspecie()).append("), dueño: ")
                        .append(paciente.getDueño().getNombre())
                        .append(", total: $").append(String.format("%.2f", atencion.getTotal()))
                        .append('\n');
            }
        }
        resumen.setText(texto.toString());
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Revisar datos", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfazClinica().setVisible(true));
    }
}
