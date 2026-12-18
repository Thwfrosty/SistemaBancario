package logica.modelo;

import logica.estructuras.PilaTransacciones;
import java.util.List;

public class Cuenta {
    private String numeroCuenta;
    private double  saldo;
    private String tipoCuenta;
    private PilaTransacciones movimientos;

    public Cuenta(String numeroCuenta, double  saldo, String tipoCuenta){
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.tipoCuenta = tipoCuenta;
        this.movimientos = new PilaTransacciones();
    }

    public double getSaldo(){
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public boolean sumarSaldo(double monto){
        if(monto <= 0) {
            return false;
        }else {
            this.saldo += monto;
            return true;
        }
    }

    public boolean restarSaldo(double monto){
        if(monto <= 0 || monto > saldo) {
            return false;
        }else {
            this.saldo -= monto;
            return true;
        }
    }

    public void registroMovimientos(Transaccion t) {
        movimientos.apilar(t);
    }

    // Para la IGU
    public List<Transaccion> getMovimientos() {
        return movimientos.aLista();
    }

    public void mostrarHistorial() {
        movimientos.mostrarHistorial();
    }

    @Override 
    public String toString(){
        return "Numero de cuenta: " + numeroCuenta + " || saldo: " + saldo + " || tipo de cuenta: " + tipoCuenta;
    }
}
