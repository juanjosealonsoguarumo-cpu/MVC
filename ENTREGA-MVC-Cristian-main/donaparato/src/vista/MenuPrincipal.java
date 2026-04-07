package vista;

import coordinador.Coordinador;
import modelo.vo.UsuarioVO;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

// CORRECCIÓN: cambiado de JDialog a JFrame para que los diálogos hijos
// puedan recibirlo como JFrame en su constructor (DialogClientes, etc.)
public class MenuPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JLabel lblTitulo;
    private JLabel lblUsuarioActivo;
    private JButton btnClientes;
    private JButton btnProductos;
    private JButton btnNuevaCompra;
    private JButton btnHistorial;
    private JButton btnUsuarios;
    private JButton btnCambiarPassword;
    private JButton btnCerrarSesion;

    private Coordinador coordinador;

    public MenuPrincipal() {
        setTitle("DON APARATO - Menu Principal");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 420, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        lblTitulo = new JLabel("DON APARATO");
        lblTitulo.setBounds(130, 15, 200, 30);
        contentPane.add(lblTitulo);

        lblUsuarioActivo = new JLabel("Usuario: -");
        lblUsuarioActivo.setBounds(20, 50, 380, 20);
        contentPane.add(lblUsuarioActivo);

        btnClientes = new JButton("Clientes");
        btnClientes.setBounds(30, 90, 160, 40);
        contentPane.add(btnClientes);

        btnProductos = new JButton("Productos");
        btnProductos.setBounds(210, 90, 160, 40);
        contentPane.add(btnProductos);

        btnNuevaCompra = new JButton("Realizar Compra");
        btnNuevaCompra.setBounds(30, 145, 160, 40);
        contentPane.add(btnNuevaCompra);

        btnHistorial = new JButton("Historial Compras");
        btnHistorial.setBounds(210, 145, 160, 40);
        contentPane.add(btnHistorial);

        btnUsuarios = new JButton("Gestion Usuarios");
        btnUsuarios.setBounds(30, 200, 160, 40);
        contentPane.add(btnUsuarios);

        btnCambiarPassword = new JButton("Cambiar Contrasena");
        btnCambiarPassword.setBounds(210, 200, 160, 40);
        contentPane.add(btnCambiarPassword);

        btnCerrarSesion = new JButton("Cerrar Sesion");
        btnCerrarSesion.setBounds(120, 270, 160, 40);
        contentPane.add(btnCerrarSesion);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int r = JOptionPane.showConfirmDialog(
                        MenuPrincipal.this, "Desea salir del sistema?", "Salir",
                        JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION)
                    System.exit(0);
            }
        });

        btnClientes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { coordinador.mostrarClientes(); }
        });

        btnProductos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { coordinador.mostrarProductos(); }
        });

        btnNuevaCompra.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { coordinador.mostrarCompra(); }
        });

        btnHistorial.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { coordinador.mostrarHistorial(); }
        });

        btnUsuarios.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { coordinador.mostrarUsuarios(); }
        });

        btnCambiarPassword.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { coordinador.mostrarCambiarPassword(); }
        });

        btnCerrarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int r = JOptionPane.showConfirmDialog(
                        MenuPrincipal.this, "Desea cerrar la sesion?", "Cerrar Sesion",
                        JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION)
                    coordinador.cerrarSesion();
            }
        });
    }

    public void configurarRol(UsuarioVO usuario) {
        lblUsuarioActivo.setText(
                "Usuario: " + usuario.getNombreCompleto() + "  |  Rol: " + usuario.getRol());
        btnUsuarios.setVisible(usuario.esAdmin());
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
