package hospital.empleado;

public class Medico extends Empleado {
    private String especialidad;

    public Medico(String nombre, String documento, int edad, double salario, String especialidad) {
        super(nombre, documento, edad, salario);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return super.toString() + " | Especialidad: " + especialidad;
    }
}
