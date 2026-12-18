package igu;

import java.awt.Window;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import logica.modelo.Cliente;
import logica.modelo.Cuenta;
import logica.servicio.Banco;

/** Empleado: abre una cuenta bancaria para un cliente activo. */
public class AbrirCuentaDialog extends DialogoBase {

    private final Banco banco;

    private final JTextField txtDni = new JTextField(20);
    private final JTextField txtNumero = new JTextField(20);
    private final JComboBox<String> cboTipo = new JComboBox<>(new String[]{"Ahorros", "Corriente"});
    private final JTextField txtSaldo = new JTextField("0.00", 20);

    public AbrirCuentaDialog(Window padre, Banco banco) {
        super(padre, "Abrir cuenta bancaria");
        this.banco = banco;

        agregarTitulo("Nueva cuenta");
        agregarCampo("DNI del cliente", txtDni);
        agregarCampo("Número de cuenta", txtNumero);
        agregarCampo("Tipo de cuenta", cboTipo);
        agregarCampo("Saldo inicial (S/)", txtSaldo);

        JButton btnAbrir = agregarBotones("Abrir cuenta", "Cancelar");
        btnAbrir.addActionListener(e -> abrirCuenta());

        terminar();
    }

    private void abrirCuenta() {
        String dni = txtDni.getText().trim();
        String numero = txtNumero.getText().trim();
        String tipo = (String) cboTipo.getSelectedItem();
        Double saldo = leerMonto(txtSaldo.getText());

        // 1. Validaciones de la pantalla
        if (dni.isEmpty() || numero.isEmpty()) {
            mostrarAviso("Ingresa el DNI del cliente y el número de cuenta.");
            return;
        }
        if (saldo == null || saldo < 0) {
            mostrarAviso("El saldo inicial debe ser un número mayor o igual a 0.");
            txtSaldo.requestFocus();
            return;
        }

        // 2. Mensajes de error claros según el motivo
        Cliente cliente = banco.buscar(dni);
        if (cliente == null) {
            mostrarError("No existe un cliente con el DNI " + dni + ".");
            return;
        }
        if (!cliente.isActivo()) {
            mostrarError("El cliente " + cliente.getNombre() + " está dado de baja.");
            return;
        }
        if (banco.existeCuenta(numero)) {
            mostrarError("Ya existe una cuenta con el número " + numero + ".");
            txtNumero.requestFocus();
            return;
        }

        // 3. Pedirle al banco que la abra
        if (banco.abrirCuenta(dni, new Cuenta(numero, saldo, tipo))) {
            mostrarExito("Cuenta " + numero + " (" + tipo + ") abierta para "
                    + cliente.getNombre() + " con " + soles(saldo) + ".");
            dispose();
        } else {
            mostrarError("No se pudo abrir la cuenta.");
        }
    }
}
