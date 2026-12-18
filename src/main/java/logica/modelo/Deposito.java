package logica.modelo;

public class Deposito extends Transaccion{

    public Deposito(String tipo, double monto, Cuenta cuenta) {
        super(tipo, monto, cuenta);
    }

    @Override
    public boolean procesar(Cuenta cuenta) {
        if(cuenta.sumarSaldo(monto)) {
            cuenta.registroMovimientos(this);
            return true;
        }
        return false;
    }
}
