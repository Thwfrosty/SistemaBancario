package logica.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Transaccion {
    protected String fechaHora;
    protected double monto;
    protected String tipo;
    protected Cuenta cuenta;

    public Transaccion(String tipo, double monto, Cuenta cuenta) {
        this.tipo = tipo;
        this.monto = monto;
        this.cuenta = cuenta;
        this.fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    // boolean si la transaccion fue exitosa o no
    public abstract boolean procesar(Cuenta cuenta);


    public String getFechaHora() {
        return fechaHora;
    }

    public double getMonto() {
        return monto;
    }

    public String getTipo() {
        return tipo;
    }

    @Override 
    public String toString() {
        return "Fecha y hora: " + fechaHora + " || tipo: " + tipo + " || monto: " + monto + " || cuenta: " + cuenta;
    }
}
