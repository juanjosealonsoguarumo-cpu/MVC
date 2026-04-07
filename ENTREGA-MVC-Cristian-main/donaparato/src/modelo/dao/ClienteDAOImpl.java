package modelo.dao;

import db.Conexion;
import modelo.vo.ClienteVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// CORRECCIÓN: ahora implementa IClienteDAO (antes no tenía interfaz y los @Override no compilaban)
public class ClienteDAOImpl implements IClienteDAO {

    private Connection getConn() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public int insertar(ClienteVO c) {
        String sql = "INSERT INTO clientes (nombre,apellido,edad,telefono,tipo) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setInt   (3, c.getEdad());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getTipo());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] " + e.getMessage());
        }
        return -1;
    }

    @Override
    public boolean actualizar(ClienteVO c) {
        String sql = "UPDATE clientes SET nombre=?,apellido=?,edad=?,telefono=?,tipo=? WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setInt   (3, c.getEdad());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getTipo());
            ps.setInt   (6, c.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM clientes WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public ClienteVO buscarPorId(int id) {
        String sql = "SELECT * FROM clientes WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<ClienteVO> buscarPorNombre(String texto) {
        List<ClienteVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE nombre LIKE ? OR apellido LIKE ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] " + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<ClienteVO> listarTodos() {
        List<ClienteVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes ORDER BY apellido, nombre";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] " + e.getMessage());
        }
        return lista;
    }

    private ClienteVO mapear(ResultSet rs) throws SQLException {
        return new ClienteVO(
            rs.getInt   ("id"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getInt   ("edad"),
            rs.getString("telefono"),
            rs.getString("tipo")
        );
    }
}
