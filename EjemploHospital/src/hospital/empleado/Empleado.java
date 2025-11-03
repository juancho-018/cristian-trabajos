package hospital.empleado;

import hospital.modelo.Persona;

public class Empleado extends Persona {
    private double salario;

    public Empleado(String nombre, String documento, int edad, double salario) {
        super(nombre, documento, edad);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return super.toString() + " | Salario: " + salario + " | Tipo: " + this.getClass().getSimpleName();
    }
}
