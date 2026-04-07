package modelo.dao;

import db.Conexion;
import modelo.vo.UsuarioVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImpl implements IUsuarioDAO {

    private Connection getConn() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public int insertar(UsuarioVO u) {
        String sql = "INSERT INTO usuarios (username,password,rol,nombre_completo,activo) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRol());
            ps.setString(4, u.getNombreCompleto());
            ps.setInt(5, u.isActivo() ? 1 : 0);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next())
                return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return -1;
    }

    @Override
    public boolean actualizar(UsuarioVO u) {
        String sql = "UPDATE usuarios SET username=?,rol=?,nombre_completo=?,activo=? WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getRol());
            ps.setString(3, u.getNombreCompleto());
            ps.setInt(4, u.isActivo() ? 1 : 0);
            ps.setInt(5, u.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean cambiarPassword(int id, String hashNuevo) {
        String sql = "UPDATE usuarios SET password=? WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, hashNuevo);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean cambiarEstado(int id, boolean activo) {
        String sql = "UPDATE usuarios SET activo=? WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, activo ? 1 : 0);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return false;
    }

    @Override
    public UsuarioVO buscarPorUsername(String username) {
        String sql = "SELECT * FROM usuarios WHERE username=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return mapear(rs);
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return null;
    }

    @Override
    public UsuarioVO buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return mapear(rs);
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<UsuarioVO> listarTodos() {
        List<UsuarioVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY rol, username";
        try (Statement st = getConn().createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("[UsuarioDAO] " + e.getMessage());
        }
        return lista;
    }

    private UsuarioVO mapear(ResultSet rs) throws SQLException {
        return new UsuarioVO(
                rs.getInt("id"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("rol"),
                rs.getString("nombre_completo"),
                rs.getInt("activo") == 1);
    }
}
