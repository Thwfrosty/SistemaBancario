package logica.estructuras;

import logica.modelo.Cliente;

public class NodoCliente {
    private Cliente cliente;
    protected int altura;
    private NodoCliente izquierda;
    private NodoCliente derecha;

    public NodoCliente(Cliente cliente) {
        this.cliente = cliente;
        this.izquierda = null;
        this.derecha = null;
        this.altura = 1;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public NodoCliente getIzquierda() {
        return izquierda;
    }

    public NodoCliente getDerecha() {
        return derecha;
    }

    public int getAltura() {
        return altura;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setIzquierda(NodoCliente izquierda) {
        this.izquierda = izquierda;
    }

    public void setDerecha(NodoCliente derecha) {
        this.derecha = derecha;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

}
