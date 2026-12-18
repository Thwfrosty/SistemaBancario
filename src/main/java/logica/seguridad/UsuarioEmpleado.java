package logica.seguridad;

import logica.modelo.Empleado;

public class UsuarioEmpleado extends Usuario{

    private Empleado empleado;

    public UsuarioEmpleado(Empleado empleado, String user, String contrasena) {
        super(user, contrasena);
        this.empleado = empleado;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    @Override
    public String obtenerRol() {
        return "EMPLEADO";
    }
}
