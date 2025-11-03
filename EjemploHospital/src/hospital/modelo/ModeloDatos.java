package hospital.modelo;

import hospital.empleado.Empleado;
import java.util.ArrayList;
import java.util.List;

public class ModeloDatos {
    private List<Paciente> pacientes = new ArrayList<>();
    private List<Empleado> empleados = new ArrayList<>();
    private List<Cita> citas = new ArrayList<>();

    public void agregarPaciente(Paciente p) {
        pacientes.add(p);
    }

    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
    }

    public void agregarCita(Cita c) {
        citas.add(c);
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public List<Cita> getCitas() {
        return citas;
    }

    // Retorna solo empleados que sean instancias de Medico
    public List<Empleado> getMedicos() {
        List<Empleado> medicos = new ArrayList<>();
        for (Empleado e : empleados) {
            if (e.getClass().getSimpleName().equals("Medico") || e instanceof hospital.empleado.Medico) {
                medicos.add(e);
            }
        }
        return medicos;
    }
}
