package modelo.dao;

import modelo.vo.ProductoVO;
import java.util.List;

public interface IProductoDAO {
    int insertar(ProductoVO p);

    boolean actualizar(ProductoVO p);

    boolean eliminar(int id);

    boolean actualizarStock(int id, int nuevoStock);

    ProductoVO buscarPorId(int id);

    List<ProductoVO> buscarPorNombre(String texto);

    List<ProductoVO> listarTodos();
}
