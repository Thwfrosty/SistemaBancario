package logica.modelo;

public abstract class Persona{
    protected String nombre;
    protected String dni;
    protected String telefono;
    protected String direccion;

    public Persona(String nombre, String dni, String telefono, String direccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public abstract String rol(); //metodo para saber que rol tiene la persona

    public String getDni(){
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion(){
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono(){
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "DNI: " + dni + " || Nombre: " + nombre + " || Direccion: " + direccion + " || Telefono: " + telefono;
    }

}