package modelo.dao;

import modelo.vo.UsuarioVO;
import java.util.List;

public interface IUsuarioDAO {
    int insertar(UsuarioVO u);

    boolean actualizar(UsuarioVO u);

    boolean cambiarPassword(int id, String hashNuevo);

    boolean cambiarEstado(int id, boolean activo);

    boolean eliminar(int id);

    UsuarioVO buscarPorUsername(String username);

    UsuarioVO buscarPorId(int id);

    List<UsuarioVO> listarTodos();
}
