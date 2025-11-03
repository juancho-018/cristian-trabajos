package hospital.modelo;

import hospital.empleado.Empleado;

public class Cita {
    private Paciente paciente;
    private Empleado medico;
    private String fecha; // formato simple YYYY-MM-DD

    public Cita(Paciente paciente, Empleado medico, String fecha) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Empleado getMedico() {
        return medico;
    }

    public String getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Cita[" + fecha + "] - Paciente: " + paciente.getNombre() + " (" + paciente.getDocumento() + ") - Médico: " + medico.getNombre();
    }
}
