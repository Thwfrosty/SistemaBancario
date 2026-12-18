package logica.seguridad;

public abstract  class Usuario {
    private String user; //dni
    private String contrasena;

    public Usuario(String user, String contrasena) {
        this.contrasena = contrasena;
        this.user = user;
    }

    public boolean validarContrasena(String contrasena){
        return this.contrasena.equals(contrasena);
    }

    public abstract String obtenerRol();

    public String getUser() {
        return user;
    }
}
