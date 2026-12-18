package logica.estructuras;

import java.util.ArrayList;
import java.util.List;
import logica.modelo.Transaccion;

public class PilaTransacciones {
    private NodoTransaccion cima;

    public PilaTransacciones(){
        this.cima = null;
    }

    public boolean estaVacia(){
        return cima == null;
    }

    public void apilar(Transaccion nueva) {
        NodoTransaccion nuevo = new NodoTransaccion(nueva);

        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    public void mostrarHistorial() {
        NodoTransaccion aux = cima;
        if(estaVacia()) {
            System.out.println("El historial esta VACIO");
        }else {
            while(aux != null) {
                System.out.println(aux.getDato().toString());
                aux = aux.getSiguiente();
            }
        }
    }

    // Para la IGU: devuelve los movimientos del más reciente al más antiguo (LIFO)
    public List<Transaccion> aLista() {
        List<Transaccion> lista = new ArrayList<>();
        NodoTransaccion aux = cima;
        while (aux != null) {
            lista.add(aux.getDato());
            aux = aux.getSiguiente();
        }
        return lista;
    }
}
