package hospital;

import hospital.modelo.*;
import hospital.empleado.*;
import javax.swing.JOptionPane;
import java.util.List;

public class Procesos {

    private ModeloDatos datos;

    public Procesos() {
        datos = new ModeloDatos();
        presentarMenuOpciones();
    }

    public static void main(String[] args) {
        new Procesos();
    }

    private void presentarMenuOpciones() {
        String menu = "MENU HOSPITAL\n"
                + "1. Registrar Paciente\n"
                + "2. Registrar Empleado\n"
                + "3. Registrar Médico\n"
                + "4. Agendar Cita Médica\n"
                + "5. Imprimir Información\n"
                + "6. Salir\n"
                + "Ingrese una opción:";

        int opcion = 0;

        do {
            try {
                String entrada = JOptionPane.showInputDialog(menu);
                if (entrada == null) { // usuario canceló
                    opcion = 6;
                } else {
                    opcion = Integer.parseInt(entrada.trim());
                }

                switch (opcion) {
                    case 1 -> registrarPaciente();
                    case 2 -> registrarEmpleado();
                    case 3 -> registrarMedico();
                    case 4 -> agendarCita();
                    case 5 -> imprimirInformacion();
                    case 6 -> JOptionPane.showMessageDialog(null, "✅ El sistema ha terminado!");
                    default -> JOptionPane.showMessageDialog(null, "⚠️ Opción no válida, intente nuevamente");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un número válido");
            }
        } while (opcion != 6);
    }

    // ---------------------------------------------------
    // MÉTODOS DE REGISTRO
    // ---------------------------------------------------

    private void registrarPaciente() {
        JOptionPane.showMessageDialog(null, "🩺 Registro de Paciente");
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del paciente:");
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado");
            return;
        }

        String documento = JOptionPane.showInputDialog("Ingrese el documento del paciente:");
        if (documento == null || documento.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado");
            return;
        }

        int edad;
        try {
            String sEdad = JOptionPane.showInputDialog("Ingrese la edad del paciente:");
            if (sEdad == null) {
                JOptionPane.showMessageDialog(null, "Registro cancelado");
                return;
            }
            edad = Integer.parseInt(sEdad.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Edad inválida. Registro cancelado.");
            return;
        }

        String eps = JOptionPane.showInputDialog("Ingrese la EPS (opcional):");
        if (eps == null)
            eps = "";

        Paciente p = new Paciente(nombre.trim(), documento.trim(), edad, eps.trim());
        datos.agregarPaciente(p);
        JOptionPane.showMessageDialog(null, " Paciente registrado correctamente.\n" + p);
    }

    private void registrarEmpleado() {
        JOptionPane.showMessageDialog(null, "Registro de Empleado");
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del empleado:");
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado");
            return;
        }

        String documento = JOptionPane.showInputDialog("Ingrese el documento del empleado:");
        if (documento == null || documento.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado");
            return;
        }

        int edad;
        try {
            String sEdad = JOptionPane.showInputDialog("Ingrese la edad del empleado:");
            if (sEdad == null) {
                JOptionPane.showMessageDialog(null, "Registro cancelado");
                return;
            }
            edad = Integer.parseInt(sEdad.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Edad inválida. Registro cancelado.");
            return;
        }

        double salario;
        try {
            String sSal = JOptionPane.showInputDialog("Ingrese el salario del empleado:");
            if (sSal == null) {
                JOptionPane.showMessageDialog(null, "Registro cancelado");
                return;
            }
            salario = Double.parseDouble(sSal.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Salario inválido. Registro cancelado.");
            return;
        }

        String tipo = JOptionPane.showInputDialog("Tipo de empleado (P = Planilla, E = Eventual):");
        if (tipo == null)
            tipo = "E";
        tipo = tipo.trim().toUpperCase();

        Empleado emp;
        if (tipo.startsWith("P")) {
            emp = new EmpleadoPlanilla(nombre.trim(), documento.trim(), edad, salario);
        } else {
            emp = new EmpleadoEventual(nombre.trim(), documento.trim(), edad, salario);
        }

        datos.agregarEmpleado(emp);
        JOptionPane.showMessageDialog(null, " Empleado registrado correctamente.\n" + emp);
    }

    private void registrarMedico() {
        JOptionPane.showMessageDialog(null, "Registro de Médico");
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del médico:");
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado");
            return;
        }

        String documento = JOptionPane.showInputDialog("Ingrese el documento del médico:");
        if (documento == null || documento.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registro cancelado");
            return;
        }

        int edad;
        try {
            String sEdad = JOptionPane.showInputDialog("Ingrese la edad del médico:");
            if (sEdad == null) {
                JOptionPane.showMessageDialog(null, "Registro cancelado");
                return;
            }
            edad = Integer.parseInt(sEdad.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Edad inválida. Registro cancelado.");
            return;
        }

        String especialidad = JOptionPane.showInputDialog("Ingrese la especialidad del médico:");
        if (especialidad == null || especialidad.trim().isEmpty())
            especialidad = "General";

        double salario;
        try {
            String sSal = JOptionPane.showInputDialog("Ingrese el salario del médico:");
            if (sSal == null) {
                JOptionPane.showMessageDialog(null, "Registro cancelado");
                return;
            }
            salario = Double.parseDouble(sSal.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Salario inválido. Registro cancelado.");
            return;
        }

        Medico m = new Medico(nombre.trim(), documento.trim(), edad, salario, especialidad.trim());
        datos.agregarEmpleado(m);
        JOptionPane.showMessageDialog(null, " Médico registrado correctamente.\n" + m);
    }

    private void agendarCita() {
        List<Paciente> pacientes = datos.getPacientes();
        List<Empleado> medicos = datos.getMedicos();

        if (pacientes.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No hay pacientes registrados. Registre al menos uno antes de agendar.");
            return;
        }
        if (medicos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay médicos registrados. Registre al menos uno antes de agendar.");
            return;
        }

        StringBuilder sbP = new StringBuilder();
        for (int i = 0; i < pacientes.size(); i++) {
            sbP.append(i + 1).append(". ").append(pacientes.get(i).getNombre()).append(" (")
                    .append(pacientes.get(i).getDocumento()).append(")\n");
        }
        int selP = Integer.parseInt(JOptionPane.showInputDialog("Seleccione paciente:\n" + sbP)) - 1;
        if (selP < 0 || selP >= pacientes.size()) {
            JOptionPane.showMessageDialog(null, "Selección inválida");
            return;
        }

        StringBuilder sbM = new StringBuilder();
        for (int i = 0; i < medicos.size(); i++) {
            sbM.append(i + 1).append(". ").append(medicos.get(i).getNombre());
            if (medicos.get(i) instanceof Medico medico)
                sbM.append(" - ").append(medico.getEspecialidad());
            sbM.append("\n");
        }
        int selM = Integer.parseInt(JOptionPane.showInputDialog("Seleccione médico:\n" + sbM)) - 1;
        if (selM < 0 || selM >= medicos.size()) {
            JOptionPane.showMessageDialog(null, "Selección inválida");
            return;
        }

        String fecha = JOptionPane.showInputDialog("Ingrese la fecha de la cita (ej. 2025-10-30):");
        if (fecha == null || fecha.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Fecha inválida");
            return;
        }

        Cita cita = new Cita(pacientes.get(selP), medicos.get(selM), fecha.trim());
        datos.agregarCita(cita);
        JOptionPane.showMessageDialog(null, "Cita agendada:\n" + cita);
    }

    private void imprimirInformacion() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== PACIENTES =====\n");
        for (Paciente p : datos.getPacientes()) {
            sb.append(p).append("\n");
        }
        sb.append("\n===== EMPLEADOS =====\n");
        for (Empleado e : datos.getEmpleados()) {
            sb.append(e).append("\n");
        }
        sb.append("\n===== CITAS =====\n");
        for (Cita c : datos.getCitas()) {
            sb.append(c).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
