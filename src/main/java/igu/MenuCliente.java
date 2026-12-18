package igu;

import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.util.function.Supplier;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import logica.modelo.Cliente;
import logica.seguridad.UsuarioCliente;
import logica.servicio.Banco;

public class MenuCliente extends JFrame {

    private final Banco banco;
    private final UsuarioCliente usuario;

    public MenuCliente(Banco banco, UsuarioCliente usuario) {
        this.banco = banco;
        this.usuario = usuario;
        initComponents();
        setTitle("Menú Cliente - " + usuario.getCliente().getNombre());
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 380);

        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel lblBienvenida = new JLabel("Hola, " + usuario.getCliente().getNombre(), SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(lblBienvenida);

        Cliente cliente = usuario.getCliente();

        // Cada botón abre su pantalla y le pasa el MISMO banco
        panel.add(crearBoton("Ver mis cuentas y saldos", () -> new MisCuentasDialog(this, cliente)));
        panel.add(crearBoton("Realizar depósito",
                () -> new OperacionDialog(this, banco, cliente, OperacionDialog.Tipo.DEPOSITO)));
        panel.add(crearBoton("Realizar retiro",
                () -> new OperacionDialog(this, banco, cliente, OperacionDialog.Tipo.RETIRO)));
        panel.add(crearBoton("Ver historial de movimientos", () -> new HistorialDialog(this, cliente)));

        JButton btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.addActionListener(evt -> cerrarSesion());
        panel.add(btnCerrarSesion);

        add(panel);
    }

    // Las operaciones necesitan al menos una cuenta; si no hay, se avisa en lugar de abrir la pantalla
    private JButton crearBoton(String texto, Supplier<JDialog> pantalla) {
        JButton boton = new JButton(texto);
        boton.addActionListener(evt -> {
            boolean esMisCuentas = texto.startsWith("Ver mis cuentas");
            if (!esMisCuentas && usuario.getCliente().getCuentas().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Todavía no tienes cuentas. Acércate a un empleado para abrir una.",
                        "Sin cuentas", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            pantalla.get().setVisible(true);
        });
        return boton;
    }

    private void cerrarSesion() {
        new PantallaInicio(banco).setVisible(true);
        dispose();
    }
}
