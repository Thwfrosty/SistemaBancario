package igu;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Clase base para todas las pantallas secundarias (formularios y tablas).
 * Reúne el código que se repite: armar el formulario, los botones,
 * los mensajes y las tablas. Así cada pantalla solo escribe lo suyo.
 *
 * Es un JDialog "modal": mientras está abierto, no se puede usar el menú
 * de atrás, igual que en una app real.
 */
public abstract class DialogoBase extends JDialog {

    protected final JPanel formulario = new JPanel(new GridBagLayout());
    private int fila = 0;

    protected DialogoBase(Window padre, String titulo) {
        super(padre, titulo, ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        formulario.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
    }

    // ---------- Formulario ----------

    /** Título grande en la parte superior del formulario. */
    protected void agregarTitulo(String texto) {
        JLabel titulo = new JLabel(texto);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        GridBagConstraints c = restricciones();
        c.gridwidth = 2;
        c.insets = new Insets(0, 0, 12, 0);
        formulario.add(titulo, c);
        fila++;
    }

    /** Agrega una fila con su etiqueta a la izquierda y el campo a la derecha. */
    protected void agregarCampo(String etiqueta, JComponent campo) {
        GridBagConstraints c = restricciones();
        c.gridx = 0;
        c.weightx = 0;
        formulario.add(new JLabel(etiqueta), c);

        c.gridx = 1;
        c.weightx = 1;
        formulario.add(campo, c);
        fila++;
    }

    /** Agrega un componente que ocupa todo el ancho (por ejemplo, una tabla). */
    protected void agregarAnchoCompleto(JComponent componente) {
        GridBagConstraints c = restricciones();
        c.gridwidth = 2;
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 1;
        c.weighty = 1;
        formulario.add(componente, c);
        fila++;
    }

    /**
     * Agrega la fila de botones al final: el botón principal y "Cancelar" o "Cerrar".
     * Devuelve el botón principal para que cada pantalla le ponga su acción.
     */
    protected JButton agregarBotones(String textoPrincipal, String textoCancelar) {
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton principal = null;

        if (textoPrincipal != null) {
            principal = new JButton(textoPrincipal);
            panelBotones.add(principal);
            getRootPane().setDefaultButton(principal); // Enter = botón principal
        }

        JButton cancelar = new JButton(textoCancelar);
        cancelar.addActionListener(e -> dispose());
        panelBotones.add(cancelar);

        GridBagConstraints c = restricciones();
        c.gridwidth = 2;
        c.insets = new Insets(14, 0, 0, 0);
        formulario.add(panelBotones, c);
        fila++;
        return principal;
    }

    /** Se llama al final del constructor de cada pantalla para mostrarla. */
    protected void terminar() {
        add(formulario);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(getOwner());
    }

    private GridBagConstraints restricciones() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = fila;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 4, 4, 4);
        return c;
    }

    // ---------- Mensajes ----------

    protected void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Listo", JOptionPane.INFORMATION_MESSAGE);
    }

    protected void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Revisa los datos", JOptionPane.WARNING_MESSAGE);
    }

    protected void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ---------- Utilidades ----------

    /** Crea un modelo de tabla cuyas celdas no se pueden editar. */
    protected static DefaultTableModel modeloTabla(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    /** Crea una tabla de solo lectura con filas un poco más altas. */
    protected static JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setFillsViewportHeight(true);
        return tabla;
    }

    /** Formatea un monto como soles: 1500.5 -> "S/ 1,500.50". */
    protected static String soles(double monto) {
        return String.format("S/ %,.2f", monto);
    }

    /**
     * Convierte el texto de un campo en número.
     * Acepta coma o punto decimal. Devuelve null si no es un número válido.
     */
    protected static Double leerMonto(String texto) {
        try {
            return Double.valueOf(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** Un DNI peruano tiene exactamente 8 dígitos. */
    protected static boolean esDniValido(String dni) {
        return dni.matches("\\d{8}");
    }
}
