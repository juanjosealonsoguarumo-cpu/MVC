package modelo.dao;

import modelo.vo.CompraVO;
import java.util.List;

public interface ICompraDAO {
    int insertar(CompraVO c);

    List<CompraVO> listarTodas();

    List<CompraVO> listarPorCliente(int idCliente);
}
