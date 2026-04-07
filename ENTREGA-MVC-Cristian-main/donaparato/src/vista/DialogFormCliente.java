package vista;

import coordinador.Coordinador;
import modelo.vo.ClienteVO;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DialogFormCliente extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JLabel lblTitulo;
    private JLabel lblNombre;
    private JTextField txtNombre;
    private JLabel lblApellido;
    private JTextField txtApellido;
    private JLabel lblEdad;
    private JTextField txtEdad;
    private JLabel lblTelefono;
    private JTextField txtTelefono;
    private JLabel lblTipo;
    private JComboBox<String> cmbTipo;
    private JLabel lblMensaje;

    private int idActual = 0;

    private Coordinador coordinador;

    public DialogFormCliente(JFrame parent) {
        super(parent, true);
        setTitle("Cliente");
        setBounds(100, 100, 400, 330);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        lblTitulo = new JLabel("Datos del Cliente");
        lblTitulo.setBounds(120, 10, 180, 25);
        contentPanel.add(lblTitulo);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 50, 100, 25);
        contentPanel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 50, 220, 25);
        contentPanel.add(txtNombre);
        txtNombre.setColumns(10);

        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 90, 100, 25);
        contentPanel.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(130, 90, 220, 25);
        contentPanel.add(txtApellido);
        txtApellido.setColumns(10);

        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 130, 100, 25);
        contentPanel.add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(130, 130, 80, 25);
        contentPanel.add(txtEdad);
        txtEdad.setColumns(10);

        lblTelefono = new JLabel("Telefono:");
        lblTelefono.setBounds(20, 170, 100, 25);
        contentPanel.add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(130, 170, 180, 25);
        contentPanel.add(txtTelefono);
        txtTelefono.setColumns(10);

        lblTipo = new JLabel("Tipo (A/B/C):");
        lblTipo.setBounds(20, 210, 100, 25);
        contentPanel.add(lblTipo);

        cmbTipo = new JComboBox<>(new String[] { "Sin tipo", "A", "B", "C" });
        cmbTipo.setBounds(130, 210, 100, 25);
        contentPanel.add(cmbTipo);

        lblMensaje = new JLabel(" ");
        lblMensaje.setBounds(20, 245, 360, 20);
        contentPanel.add(lblMensaje);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setActionCommand("OK");
        buttonPane.add(btnGuardar);
        getRootPane().setDefaultButton(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setActionCommand("Cancel");
        buttonPane.add(btnCancelar);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String tipoVal = cmbTipo.getSelectedIndex() == 0
                        ? null
                        : (String) cmbTipo.getSelectedItem();
                int edad = 0;
                try {
                    edad = Integer.parseInt(txtEdad.getText().trim());
                } catch (NumberFormatException ex) {
                    lblMensaje.setText("La edad debe ser un numero.");
                    return;
                }
                ClienteVO c = new ClienteVO(idActual,
                        txtNombre.getText().trim(),
                        txtApellido.getText().trim(),
                        edad,
                        txtTelefono.getText().trim(),
                        tipoVal);
                String err = coordinador.guardarCliente(c);
                if (err == null) {
                    JOptionPane.showMessageDialog(DialogFormCliente.this,
                            idActual == 0 ? "Cliente registrado." : "Cliente actualizado.");
                    setVisible(false);
                } else {
                    lblMensaje.setText(err);
                }
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    public void cargar(ClienteVO cliente) {
        if (cliente == null) {
            idActual = 0;
            setTitle("Nuevo Cliente");
            txtNombre.setText("");
            txtApellido.setText("");
            txtEdad.setText("");
            txtTelefono.setText("");
            cmbTipo.setSelectedIndex(0);
        } else {
            idActual = cliente.getId();
            setTitle("Editar Cliente");
            txtNombre.setText(cliente.getNombre());
            txtApellido.setText(cliente.getApellido());
            txtEdad.setText(String.valueOf(cliente.getEdad()));
            txtTelefono.setText(cliente.getTelefono());
            String tipo = cliente.getTipo();
            cmbTipo.setSelectedItem(tipo != null ? tipo : "Sin tipo");
        }
        lblMensaje.setText(" ");
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
