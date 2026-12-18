package logica.modelo;

public class Empleado extends Persona {
    private String idEmpleado;
    private String cargo;

    public Empleado(String nombre, String dni, String telefono, String direccion, String idEmpleado, String cargo) {
        super(nombre, dni, telefono, direccion);
        this.idEmpleado = idEmpleado;
        this.cargo = cargo;
    }

    @Override
    public String rol() {
        return "Empleado";
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado){
        this.idEmpleado = idEmpleado;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return super.toString() + " || Id Empleado: " + idEmpleado + " || Cargo: " + cargo;
    }
}
