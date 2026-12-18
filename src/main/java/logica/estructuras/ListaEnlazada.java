package logica.estructuras;

import java.util.ArrayList;
import java.util.List;
import logica.modelo.Cuenta;

public class ListaEnlazada {
    private NodoCuenta cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void agregar(Cuenta cuenta) {
        NodoCuenta nuevaCuenta = new NodoCuenta(cuenta);

        if(estaVacia()){
            cabeza = nuevaCuenta;
            return;
        }

        NodoCuenta aux = cabeza;
        while(aux.getSiguiente() != null) {
            aux = aux.getSiguiente();
        }
        aux.setSiguiente(nuevaCuenta);
    }

    public Cuenta buscar(String numeroCuenta) {
        NodoCuenta aux = cabeza;

        while(aux != null) {
            if(aux.getDato().getNumeroCuenta().equals(numeroCuenta)) {
                return aux.getDato();
            }
            aux = aux.getSiguiente();
        }
        return null;
    }

    public boolean eliminar(String numeroCuenta) {
        if (estaVacia()) return false;

        if(cabeza.getDato().getNumeroCuenta().equals(numeroCuenta)) {
            cabeza = cabeza.getSiguiente();
            return true;
        }

        NodoCuenta aux = cabeza;
        while (aux.getSiguiente() != null) { 
            if (aux.getSiguiente().getDato().getNumeroCuenta().equals(numeroCuenta)) {
                aux.setSiguiente(aux.getSiguiente().getSiguiente());
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    public void mostrarCuentas() {
        if(estaVacia()){
            System.out.println("El cliente no tiene ninguna cuenta");
            return;
        }

        NodoCuenta aux = cabeza;
        while (aux != null) { 
            System.out.println(" - " + aux.getDato().toString());
            aux = aux.getSiguiente();
        }
    }

    // Para la IGU: devuelve las cuentas en una lista
    public List<Cuenta> aLista() {
        List<Cuenta> lista = new ArrayList<>();
        NodoCuenta aux = cabeza;
        while (aux != null) {
            lista.add(aux.getDato());
            aux = aux.getSiguiente();
        }
        return lista;
    }
}
