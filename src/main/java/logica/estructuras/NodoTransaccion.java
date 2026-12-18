package logica.estructuras;

import logica.modelo.Transaccion;

public class NodoTransaccion {
    private Transaccion dato;
    private NodoTransaccion siguiente;

    public NodoTransaccion(Transaccion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Transaccion getDato() {
        return dato;
    }

    public NodoTransaccion getSiguiente() {
        return siguiente;
    }

    public void setDato(Transaccion dato) {
        this.dato = dato;
    }

    public void setSiguiente(NodoTransaccion siguiente) {
        this.siguiente = siguiente;
    }


}
