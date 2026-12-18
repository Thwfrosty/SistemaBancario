package logica.modelo;

import logica.estructuras.ListaEnlazada;
import java.util.List;

public class Cliente extends Persona{
    private boolean estado;
    private ListaEnlazada cuentas;
    
    public Cliente(String nombre, String dni, String telefono, String direccion){
        super(nombre,dni,telefono,direccion);
        this.cuentas = new ListaEnlazada();
        this.estado = true;
    }

    @Override
    public String rol(){
        return "Cliente";
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.agregar(cuenta);
    }

    public Cuenta buscarCuenta(String numeroCuenta) {
        return cuentas.buscar(numeroCuenta);
    }

    // Para la IGU
    public List<Cuenta> getCuentas() {
        return cuentas.aLista();
    }

    public void mostrarCuenta(){
        cuentas.mostrarCuentas();
    }

    public boolean isActivo() {
        return estado;
    }

    public void activar() {
        this.estado = true;
    }

    public void desactivar() {
        this.estado = false;
    }

    @Override
    public String toString() {
        return super.toString() + " || Rol: " + rol() + " || estado: " + (estado ? "Activo" : "Inactivo");
    }

}