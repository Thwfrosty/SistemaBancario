package logica.estructuras;

import java.util.ArrayList;
import java.util.List;
import logica.modelo.Cliente;

public class ArbolAVL {
    private NodoCliente raiz;

    //Obtener Altura
    private int obtenerAltura(NodoCliente nodo) {
        return (nodo == null) ? 0 : nodo.getAltura();
    }

    //Factor Equilibrio
    private int obtenerFactorBalance(NodoCliente nodo) {
        if (nodo == null) {
            return 0;
        }
        return obtenerAltura(nodo.getIzquierda()) - obtenerAltura(nodo.getDerecha());
    }

    //Actualizar de altura de un nodo basandose en sus hijos
    private void actualizarAltura(NodoCliente nodo) {
        if (nodo != null) {
            int altura = 1 + Math.max(obtenerAltura(nodo.getIzquierda()), obtenerAltura(nodo.getDerecha()));
            nodo.setAltura(altura);
        }
    }

    private NodoCliente rotacionDerecha(NodoCliente y) {
        NodoCliente x = y.getIzquierda();
        NodoCliente T2 = x.getDerecha();

        x.setDerecha(y);
        y.setIzquierda(T2);

        actualizarAltura(y);
        actualizarAltura(x);

        return x;
    }

    private NodoCliente rotacionIzquierda(NodoCliente x) {
        NodoCliente y = x.getDerecha();
        NodoCliente T2 = y.getIzquierda();

        y.setIzquierda(x);
        x.setDerecha(T2);

        actualizarAltura(x);
        actualizarAltura(y);

        return y;
    }

    //Metodo publico de insercion.
    public void insertar(Cliente cliente) {
        raiz = insertarRecorrido(raiz, cliente);
    }

    //Metodo privado usando recursividad para insertar y rebalancear.
    private NodoCliente insertarRecorrido(NodoCliente nodoActual, Cliente cliente) {
        //1. Insercion normal de un ABB.
        if (nodoActual == null) {
            return new NodoCliente(cliente);
        }

        Cliente clienteActual = nodoActual.getCliente();
        int comparacion = cliente.getDni().compareTo(clienteActual.getDni());

        if (comparacion < 0) {
            nodoActual.setIzquierda(insertarRecorrido(nodoActual.getIzquierda(), cliente));
        } else if (comparacion > 0) {
            nodoActual.setDerecha(insertarRecorrido(nodoActual.getDerecha(), cliente));
        } else {
            return nodoActual;
        }

        actualizarAltura(nodoActual);

        int balance = obtenerFactorBalance(nodoActual);

        // Rotación simple a la derecha
        if (balance > 1 && cliente.getDni().compareTo(nodoActual.getIzquierda().getCliente().getDni()) < 0) {
            return rotacionDerecha(nodoActual);
        }

        // Rotación doble izquierda-derecha
        if (balance > 1 && cliente.getDni().compareTo(nodoActual.getIzquierda().getCliente().getDni()) > 0) {
            nodoActual.setIzquierda(rotacionIzquierda(nodoActual.getIzquierda()));
            return rotacionDerecha(nodoActual);
        }

        // Rotación simple a la izquierda
        if (balance < -1 && cliente.getDni().compareTo(nodoActual.getDerecha().getCliente().getDni()) > 0) {
            return rotacionIzquierda(nodoActual);
        }

        // Rotación doble derecha-izquierda
        if (balance < -1 && cliente.getDni().compareTo(nodoActual.getDerecha().getCliente().getDni()) < 0) {
            nodoActual.setDerecha(rotacionDerecha(nodoActual.getDerecha()));
            return rotacionIzquierda(nodoActual);
        }

        return nodoActual;
    }

    public Cliente buscar(String dni) {
        return buscarRecorrido(raiz,dni);
    }

    private Cliente buscarRecorrido(NodoCliente nodoActual, String dni){
        if(nodoActual == null) return null;

        int comparacion = dni.compareTo(nodoActual.getCliente().getDni());

        if (comparacion == 0) { //son iguales
            return nodoActual.getCliente();
            
        } else if (comparacion < 0) { //dni izquierda
            return buscarRecorrido(nodoActual.getIzquierda(), dni);
        } else { //dni derecha
            return buscarRecorrido(nodoActual.getDerecha(), dni);
        }
    }

    public void mostrarInOrden() {
        if (raiz == null) {
            System.out.println("No hay Clientes registrados");
            return;
        }
        inOrdenRecorrido(raiz);
    }

    private void inOrdenRecorrido(NodoCliente nodoActual) {
        if (nodoActual != null) {
            inOrdenRecorrido(nodoActual.getIzquierda());

            System.out.println(nodoActual.getCliente().toString());

            inOrdenRecorrido(nodoActual.getDerecha());
        }
    }

    // Para la IGU: devuelve los clientes ordenados por DNI (recorrido inorden)
    public List<Cliente> listarInOrden() {
        List<Cliente> lista = new ArrayList<>();
        inOrdenLista(raiz, lista);
        return lista;
    }

    private void inOrdenLista(NodoCliente nodo, List<Cliente> lista) {
        if (nodo != null) {
            inOrdenLista(nodo.getIzquierda(), lista);
            lista.add(nodo.getCliente());
            inOrdenLista(nodo.getDerecha(), lista);
        }
    }
}
