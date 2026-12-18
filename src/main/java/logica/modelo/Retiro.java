package logica.modelo;

public class Retiro extends Transaccion{

    public Retiro(String tipo, double monto, Cuenta cuenta) {
        super(tipo, monto, cuenta);
    }

    @Override
    public boolean procesar(Cuenta cuenta) {
        if (cuenta.restarSaldo(monto)) {
            cuenta.registroMovimientos(this);
            return true;
        }
        return false;
    }
}
