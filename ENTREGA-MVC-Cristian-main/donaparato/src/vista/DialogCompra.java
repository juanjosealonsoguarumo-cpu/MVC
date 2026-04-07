package vista;

import coordinador.Coordinador;
import modelo.dto.ClienteDTO;
import modelo.dto.CompraDTO;
import modelo.vo.ProductoVO;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DialogCompra extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JComboBox<ClienteDTO> cmbCliente;
    private JComboBox<ProductoVO> cmbProducto;
    private JTextField txtCantidad;
    private JLabel lblSubtotal;
    private JLabel lblDescuento;
    private JLabel lblTotal;
    private JLabel lblMensajeDescuento;
    private JLabel lblMensaje;
    private JButton btnCalcular;
    private JButton btnConfirmar;
    private JButton btnLimpiar;

    private CompraDTO compraCalculada;
    private int idClienteSel;
    private int idProductoSel;

    private Coordinador coordinador;

    public DialogCompra(MenuPrincipal menuPrincipal) {
        super(menuPrincipal, false);
        setTitle("Realizar Compra");
        setBounds(100, 100, 460, 420);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setBounds(20, 20, 90, 25);
        contentPanel.add(lblCliente);

        cmbCliente = new JComboBox<>();
        cmbCliente.setBounds(115, 20, 300, 25);
        contentPanel.add(cmbCliente);

        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(20, 60, 90, 25);
        contentPanel.add(lblProducto);

        cmbProducto = new JComboBox<>();
        cmbProducto.setBounds(115, 60, 300, 25);
        contentPanel.add(cmbProducto);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(20, 100, 90, 25);
        contentPanel.add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(115, 100, 80, 25);
        contentPanel.add(txtCantidad);
        txtCantidad.setColumns(10);

        JLabel lblSubtotalTxt = new JLabel("Subtotal:");
        lblSubtotalTxt.setBounds(20, 150, 90, 25);
        contentPanel.add(lblSubtotalTxt);

        lblSubtotal = new JLabel("---");
        lblSubtotal.setBounds(115, 150, 200, 25);
        contentPanel.add(lblSubtotal);

        JLabel lblDescuentoTxt = new JLabel("Descuento:");
        lblDescuentoTxt.setBounds(20, 185, 90, 25);
        contentPanel.add(lblDescuentoTxt);

        lblDescuento = new JLabel("---");
        lblDescuento.setBounds(115, 185, 200, 25);
        contentPanel.add(lblDescuento);

        JLabel lblTotalTxt = new JLabel("TOTAL:");
        lblTotalTxt.setBounds(20, 220, 90, 25);
        contentPanel.add(lblTotalTxt);

        lblTotal = new JLabel("---");
        lblTotal.setBounds(115, 220, 200, 25);
        contentPanel.add(lblTotal);

        lblMensajeDescuento = new JLabel(" ");
        lblMensajeDescuento.setBounds(20, 255, 400, 20);
        contentPanel.add(lblMensajeDescuento);

        lblMensaje = new JLabel(" ");
        lblMensaje.setBounds(20, 280, 400, 20);
        contentPanel.add(lblMensaje);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        btnCalcular = new JButton("Calcular");
        btnConfirmar = new JButton("Confirmar Compra");
        btnLimpiar = new JButton("Limpiar");
        JButton btnCerrar = new JButton("Cerrar");
        btnConfirmar.setEnabled(false);
        buttonPane.add(btnCalcular);
        buttonPane.add(btnConfirmar);
        buttonPane.add(btnLimpiar);
        buttonPane.add(btnCerrar);

        btnCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                accionCalcular();
            }
        });

        btnConfirmar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                accionConfirmar();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiar();
            }
        });

        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    private void accionCalcular() {
        ClienteDTO cl = (ClienteDTO) cmbCliente.getSelectedItem();
        ProductoVO pr = (ProductoVO) cmbProducto.getSelectedItem();
        if (cl == null) {
            lblMensaje.setText("Seleccione un cliente.");
            return;
        }
        if (pr == null) {
            lblMensaje.setText("Seleccione un producto.");
            return;
        }
        int cantidad = 0;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
        } catch (NumberFormatException ex) {
            lblMensaje.setText("Cantidad invalida.");
            return;
        }
        if (cantidad <= 0) {
            lblMensaje.setText("La cantidad debe ser mayor a 0.");
            return;
        }

        idClienteSel = cl.getId();
        idProductoSel = pr.getId();
        compraCalculada = coordinador.calcularCompra(idClienteSel, idProductoSel, cantidad);
        if (compraCalculada == null) {
            lblMensaje.setText("Error al calcular.");
            return;
        }

        lblSubtotal.setText(String.format("$ %,.2f", compraCalculada.getSubtotal()));
        lblDescuento.setText(String.format("$ %,.2f", compraCalculada.getDescuento()));
        lblTotal.setText(String.format("$ %,.2f", compraCalculada.getTotalFinal()));
        lblMensajeDescuento.setText(compraCalculada.getMensajeDescuento());
        lblMensaje.setText(" ");
        btnConfirmar.setEnabled(true);
    }

    private void accionConfirmar() {
        if (compraCalculada == null)
            return;
        String err = coordinador.confirmarCompra(idClienteSel, idProductoSel, compraCalculada);
        if (err == null) {
            JOptionPane.showMessageDialog(this,
                    "Compra registrada.\nTotal pagado: " +
                            String.format("$ %,.2f", compraCalculada.getTotalFinal()));
            limpiar();
        } else {
            lblMensaje.setText(err);
        }
    }

    public void limpiar() {
        txtCantidad.setText("");
        lblSubtotal.setText("---");
        lblDescuento.setText("---");
        lblTotal.setText("---");
        lblMensajeDescuento.setText(" ");
        lblMensaje.setText(" ");
        btnConfirmar.setEnabled(false);
        compraCalculada = null;
        cargarCombos();
    }

    private void cargarCombos() {
        DefaultComboBoxModel<ClienteDTO> mCli = new DefaultComboBoxModel<>();
        for (ClienteDTO c : coordinador.listarClientes())
            mCli.addElement(c);
        cmbCliente.setModel(mCli);

        DefaultComboBoxModel<ProductoVO> mPro = new DefaultComboBoxModel<>();
        for (ProductoVO p : coordinador.listarProductos())
            mPro.addElement(p);
        cmbProducto.setModel(mPro);
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
