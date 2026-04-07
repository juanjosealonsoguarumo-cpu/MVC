package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import coordinador.Coordinador;
import modelo.vo.ProductoVO;

public class DialogProductos extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollPane;
    private JTextField txtBuscar;
    private JLabel lblTotal;
    private JButton btnBuscar;
    private JButton btnMostrarTodos;
    private JButton btnNuevo;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnCerrar;

    private static final String[] COLUMNAS = { "ID", "Nombre", "Valor Unitario", "Stock", "Categoria" };

    private Coordinador coordinador;

    public DialogProductos(MenuPrincipal menuPrincipal) {
        super(menuPrincipal, false);
        setTitle("Productos");
        setBounds(100, 100, 650, 430);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setBounds(10, 10, 55, 25);
        contentPanel.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(70, 10, 200, 25);
        contentPanel.add(txtBuscar);
        txtBuscar.setColumns(10);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(280, 10, 90, 25);
        contentPanel.add(btnBuscar);

        btnMostrarTodos = new JButton("Todos");
        btnMostrarTodos.setBounds(380, 10, 90, 25);
        contentPanel.add(btnMostrarTodos);

        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        scrollPane = new JScrollPane(tablaProductos);
        scrollPane.setBounds(10, 45, 615, 280);
        contentPanel.add(scrollPane);

        lblTotal = new JLabel("Total: 0");
        lblTotal.setBounds(10, 335, 200, 20);
        contentPanel.add(lblTotal);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        btnNuevo = new JButton("Nuevo");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnCerrar = new JButton("Cerrar");
        buttonPane.add(btnNuevo);
        buttonPane.add(btnEditar);
        buttonPane.add(btnEliminar);
        buttonPane.add(btnCerrar);

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String texto = txtBuscar.getText().trim();
                if (!texto.isEmpty())
                    cargarTabla(coordinador.buscarProductos(texto));
                else
                    refrescar();
            }
        });

        btnMostrarTodos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refrescar();
            }
        });

        btnNuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                coordinador.mostrarFormProducto(null);
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int fila = tablaProductos.getSelectedRow();
                if (fila < 0) {
                    JOptionPane.showMessageDialog(DialogProductos.this, "Seleccione un producto.");
                    return;
                }
                int id = (int) modeloTabla.getValueAt(fila, 0);
                coordinador.mostrarFormProducto(coordinador.buscarProductoVO(id));
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int fila = tablaProductos.getSelectedRow();
                if (fila < 0) {
                    JOptionPane.showMessageDialog(DialogProductos.this, "Seleccione un producto.");
                    return;
                }
                int id = (int) modeloTabla.getValueAt(fila, 0);
                int ok = JOptionPane.showConfirmDialog(
                        DialogProductos.this, "Eliminar producto ID " + id + "?",
                        "Confirmar", JOptionPane.YES_NO_OPTION);
                if (ok == JOptionPane.YES_OPTION) {
                    String err = coordinador.eliminarProducto(id);
                    if (err == null)
                        refrescar();
                    else
                        JOptionPane.showMessageDialog(DialogProductos.this, err);
                }
            }
        });

        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    public void refrescar() {
        btnEliminar.setEnabled(coordinador.esAdmin());
        cargarTabla(coordinador.listarProductos());
    }

    private void cargarTabla(List<ProductoVO> lista) {
        modeloTabla.setRowCount(0);
        for (ProductoVO p : lista) {
            modeloTabla.addRow(new Object[] {
                    p.getId(), p.getNombre(),
                    String.format("$ %,.2f", p.getValorUnitario()),
                    p.getStock(), p.getCategoria()
            });
        }
        lblTotal.setText("Total: " + lista.size());
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
