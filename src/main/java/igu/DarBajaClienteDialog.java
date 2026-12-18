package igu;

import java.awt.Window;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import logica.modelo.Cliente;
import logica.servicio.Banco;

/** Empleado: da de baja (desactiva) a un cliente. Un cliente inactivo no puede iniciar sesión. */
public class DarBajaClienteDialog extends DialogoBase {

    private final Banco banco;
    private final JTextField txtDni = new JTextField(20);

    public DarBajaClienteDialog(Window padre, Banco banco) {
        super(padre, "Dar de baja a cliente");
        this.banco = banco;

        agregarTitulo("Dar de baja a cliente");
        agregarCampo("DNI del cliente", txtDni);

        JButton btnBaja = agregarBotones("Dar de baja", "Cancelar");
        btnBaja.addActionListener(e -> darDeBaja());

        terminar();
    }

    private void darDeBaja() {
        String dni = txtDni.getText().trim();

        if (!esDniValido(dni)) {
            mostrarAviso("El DNI debe tener exactamente 8 dígitos.");
            return;
        }

        Cliente cliente = banco.buscar(dni);
        if (cliente == null) {
            mostrarError("No existe un cliente con el DNI " + dni + ".");
            return;
        }
        if (!cliente.isActivo()) {
            mostrarAviso(cliente.getNombre() + " ya estaba dado de baja.");
            return;
        }

        // Confirmación: es una acción importante, así que se pregunta antes
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas dar de baja a " + cliente.getNombre() + " (DNI " + dni + ")?\n"
                + "Ya no podrá iniciar sesión ni operar sus cuentas.",
                "Confirmar baja", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (banco.darBajaCliente(dni)) {
            mostrarExito(cliente.getNombre() + " fue dado de baja.");
            dispose();
        } else {
            mostrarError("No se pudo dar de baja al cliente.");
        }
    }
}
