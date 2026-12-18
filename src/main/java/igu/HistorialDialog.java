package igu;

import java.awt.Dimension;
import java.awt.Window;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import logica.modelo.Cliente;
import logica.modelo.Cuenta;
import logica.modelo.Transaccion;

/** Cliente: historial de movimientos de una cuenta. Sale de la pila: el más reciente primero (LIFO). */
public class HistorialDialog extends DialogoBase {

    private final List<Cuenta> cuentas;
    private final JComboBox<String> cboCuenta = new JComboBox<>();
    private final DefaultTableModel modelo = modeloTabla("Fecha y hora", "Tipo", "Monto");

    public HistorialDialog(Window padre, Cliente cliente) {
        super(padre, "Historial de movimientos");
        this.cuentas = cliente.getCuentas();

        for (Cuenta cuenta : cuentas) {
            cboCuenta.addItem(cuenta.getNumeroCuenta() + " (" + cuenta.getTipoCuenta() + ")");
        }
        cboCuenta.addActionListener(e -> cargarMovimientos());

        agregarTitulo("Historial de movimientos");
        agregarCampo("Cuenta", cboCuenta);

        JScrollPane scroll = new JScrollPane(crearTabla(modelo));
        scroll.setPreferredSize(new Dimension(440, 220));
        agregarAnchoCompleto(scroll);

        agregarBotones(null, "Cerrar");
        cargarMovimientos();
        terminar();
    }

    private void cargarMovimientos() {
        modelo.setRowCount(0);
        int indice = cboCuenta.getSelectedIndex();
        if (indice < 0) {
            return;
        }

        for (Transaccion t : cuentas.get(indice).getMovimientos()) {
            String tipo = t.getTipo().equals("DEPOSITO") ? "Depósito" : "Retiro";
            String monto = (t.getTipo().equals("DEPOSITO") ? "+ " : "- ") + soles(t.getMonto());
            modelo.addRow(new Object[]{t.getFechaHora(), tipo, monto});
        }

        if (modelo.getRowCount() == 0) {
            modelo.addRow(new Object[]{"Sin movimientos todavía", "", ""});
        }
    }
}
