package igu;

import java.awt.Dimension;
import java.awt.Window;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import logica.modelo.Cliente;
import logica.servicio.Banco;

/** Empleado: lista todos los clientes, ordenados por DNI gracias al recorrido inorden del AVL. */
public class ListarClientesDialog extends DialogoBase {

    public ListarClientesDialog(Window padre, Banco banco) {
        super(padre, "Listado de clientes");

        List<Cliente> clientes = banco.listarClientesLista();

        agregarTitulo("Clientes registrados (" + clientes.size() + ")");

        DefaultTableModel modelo = modeloTabla("DNI", "Nombre", "Teléfono", "Dirección", "Estado", "Cuentas");
        for (Cliente c : clientes) {
            modelo.addRow(new Object[]{
                c.getDni(), c.getNombre(), c.getTelefono(), c.getDireccion(),
                c.isActivo() ? "Activo" : "Inactivo",
                c.getCuentas().size()
            });
        }

        if (clientes.isEmpty()) {
            agregarAnchoCompleto(new JLabel("Todavía no hay clientes registrados."));
        } else {
            JScrollPane scroll = new JScrollPane(crearTabla(modelo));
            scroll.setPreferredSize(new Dimension(640, 260));
            agregarAnchoCompleto(scroll);
        }

        agregarBotones(null, "Cerrar");
        terminar();
    }
}
