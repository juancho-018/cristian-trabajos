package hospital.modelo;

public class Paciente extends Persona {
    private String eps;

    public Paciente(String nombre, String documento, int edad, String eps) {
        super(nombre, documento, edad);
        this.eps = eps;
    }

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    @Override
    public String toString() {
        return super.toString() + " | EPS: " + eps;
    }
}
