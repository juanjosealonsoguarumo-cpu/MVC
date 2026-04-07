package vista;

import coordinador.Coordinador;
import modelo.dto.CompraDTO;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class DialogHistorial extends JDialog {

    private static final long serialVersionUID = 1L;

    private final JPanel contentPanel = new JPanel();

    private JTable tablaCompras;
    private DefaultTableModel modeloTabla;
    private JScrollPane scrollPane;
    private JLabel lblTotal;
    private JLabel lblTotalVentas;

    private static final String[] COLUMNAS = {
        "ID", "Cliente", "Producto", "Cant.", "Subtotal", "Descuento", "Total", "Tipo", "Fecha"
    };
    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    private Coordinador coordinador;

    public DialogHistorial(MenuPrincipal menuPrincipal) {
        super(menuPrincipal, false);
        setTitle("Historial de Compras");
        setBounds(100, 100, 850, 430);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tablaCompras = new JTable(modeloTabla);
        tablaCompras.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        scrollPane = new JScrollPane(tablaCompras);
        scrollPane.setBounds(10, 10, 815, 300);
        contentPanel.add(scrollPane);

        lblTotal = new JLabel("Registros: 0");
        lblTotal.setBounds(10, 320, 200, 20);
        contentPanel.add(lblTotal);

        lblTotalVentas = new JLabel("Total ventas: $ 0");
        lblTotalVentas.setBounds(220, 320, 300, 20);
        contentPanel.add(lblTotalVentas);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        JButton btnRefrescar = new JButton("Actualizar");
        JButton btnCerrar = new JButton("Cerrar");
        buttonPane.add(btnRefrescar);
        buttonPane.add(btnCerrar);

        btnRefrescar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { refrescar(); }
        });

        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { setVisible(false); }
        });
    }

    public void refrescar() {
        List<CompraDTO> lista = coordinador.listarCompras();
        modeloTabla.setRowCount(0);
        // CORRECCIÓN: usar BigDecimal en lugar de double para acumular totales
        BigDecimal totalVentas = BigDecimal.ZERO;
        for (CompraDTO c : lista) {
            String fecha = c.getFecha() != null ? SDF.format(c.getFecha()) : "";
            modeloTabla.addRow(new Object[]{
                c.getId(),
                c.getNombreCliente(),
                c.getNombreProducto(),
                c.getCantidad(),
                String.format("$ %,.2f", c.getSubtotal()),
                String.format("$ %,.2f", c.getDescuento()),
                String.format("$ %,.2f", c.getTotalFinal()),
                c.getTipoCliente() != null ? c.getTipoCliente() : "Sin tipo",
                fecha
            });
            if (c.getTotalFinal() != null)
                totalVentas = totalVentas.add(c.getTotalFinal());
        }
        lblTotal.setText("Registros: " + lista.size());
        lblTotalVentas.setText(String.format("Total ventas: $ %,.2f", totalVentas));
    }

    public void setCoordinador(Coordinador coordinador) {
        this.coordinador = coordinador;
    }
}
