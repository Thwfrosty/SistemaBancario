package igu;

import java.awt.Window;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import logica.modelo.Cliente;
import logica.servicio.Banco;

/** Empleado: registra un cliente nuevo y le crea su usuario (usuario = DNI). */
public class RegistrarClienteDialog extends DialogoBase {

    private final Banco banco;

    private final JTextField txtNombre = new JTextField(20);
    private final JTextField txtDni = new JTextField(20);
    private final JTextField txtTelefono = new JTextField(20);
    private final JTextField txtDireccion = new JTextField(20);
    private final JPasswordField txtContrasena = new JPasswordField(20);
    private final JPasswordField txtConfirmar = new JPasswordField(20);

    public RegistrarClienteDialog(Window padre, Banco banco) {
        super(padre, "Registrar nuevo cliente");
        this.banco = banco;

        agregarTitulo("Datos del nuevo cliente");
        agregarCampo("Nombre completo", txtNombre);
        agregarCampo("DNI", txtDni);
        agregarCampo("Teléfono", txtTelefono);
        agregarCampo("Dirección", txtDireccion);
        agregarCampo("Contraseña", txtContrasena);
        agregarCampo("Confirmar contraseña", txtConfirmar);

        JButton btnRegistrar = agregarBotones("Registrar", "Cancelar");
        btnRegistrar.addActionListener(e -> registrar());

        terminar();
    }

    private void registrar() {
        String nombre = txtNombre.getText().trim();
        String dni = txtDni.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String direccion = txtDireccion.getText().trim();
        char[] contrasena = txtContrasena.getPassword();
        char[] confirmar = txtConfirmar.getPassword();

        // 1. Validaciones de la pantalla
        if (nombre.isEmpty() || dni.isEmpty() || telefono.isEmpty()
                || direccion.isEmpty() || contrasena.length == 0) {
            mostrarAviso("Completa todos los campos.");
            return;
        }
        if (!esDniValido(dni)) {
            mostrarAviso("El DNI debe tener exactamente 8 dígitos.");
            txtDni.requestFocus();
            return;
        }
        if (!Arrays.equals(contrasena, confirmar)) {
            mostrarAviso("Las contraseñas no coinciden.");
            txtConfirmar.setText("");
            txtConfirmar.requestFocus();
            return;
        }

        // 2. Pedirle al banco que lo registre (capa de lógica)
        Cliente nuevo = new Cliente(nombre, dni, telefono, direccion);
        if (banco.registrarCliente(nuevo, new String(contrasena))) {
            mostrarExito("Cliente registrado con éxito.\n\n"
                    + "Podrá iniciar sesión con su DNI (" + dni + ") y la contraseña indicada.");
            dispose();
        } else {
            mostrarError("Ya existe un cliente con el DNI " + dni + ".");
        }
    }
}
