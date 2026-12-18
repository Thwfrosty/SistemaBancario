package logica.estructuras;

import logica.modelo.Cuenta;

public class NodoCuenta {
    private Cuenta dato;
    private NodoCuenta siguiente;

    public NodoCuenta(Cuenta dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Cuenta getDato() {
        return dato;
    }

    public void setDato(Cuenta dato) {
        this.dato = dato;
    }

    public NodoCuenta getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCuenta siguiente) {
        this.siguiente = siguiente;
    }
}
