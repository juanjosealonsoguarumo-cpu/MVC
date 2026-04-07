package vista;

import coordinador.Coordinador;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DialogRegistroUsuario extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JTextField txtNombreCompleto;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmar;
    private JLabel lblMensaje;
    private JLabel lblTitulo;
    private JLabel lblNombreCompleto;
    private JLabel lblUsername;
    private JLabel lblPassword;
    private JLabel lblConfirmar;

    private Coordinador coordinador;

    public DialogRegistroUsuario(JFrame parent) {
        super(parent, true);
        setTitle("Crear Cuenta Nueva");
        setBounds(100, 100, 420, 360);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        lblTitulo = new JLabel("Crear Cuenta Nueva");
        lblTitulo.setBounds(110, 10, 200, 25);
        contentPanel.add(lblTitulo);

        lblNombreCompleto = new JLabel("Nombre completo:");
        lblNombreCompleto.setBounds(30, 50, 130, 25);
        contentPanel.add(lblNombreCompleto);

        txtNombreCompleto = new JTextField();
        txtNombreCompleto.setBounds(165, 50, 200, 25);
        contentPanel.add(txtNombreCompleto);
        txtNombreCompleto.setColumns(10);

        lblUsername = new JLabel("Usuario (login):");
        lblUsername.setBounds(30, 90, 130, 25);
        contentPanel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(165, 90, 200, 25);
        contentPanel.add(txtUsername);
        txtUsername.setColumns(10);

        lblPassword = new JLabel("Contrasena:");
        lblPassword.setBounds(30, 130, 130, 25);
        contentPanel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(165, 130, 200, 25);
        contentPanel.add(txtPassword);

        lblConfirmar = new JLabel("Confirmar:");
        lblConfirmar.setBounds(30, 170, 130, 25);
        contentPanel.add(lblConfirmar);

        txtConfirmar = new JPasswordField();
        txtConfirmar.setBounds(165, 170, 200, 25);
        contentPanel.add(txtConfirmar);

        JLabel lblNota = new JLabel("La cuenta se crea con rol USUARIO.");
        lblNota.setBounds(30, 205, 350, 20);
        contentPanel.add(lblNota);

        lblMensaje = new JLabel(" ");
        lblMensaje.setBounds(30, 230, 360, 20);
        contentPanel.add(lblMensaje);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        JButton btnRegistrar = new JButton("Crear Cuenta");
        btnRegistrar.setActionCommand("Registrar");
        buttonPane.add(btnRegistrar);
        getRootPane().setDefaultButton(btnRegistrar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setActionCommand("Limpiar");
        buttonPane.add(btnLimpiar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setActionCommand("Cancel");
        buttonPane.add(btnCancelar);

        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String error = coordinador.registrarsePublico(
                        txtUsername.getText(),
                        new String(txtPassword.getPassword()),
                        new String(txtConfirmar.getPassword()),
                        txtNombreCompleto.getText());
                if (error == null) {
                    lblMensaje.setText("Cuenta creada. Ya puede iniciar sesion.");
                    limpiar();
                } else {
                    lblMensaje.setText(error);
                }
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiar();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    public void limpiar() {
        txtNombreCompleto.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtConfirmar.setText("");
        lblMensaje.setText(" ");
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
