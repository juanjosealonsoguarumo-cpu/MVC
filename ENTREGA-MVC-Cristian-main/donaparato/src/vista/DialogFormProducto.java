package vista;

import coordinador.Coordinador;
import modelo.vo.ProductoVO;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.math.BigDecimal;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DialogFormProducto extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JLabel lblTitulo;
    private JLabel lblNombre;
    private JTextField txtNombre;
    private JLabel lblValor;
    private JTextField txtValor;
    private JLabel lblStock;
    private JTextField txtStock;
    private JLabel lblCategoria;
    private JTextField txtCategoria;
    private JLabel lblMensaje;

    private int idActual = 0;

    private Coordinador coordinador;

    public DialogFormProducto(JFrame parent) {
        super(parent, true);
        setTitle("Producto");
        setBounds(100, 100, 400, 310);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        lblTitulo = new JLabel("Datos del Producto");
        lblTitulo.setBounds(120, 10, 180, 25);
        contentPanel.add(lblTitulo);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 50, 100, 25);
        contentPanel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 50, 220, 25);
        contentPanel.add(txtNombre);
        txtNombre.setColumns(10);

        lblValor = new JLabel("Valor unitario:");
        lblValor.setBounds(20, 90, 100, 25);
        contentPanel.add(lblValor);

        txtValor = new JTextField();
        txtValor.setBounds(130, 90, 140, 25);
        contentPanel.add(txtValor);
        txtValor.setColumns(10);

        lblStock = new JLabel("Stock:");
        lblStock.setBounds(20, 130, 100, 25);
        contentPanel.add(lblStock);

        txtStock = new JTextField();
        txtStock.setBounds(130, 130, 80, 25);
        contentPanel.add(txtStock);
        txtStock.setColumns(10);

        lblCategoria = new JLabel("Categoria:");
        lblCategoria.setBounds(20, 170, 100, 25);
        contentPanel.add(lblCategoria);

        txtCategoria = new JTextField();
        txtCategoria.setBounds(130, 170, 180, 25);
        contentPanel.add(txtCategoria);
        txtCategoria.setColumns(10);

        lblMensaje = new JLabel(" ");
        lblMensaje.setBounds(20, 205, 360, 20);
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
                double valor = 0;
                int stock = 0;

                try {
                    valor = Double.parseDouble(
                            txtValor.getText().trim().replace(",", "."));
                } catch (NumberFormatException ex) {
                    lblMensaje.setText("El valor debe ser un numero.");
                    return;
                }

                try {
                    stock = Integer.parseInt(txtStock.getText().trim());
                } catch (NumberFormatException ex) {
                    lblMensaje.setText("El stock debe ser un numero entero.");
                    return;
                }

                String cat = txtCategoria.getText().trim();

                ProductoVO p = new ProductoVO(
                        idActual,
                        txtNombre.getText().trim(),
                        BigDecimal.valueOf(valor),
                        stock,
                        cat.isEmpty() ? "General" : cat);

                String err = coordinador.guardarProducto(p);

                if (err == null) {
                    JOptionPane.showMessageDialog(
                            DialogFormProducto.this,
                            idActual == 0
                                    ? "Producto registrado."
                                    : "Producto actualizado.");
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

    public void cargar(ProductoVO producto) {
        if (producto == null) {
            idActual = 0;
            setTitle("Nuevo Producto");
            txtNombre.setText("");
            txtValor.setText("");
            txtStock.setText("");
            txtCategoria.setText("");
        } else {
            idActual = producto.getId();
            setTitle("Editar Producto");
            txtNombre.setText(producto.getNombre());
            txtValor.setText(
                    producto.getValorUnitario().toString());
            txtStock.setText(
                    String.valueOf(producto.getStock()));
            txtCategoria.setText(
                    producto.getCategoria() != null
                            ? producto.getCategoria()
                            : "");
        }

        lblMensaje.setText(" ");
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}