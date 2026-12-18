package igu;

import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.util.function.Supplier;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import logica.seguridad.UsuarioEmpleado;
import logica.servicio.Banco;

public class MenuEmpleado extends JFrame {

    private final Banco banco;
    private final UsuarioEmpleado usuario;

    public MenuEmpleado(Banco banco, UsuarioEmpleado usuario) {
        this.banco = banco;
        this.usuario = usuario;
        initComponents();
        setTitle("Menú Empleado - " + usuario.getEmpleado().getNombre());
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 420);

        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8)); // una columna, 8 px entre filas
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel lblBienvenida = new JLabel("Hola, " + usuario.getEmpleado().getNombre(), SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(lblBienvenida);

        // Cada botón abre su pantalla y le pasa el MISMO banco
        panel.add(crearBoton("Registrar nuevo cliente", () -> new RegistrarClienteDialog(this, banco)));
        panel.add(crearBoton("Abrir cuenta bancaria", () -> new AbrirCuentaDialog(this, banco)));
        panel.add(crearBoton("Buscar cliente por DNI", () -> new BuscarClienteDialog(this, banco)));
        panel.add(crearBoton("Listar clientes", () -> new ListarClientesDialog(this, banco)));
        panel.add(crearBoton("Dar de baja a cliente", () -> new DarBajaClienteDialog(this, banco)));

        JButton btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.addActionListener(evt -> cerrarSesion());
        panel.add(btnCerrarSesion);

        add(panel);
    }

    // Crea un botón que, al hacer clic, crea la pantalla y la muestra
    private JButton crearBoton(String texto, Supplier<JDialog> pantalla) {
        JButton boton = new JButton(texto);
        boton.addActionListener(evt -> pantalla.get().setVisible(true));
        return boton;
    }

    private void cerrarSesion() {
        new PantallaInicio(banco).setVisible(true); // vuelve al login con el MISMO banco
        dispose();
    }
}
