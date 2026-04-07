package vista;

import coordinador.Coordinador;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Login extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JLabel lblMensaje;
    private JButton btnIngresar;
    private JButton btnLimpiar;
    private JButton btnSalir;
    private JButton btnCrearCuenta;
    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private JLabel lblUsuario;
    private JLabel lblPassword;
    private JLabel lblSeparador;

    private Coordinador coordinador;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Login frame = new Login();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Login() {
        setTitle("DON APARATO - Iniciar Sesion");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 420, 370);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        lblTitulo = new JLabel("DON APARATO");
        lblTitulo.setBounds(110, 15, 200, 30);
        contentPane.add(lblTitulo);

        lblSubtitulo = new JLabel("Sistema de Gestion de Electrodomesticos");
        lblSubtitulo.setBounds(60, 45, 300, 20);
        contentPane.add(lblSubtitulo);

        lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(60, 90, 80, 25);
        contentPane.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(145, 90, 200, 25);
        contentPane.add(txtUsuario);
        txtUsuario.setColumns(10);

        lblPassword = new JLabel("Contrasena:");
        lblPassword.setBounds(60, 125, 80, 25);
        contentPane.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(145, 125, 200, 25);
        contentPane.add(txtPassword);

        lblMensaje = new JLabel(" ");
        lblMensaje.setBounds(60, 160, 300, 20);
        contentPane.add(lblMensaje);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(60, 190, 100, 30);
        contentPane.add(btnIngresar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(170, 190, 90, 30);
        contentPane.add(btnLimpiar);

        btnSalir = new JButton("Salir");
        btnSalir.setBounds(270, 190, 80, 30);
        contentPane.add(btnSalir);

        lblSeparador = new JLabel("----------------------------------------");
        lblSeparador.setBounds(60, 235, 300, 15);
        contentPane.add(lblSeparador);

        JLabel lblNoTienes = new JLabel("¿No tiene cuenta? Cree una nueva.");
        lblNoTienes.setBounds(60, 255, 250, 20);
        contentPane.add(lblNoTienes);

        btnCrearCuenta = new JButton("Crear Cuenta Nueva");
        btnCrearCuenta.setBounds(110, 290, 200, 30);
        contentPane.add(btnCrearCuenta);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        btnIngresar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                accionIngresar();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiar();
            }
        });

        btnSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        btnCrearCuenta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                coordinador.mostrarRegistroUsuario();
            }
        });

        txtPassword.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                    accionIngresar();
            }
        });

        txtUsuario.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                    txtPassword.requestFocus();
            }
        });
    }

    private void accionIngresar() {
        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword());
        if (usuario.isEmpty()) {
            lblMensaje.setText("El usuario es obligatorio.");
            txtUsuario.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            lblMensaje.setText("La contrasena es obligatoria.");
            txtPassword.requestFocus();
            return;
        }
        String error = coordinador.login(usuario, password);
        if (error != null) {
            lblMensaje.setText(error);
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }

    public void limpiar() {
        txtUsuario.setText("");
        txtPassword.setText("");
        lblMensaje.setText(" ");
        txtUsuario.requestFocus();
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
