package modelo.dao;

import modelo.vo.ClienteVO;
import java.util.List;

public interface IClienteDAO {
    int insertar(ClienteVO c);

    boolean actualizar(ClienteVO c);

    boolean eliminar(int id);

    ClienteVO buscarPorId(int id);

    List<ClienteVO> buscarPorNombre(String texto);

    List<ClienteVO> listarTodos();
}
