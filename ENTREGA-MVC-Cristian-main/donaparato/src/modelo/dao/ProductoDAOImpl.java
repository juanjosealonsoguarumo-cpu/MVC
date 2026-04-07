package modelo.dao;

import db.Conexion;
import modelo.vo.ProductoVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements IProductoDAO {

    private Connection getConn() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public int insertar(ProductoVO p) {
        String sql = "INSERT INTO productos (nombre,valor_unitario,stock,categoria) VALUES(?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setBigDecimal(2, p.getValorUnitario());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.getCategoria());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next())
                return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] " + e.getMessage());
        }
        return -1;
    }

    @Override
    public boolean actualizar(ProductoVO p) {
        String sql = "UPDATE productos SET nombre=?,valor_unitario=?,stock=?,categoria=? WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setBigDecimal(2, p.getValorUnitario());
            ps.setInt(3, p.getStock());
            ps.setString(4, p.getCategoria());
            ps.setInt(5, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean actualizarStock(int id, int nuevoStock) {
        String sql = "UPDATE productos SET stock=? WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public ProductoVO buscarPorId(int id) {
        String sql = "SELECT * FROM productos WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return mapear(rs);
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<ProductoVO> buscarPorNombre(String texto) {
        List<ProductoVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos WHERE nombre LIKE ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next())
                lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<ProductoVO> listarTodos() {
        List<ProductoVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos ORDER BY nombre";
        try (Statement st = getConn().createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("[ProductoDAO] " + e.getMessage());
        }
        return lista;
    }

    private ProductoVO mapear(ResultSet rs) throws SQLException {
        return new ProductoVO(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getBigDecimal("valor_unitario"),
                rs.getInt("stock"),
                rs.getString("categoria"));
    }
}
