package igu;

import java.awt.Dimension;
import java.awt.Window;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import logica.modelo.Cliente;
import logica.modelo.Cuenta;

/** Cliente: muestra sus cuentas (lista enlazada) con el saldo de cada una y el total. */
public class MisCuentasDialog extends DialogoBase {

    public MisCuentasDialog(Window padre, Cliente cliente) {
        super(padre, "Mis cuentas");

        List<Cuenta> cuentas = cliente.getCuentas();
        agregarTitulo("Mis cuentas y saldos");

        if (cuentas.isEmpty()) {
            agregarAnchoCompleto(new JLabel("Todavía no tienes cuentas. Acércate a un empleado para abrir una."));
        } else {
            DefaultTableModel modelo = modeloTabla("Número de cuenta", "Tipo", "Saldo");
            double total = 0;
            for (Cuenta cuenta : cuentas) {
                modelo.addRow(new Object[]{
                    cuenta.getNumeroCuenta(), cuenta.getTipoCuenta(), soles(cuenta.getSaldo())
                });
                total += cuenta.getSaldo();
            }

            JScrollPane scroll = new JScrollPane(crearTabla(modelo));
            scroll.setPreferredSize(new Dimension(440, 150));
            agregarAnchoCompleto(scroll);
            agregarCampo("Saldo total:", new JLabel(soles(total)));
        }

        agregarBotones(null, "Cerrar");
        terminar();
    }
}
