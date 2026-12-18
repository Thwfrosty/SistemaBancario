package igu;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import logica.seguridad.Usuario;
import logica.seguridad.UsuarioCliente;
import logica.seguridad.UsuarioEmpleado;
import logica.servicio.Banco;

public class PantallaInicio extends JFrame {

    // El banco que comparten todas las ventanas
    private final Banco banco;

    // Componentes de la pantalla
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;

    public PantallaInicio(Banco banco) {
        this.banco = banco;
        initComponents();
        setTitle("Sistema Bancario - Inicio de sesión");
        setLocationRelativeTo(null);                 // ventana centrada en la pantalla
        getRootPane().setDefaultButton(btnIngresar); // Enter = clic en Ingresar
    }

    // Construye la interfaz (en NetBeans esto lo genera el diseñador)
    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);

        // Panel central con los campos, uno debajo del otro
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 0, 4, 0);

        JLabel lblTitulo = new JLabel("Sistema Bancario", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        JLabel lblSubtitulo = new JLabel("Inicio de sesión", SwingConstants.CENTER);

        txtUsuario = new JTextField(18);
        txtContrasena = new JPasswordField(18);
        btnIngresar = new JButton("Ingresar");
        btnIngresar.addActionListener(evt -> btnIngresarActionPerformed());

        c.gridy = 0; panel.add(lblTitulo, c);
        c.gridy = 1; panel.add(lblSubtitulo, c);
        c.gridy = 2; c.insets = new Insets(16, 0, 2, 0); panel.add(new JLabel("Usuario"), c);
        c.gridy = 3; c.insets = new Insets(0, 0, 4, 0);  panel.add(txtUsuario, c);
        c.gridy = 4; c.insets = new Insets(8, 0, 2, 0);  panel.add(new JLabel("Contraseña"), c);
        c.gridy = 5; c.insets = new Insets(0, 0, 4, 0);  panel.add(txtContrasena, c);
        c.gridy = 6; c.insets = new Insets(16, 0, 0, 0); panel.add(btnIngresar, c);

        // El JFrame con GridBagLayout centra el panel, igual que en NetBeans
        getContentPane().setLayout(new GridBagLayout());
        getContentPane().add(panel);
    }

    // Evento del botón Ingresar
    private void btnIngresarActionPerformed() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        // Validar campos vacíos
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa tu usuario y tu contraseña.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Preguntar al banco (capa de lógica)
        Usuario u = banco.autenticar(usuario, contrasena);

        if (u == null) {
            JOptionPane.showMessageDialog(this,
                    "Usuario o contraseña incorrectos, o la cuenta está inactiva.",
                    "No se pudo iniciar sesión", JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
            txtContrasena.requestFocus();
        } else if (u instanceof UsuarioEmpleado ue) {
            new MenuEmpleado(banco, ue).setVisible(true);
            dispose();   // cierra el login
        } else if (u instanceof UsuarioCliente uc) {
            new MenuCliente(banco, uc).setVisible(true);
            dispose();
        }
    }

    // Punto de inicio del programa: aquí se crea el ÚNICO Banco
    public static void main(String[] args) {
        Banco banco = new Banco();
        java.awt.EventQueue.invokeLater(() -> new PantallaInicio(banco).setVisible(true));
    }
}
