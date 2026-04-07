package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import coordinador.Coordinador;
import modelo.dto.UsuarioDTO;

public class DialogUsuarios extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollPane;
    private JLabel lblTotal;

    private JTextField txtUsername;
    private JTextField txtNombreCompleto;
    private JComboBox<String> cmbRol;
    private JCheckBox chkActivo;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmarPassword;
    private JLabel lblMensaje;

    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnEliminar;
    private JButton btnCerrar;

    private static final String[] COLUMNAS = { "ID", "Username", "Nombre", "Rol", "Activo" };

    private int idSeleccionado = -1;
    private boolean modoNuevo = false;

    private Coordinador coordinador;

    public DialogUsuarios(MenuPrincipal menuPrincipal) {
        super(menuPrincipal, false);
        setTitle("Gestion de Usuarios  [Solo Administrador]");
        setBounds(100, 100, 700, 540);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        scrollPane = new JScrollPane(tablaUsuarios);
        scrollPane.setBounds(10, 10, 660, 180);
        contentPanel.add(scrollPane);

        lblTotal = new JLabel("Total: 0");
        lblTotal.setBounds(10, 195, 150, 20);
        contentPanel.add(lblTotal);

        JLabel lblSep = new JLabel("------ Detalle / Edicion ------");
        lblSep.setBounds(10, 215, 300, 20);
        contentPanel.add(lblSep);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(10, 245, 100, 25);
        contentPanel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(115, 245, 160, 25);
        contentPanel.add(txtUsername);
        txtUsername.setColumns(10);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(290, 245, 80, 25);
        contentPanel.add(lblNombre);

        txtNombreCompleto = new JTextField();
        txtNombreCompleto.setBounds(375, 245, 190, 25);
        contentPanel.add(txtNombreCompleto);
        txtNombreCompleto.setColumns(10);

        JLabel lblRol = new JLabel("Rol:");
        lblRol.setBounds(10, 285, 100, 25);
        contentPanel.add(lblRol);

        cmbRol = new JComboBox<>(new String[] { "ADMIN", "USUARIO" });
        cmbRol.setBounds(115, 285, 120, 25);
        contentPanel.add(cmbRol);

        JLabel lblActivo = new JLabel("Activo:");
        lblActivo.setBounds(250, 285, 60, 25);
        contentPanel.add(lblActivo);

        chkActivo = new JCheckBox();
        chkActivo.setBounds(315, 285, 30, 25);
        chkActivo.setSelected(true);
        contentPanel.add(chkActivo);

        JLabel lblPwd = new JLabel("Contrasena:");
        lblPwd.setBounds(10, 325, 100, 25);
        contentPanel.add(lblPwd);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(115, 325, 160, 25);
        contentPanel.add(txtPassword);

        JLabel lblConf = new JLabel("Confirmar:");
        lblConf.setBounds(290, 325, 80, 25);
        contentPanel.add(lblConf);

        txtConfirmarPassword = new JPasswordField();
        txtConfirmarPassword.setBounds(375, 325, 160, 25);
        contentPanel.add(txtConfirmarPassword);

        lblMensaje = new JLabel(" ");
        lblMensaje.setBounds(10, 360, 560, 20);
        contentPanel.add(lblMensaje);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnEliminar = new JButton("Eliminar");
        btnCerrar = new JButton("Cerrar");
        buttonPane.add(btnNuevo);
        buttonPane.add(btnGuardar);
        buttonPane.add(btnEliminar);
        buttonPane.add(btnCerrar);

        tablaUsuarios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting())
                    cargarFila();
            }
        });

        btnNuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                idSeleccionado = -1;
                modoNuevo = true;
                limpiarFormulario();
                tablaUsuarios.clearSelection();
            }
        });

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                accionGuardar();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (idSeleccionado < 0)
                    return;
                int ok = JOptionPane.showConfirmDialog(
                        DialogUsuarios.this, "Eliminar usuario ID " + idSeleccionado + "?",
                        "Confirmar", JOptionPane.YES_NO_OPTION);
                if (ok == JOptionPane.YES_OPTION) {
                    String err = coordinador.eliminarUsuario(idSeleccionado);
                    if (err == null)
                        refrescar();
                    else
                        lblMensaje.setText(err);
                }
            }
        });

        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    private void cargarFila() {
        int fila = tablaUsuarios.getSelectedRow();
        if (fila < 0)
            return;
        idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        modoNuevo = false;
        txtUsername.setText((String) modeloTabla.getValueAt(fila, 1));
        txtNombreCompleto.setText((String) modeloTabla.getValueAt(fila, 2));
        cmbRol.setSelectedItem(modeloTabla.getValueAt(fila, 3));
        chkActivo.setSelected("Si".equals(modeloTabla.getValueAt(fila, 4)));
        txtPassword.setText("");
        txtConfirmarPassword.setText("");
        lblMensaje.setText(" ");
    }

    private void accionGuardar() {
        String error;
        if (modoNuevo) {
            error = coordinador.registrarUsuario(
                    txtUsername.getText(),
                    new String(txtPassword.getPassword()),
                    new String(txtConfirmarPassword.getPassword()),
                    (String) cmbRol.getSelectedItem(),
                    txtNombreCompleto.getText());
        } else {
            String nuevaPwd = new String(txtPassword.getPassword());
            if (!nuevaPwd.isEmpty()) {
                error = coordinador.resetearPassword(
                        idSeleccionado, nuevaPwd,
                        new String(txtConfirmarPassword.getPassword()));
                if (error != null) {
                    lblMensaje.setText(error);
                    return;
                }
            }
            error = coordinador.actualizarUsuario(
                    idSeleccionado,
                    txtUsername.getText(),
                    (String) cmbRol.getSelectedItem(),
                    txtNombreCompleto.getText(),
                    chkActivo.isSelected());
        }
        if (error == null) {
            lblMensaje.setText(modoNuevo ? "Usuario creado." : "Usuario actualizado.");
            refrescar();
        } else {
            lblMensaje.setText(error);
        }
    }

    public void refrescar() {
        List<UsuarioDTO> lista = coordinador.listarUsuarios();
        modeloTabla.setRowCount(0);
        for (UsuarioDTO u : lista) {
            modeloTabla.addRow(new Object[] {
                    u.getId(), u.getUsername(), u.getNombreCompleto(),
                    u.getRol(), u.isActivo() ? "Si" : "No"
            });
        }
        lblTotal.setText("Total: " + lista.size());
        limpiarFormulario();
    }

    private void limpiarFormulario() {
        txtUsername.setText("");
        txtNombreCompleto.setText("");
        cmbRol.setSelectedIndex(0);
        chkActivo.setSelected(true);
        txtPassword.setText("");
        txtConfirmarPassword.setText("");
        lblMensaje.setText(" ");
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
