package vista;

import java.awt.BorderLayout;
import java.awt.ComponentOrientation;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;

import coordinador.Coordinador;
import modelo.vo.UsuarioVO;

public class DialogCambiarPassword extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JLabel lblInfoUsuario;
    private JPasswordField txtActual;
    private JPasswordField txtNueva;
    private JPasswordField txtConfirmar;
    private JLabel lblMensaje;

    private Coordinador coordinador;

    public DialogCambiarPassword(MenuPrincipal menuPrincipal) {

        super(menuPrincipal, true);

        setTitle("Cambiar Contrasena");

        // SOLUCION ERROR TEXTO INVERTIDO
        setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);

        setBounds(100, 100, 400, 280);
        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblTitulo = new JLabel("Cambiar Contrasena");
        lblTitulo.setBounds(120, 10, 200, 25);
        contentPanel.add(lblTitulo);

        lblInfoUsuario = new JLabel(" ");
        lblInfoUsuario.setBounds(20, 40, 360, 20);
        contentPanel.add(lblInfoUsuario);

        JLabel lblActual = new JLabel("Contrasena actual:");
        lblActual.setBounds(20, 75, 130, 25);
        contentPanel.add(lblActual);

        txtActual = new JPasswordField();
        txtActual.setBounds(160, 75, 190, 25);
        contentPanel.add(txtActual);

        JLabel lblNueva = new JLabel("Nueva contrasena:");
        lblNueva.setBounds(20, 115, 130, 25);
        contentPanel.add(lblNueva);

        txtNueva = new JPasswordField();
        txtNueva.setBounds(160, 115, 190, 25);
        contentPanel.add(txtNueva);

        JLabel lblConfirmar = new JLabel("Confirmar nueva:");
        lblConfirmar.setBounds(20, 155, 130, 25);
        contentPanel.add(lblConfirmar);

        txtConfirmar = new JPasswordField();
        txtConfirmar.setBounds(160, 155, 190, 25);
        contentPanel.add(txtConfirmar);

        lblMensaje = new JLabel(" ");
        lblMensaje.setBounds(20, 190, 360, 20);
        contentPanel.add(lblMensaje);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        JButton btnCambiar = new JButton("Cambiar");
        buttonPane.add(btnCambiar);
        getRootPane().setDefaultButton(btnCambiar);

        JButton btnLimpiar = new JButton("Limpiar");
        buttonPane.add(btnLimpiar);

        JButton btnCancelar = new JButton("Cancelar");
        buttonPane.add(btnCancelar);

        btnCambiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String error =
                        coordinador.cambiarPasswordPropio(
                                new String(txtActual.getPassword()),
                                new String(txtNueva.getPassword()),
                                new String(txtConfirmar.getPassword())
                        );

                if (error == null) {
                    lblMensaje.setText("Contrasena actualizada.");
                    limpiarCampos();
                } else {
                    lblMensaje.setText(error);
                }
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    public void preparar(UsuarioVO usuario) {

        lblInfoUsuario.setText(
                "Usuario: "
                        + usuario.getNombreCompleto()
                        + " ["
                        + usuario.getRol()
                        + "]"
        );

        limpiarCampos();
    }

    private void limpiarCampos() {

        txtActual.setText("");
        txtNueva.setText("");
        txtConfirmar.setText("");
        lblMensaje.setText(" ");
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}