package logica.seguridad;

import logica.modelo.Cliente;

public class UsuarioCliente extends Usuario{
    private Cliente cliente;

    public UsuarioCliente(Cliente cliente, String user, String contrasena) {
        super(user, contrasena);
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String obtenerRol() {
        return "CLIENTE";
    }
}
