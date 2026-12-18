package igu;

import java.awt.Dimension;
import java.awt.Window;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import logica.modelo.Cliente;
import logica.modelo.Cuenta;
import logica.servicio.Banco;

/** Empleado: busca un cliente por DNI (búsqueda en el árbol AVL) y muestra sus cuentas. */
public class BuscarClienteDialog extends DialogoBase {

    private final Banco banco;

    private final JTextField txtDni = new JTextField(20);
    private final JLabel lblNombre = new JLabel("-");
    private final JLabel lblTelefono = new JLabel("-");
    private final JLabel lblDireccion = new JLabel("-");
    private final JLabel lblEstado = new JLabel("-");
    private final DefaultTableModel modeloCuentas = modeloTabla("Número", "Tipo", "Saldo");

    public BuscarClienteDialog(Window padre, Banco banco) {
        super(padre, "Buscar cliente por DNI");
        this.banco = banco;

        agregarTitulo("Buscar cliente");
        agregarCampo("DNI", txtDni);
        agregarCampo("Nombre", lblNombre);
        agregarCampo("Teléfono", lblTelefono);
        agregarCampo("Dirección", lblDireccion);
        agregarCampo("Estado", lblEstado);

        JScrollPane scroll = new JScrollPane(crearTabla(modeloCuentas));
        scroll.setPreferredSize(new Dimension(420, 120));
        agregarAnchoCompleto(scroll);

        JButton btnBuscar = agregarBotones("Buscar", "Cerrar");
        btnBuscar.addActionListener(e -> buscar());

        terminar();
    }

    private void buscar() {
        String dni = txtDni.getText().trim();
        limpiar();

        if (!esDniValido(dni)) {
            mostrarAviso("El DNI debe tener exactamente 8 dígitos.");
            return;
        }

        Cliente cliente = banco.buscar(dni);
        if (cliente == null) {
            mostrarError("No se encontró ningún cliente con el DNI " + dni + ".");
            return;
        }

        lblNombre.setText(cliente.getNombre());
        lblTelefono.setText(cliente.getTelefono());
        lblDireccion.setText(cliente.getDireccion());
        lblEstado.setText(cliente.isActivo() ? "Activo" : "Inactivo (dado de baja)");

        for (Cuenta cuenta : cliente.getCuentas()) {
            modeloCuentas.addRow(new Object[]{
                cuenta.getNumeroCuenta(), cuenta.getTipoCuenta(), soles(cuenta.getSaldo())
            });
        }
    }

    private void limpiar() {
        lblNombre.setText("-");
        lblTelefono.setText("-");
        lblDireccion.setText("-");
        lblEstado.setText("-");
        modeloCuentas.setRowCount(0);
    }
}
