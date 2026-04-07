package modelo.dao;

import db.Conexion;
import modelo.vo.CompraVO;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CompraDAOImpl implements ICompraDAO {

    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private Connection getConn() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public int insertar(CompraVO c) {
        String sql = "INSERT INTO compras " +
                "(id_cliente,id_producto,cantidad,valor_unitario,subtotal,descuento,total_final,tipo_cliente,fecha) " +
                "VALUES(?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getIdCliente());
            ps.setInt(2, c.getIdProducto());
            ps.setInt(3, c.getCantidad());
            ps.setBigDecimal(4, c.getValorUnitario());
            ps.setBigDecimal(5, c.getSubtotal());
            ps.setBigDecimal(6, c.getDescuento());
            ps.setBigDecimal(7, c.getTotalFinal());
            ps.setString(8, c.getTipoCliente());
            ps.setString(9, SDF.format(c.getFecha() != null ? c.getFecha() : new Date()));
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next())
                return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[CompraDAO] " + e.getMessage());
        }
        return -1;
    }

    @Override
    public List<CompraVO> listarTodas() {
        List<CompraVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM compras ORDER BY fecha DESC";
        try (Statement st = getConn().createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("[CompraDAO] " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<CompraVO> listarPorCliente(int idCliente) {
        List<CompraVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM compras WHERE id_cliente=? ORDER BY fecha DESC";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next())
                lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("[CompraDAO] " + e.getMessage());
        }
        return lista;
    }

    private CompraVO mapear(ResultSet rs) throws SQLException {
        CompraVO c = new CompraVO();
        c.setId(rs.getInt("id"));
        c.setIdCliente(rs.getInt("id_cliente"));
        c.setIdProducto(rs.getInt("id_producto"));
        c.setCantidad(rs.getInt("cantidad"));
        c.setValorUnitario(rs.getBigDecimal("valor_unitario"));
        c.setSubtotal(rs.getBigDecimal("subtotal"));
        c.setDescuento(rs.getBigDecimal("descuento"));
        c.setTotalFinal(rs.getBigDecimal("total_final"));
        c.setTipoCliente(rs.getString("tipo_cliente"));
        try {
            String f = rs.getString("fecha");
            if (f != null)
                c.setFecha(SDF.parse(f));
        } catch (Exception ignored) {
        }
        return c;
    }
}
