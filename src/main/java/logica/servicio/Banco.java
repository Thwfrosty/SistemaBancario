package logica.servicio;

import logica.estructuras.ArbolAVL;
import java.util.ArrayList;
import java.util.List;
import logica.modelo.Cliente;
import logica.modelo.Cuenta;
import logica.modelo.Deposito;
import logica.modelo.Empleado;
import logica.modelo.Retiro;
import logica.modelo.Transaccion;
import logica.seguridad.Usuario;
import logica.seguridad.UsuarioCliente;
import logica.seguridad.UsuarioEmpleado;

public class Banco {
    private ArbolAVL clientes;
    private ArrayList<Empleado> empleados;
    private ArrayList<Usuario> usuarios;

    public Banco() {
        this.clientes = new ArbolAVL();
        this.empleados = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        
        //usuario ADMIN
        Empleado admin = new Empleado("Administrador", "00000000", "999999999", "Oficina Central", "E-001", "Administrador");
        this.empleados.add(admin);
        this.usuarios.add(new UsuarioEmpleado(admin, "admin", "1234"));
    }

    public Usuario autenticar(String user, String contrasena){
        for(Usuario u : usuarios) {
            if (u.getUser().equals(user) && u.validarContrasena(contrasena))  {
                //verifica si es cliente con el instanceof y si esta activo
                //instanceof es un operador que pregunta si es hijo de y devuelve true o false
                if(u instanceof UsuarioCliente) {
                    UsuarioCliente uc = (UsuarioCliente) u;
                    if(!uc.getCliente().isActivo()) {
                        return null; //Cliente inactivo y no inicia sesion
                    }
                }
                return u;
            }
        }
        return null;
    }

    public boolean registrarCliente(Cliente nuevoCliente, String contrasena){
        if (clientes.buscar(nuevoCliente.getDni()) != null) {
            return false; //cliente ya existe
        } else {
            clientes.insertar(nuevoCliente);
            usuarios.add(new UsuarioCliente(nuevoCliente, nuevoCliente.getDni(), contrasena));
            return true;
        }
    }

    public Cliente buscar(String dni) {
        return clientes.buscar(dni);
    }

    public void listarClientes() {
        clientes.mostrarInOrden();
    }

    // Para la IGU: clientes ordenados por DNI
    public List<Cliente> listarClientesLista() {
        return clientes.listarInOrden();
    }

    // Revisa si un número de cuenta ya existe en cualquier cliente
    public boolean existeCuenta(String numeroCuenta) {
        for (Cliente c : clientes.listarInOrden()) {
            if (c.buscarCuenta(numeroCuenta) != null) {
                return true;
            }
        }
        return false;
    }

    public boolean abrirCuenta(String dniCliente, Cuenta nuevaCuenta) {
        Cliente cliente = clientes.buscar(dniCliente);

        if (nuevaCuenta.getSaldo() < 0 || existeCuenta(nuevaCuenta.getNumeroCuenta())) {
            return false; // saldo negativo o número de cuenta repetido
        }

        if (cliente != null && cliente.isActivo()) {
            cliente.agregarCuenta(nuevaCuenta);
            return true;
        }

        return false;
    }

    public boolean darBajaCliente(String dni) {
        Cliente c = clientes.buscar(dni);

        if (c != null && c.isActivo()) {
            c.desactivar();
            return true;
        } else {
            return false;
        }
    }

    public boolean realizarDeposito(Cliente cliente, String numeroCuenta, double monto) {
        if (cliente == null || !cliente.isActivo() || monto <= 0) {
            return false;
        } 

        Cuenta cuenta = cliente.buscarCuenta(numeroCuenta);
        if(cuenta != null) {
            Transaccion deposito = new Deposito("DEPOSITO", monto, cuenta);
            return deposito.procesar(cuenta);
        }
        return false;
    }

    public boolean realizarRetiro(Cliente cliente, String numeroCuenta, double monto) {
        if (cliente == null || !cliente.isActivo() || monto <= 0) {
            return false;
        } 

        Cuenta cuenta = cliente.buscarCuenta(numeroCuenta);
        if(cuenta != null) {
            Transaccion retiro = new Retiro("RETIRO", monto, cuenta);
            return retiro.procesar(cuenta);
        }
        return false;
    }

}
