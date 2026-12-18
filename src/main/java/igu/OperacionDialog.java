package igu;

import java.awt.Window;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import logica.modelo.Cliente;
import logica.modelo.Cuenta;
import logica.servicio.Banco;

/**
 * Cliente: realiza un depósito o un retiro.
 * Es una sola pantalla para las dos operaciones, porque piden los mismos datos;
 * solo cambia el método del banco que se llama.
 */
public class OperacionDialog extends DialogoBase {

    public enum Tipo { DEPOSITO, RETIRO }

    private final Banco banco;
    private final Cliente cliente;
    private final Tipo tipo;
    private final List<Cuenta> cuentas;

    private final JComboBox<String> cboCuenta = new JComboBox<>();
    private final JLabel lblSaldo = new JLabel();
    private final JTextField txtMonto = new JTextField(20);

    public OperacionDialog(Window padre, Banco banco, Cliente cliente, Tipo tipo) {
        super(padre, tipo == Tipo.DEPOSITO ? "Realizar depósito" : "Realizar retiro");
        this.banco = banco;
        this.cliente = cliente;
        this.tipo = tipo;
        this.cuentas = cliente.getCuentas();

        for (Cuenta cuenta : cuentas) {
            cboCuenta.addItem(cuenta.getNumeroCuenta() + " (" + cuenta.getTipoCuenta() + ")");
        }
        cboCuenta.addActionListener(e -> actualizarSaldo());
        actualizarSaldo();

        agregarTitulo(tipo == Tipo.DEPOSITO ? "Depositar dinero" : "Retirar dinero");
        agregarCampo("Cuenta", cboCuenta);
        agregarCampo("Saldo actual", lblSaldo);
        agregarCampo("Monto (S/)", txtMonto);

        JButton btnConfirmar = agregarBotones(tipo == Tipo.DEPOSITO ? "Depositar" : "Retirar", "Cancelar");
        btnConfirmar.addActionListener(e -> confirmar());

        terminar();
    }

    private Cuenta cuentaSeleccionada() {
        int indice = cboCuenta.getSelectedIndex();
        return indice >= 0 ? cuentas.get(indice) : null;
    }

    private void actualizarSaldo() {
        Cuenta cuenta = cuentaSeleccionada();
        lblSaldo.setText(cuenta != null ? soles(cuenta.getSaldo()) : "-");
    }

    private void confirmar() {
        Cuenta cuenta = cuentaSeleccionada();
        Double monto = leerMonto(txtMonto.getText());

        // 1. Validaciones de la pantalla
        if (monto == null || monto <= 0) {
            mostrarAviso("Ingresa un monto mayor a 0.");
            txtMonto.requestFocus();
            return;
        }
        if (tipo == Tipo.RETIRO && monto > cuenta.getSaldo()) {
            mostrarError("Saldo insuficiente. Tu saldo disponible es " + soles(cuenta.getSaldo()) + ".");
            return;
        }

        // 2. Pedirle al banco la operación (crea un Deposito o un Retiro y lo apila en el historial)
        boolean ok = (tipo == Tipo.DEPOSITO)
                ? banco.realizarDeposito(cliente, cuenta.getNumeroCuenta(), monto)
                : banco.realizarRetiro(cliente, cuenta.getNumeroCuenta(), monto);

        if (ok) {
            String accion = (tipo == Tipo.DEPOSITO) ? "Depósito" : "Retiro";
            mostrarExito(accion + " de " + soles(monto) + " realizado con éxito.\n"
                    + "Nuevo saldo de la cuenta " + cuenta.getNumeroCuenta() + ": " + soles(cuenta.getSaldo()));
            dispose();
        } else {
            mostrarError("No se pudo realizar la operación.");
        }
    }
}
