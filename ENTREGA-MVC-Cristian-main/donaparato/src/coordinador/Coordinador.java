package coordinador;

import modelo.dao.*;
import modelo.dto.ClienteDTO;
import modelo.dto.CompraDTO;
import modelo.dto.UsuarioDTO;
import modelo.vo.*;
import util.HashUtil;
import util.Util;
import vista.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Coordinador {

    private static Coordinador instancia;

    private final IUsuarioDAO usuarioDAO;
    private final IClienteDAO clienteDAO;
    private final IProductoDAO productoDAO;
    private final ICompraDAO compraDAO;

    private UsuarioVO usuarioActivo;

    private Login login;
    private MenuPrincipal menuPrincipal;
    private DialogRegistroUsuario dialogRegistroUsuario;
    private DialogClientes dialogClientes;
    private DialogFormCliente dialogFormCliente;
    private DialogProductos dialogProductos;
    private DialogFormProducto dialogFormProducto;
    private DialogCompra dialogCompra;
    private DialogHistorial dialogHistorial;
    private DialogUsuarios dialogUsuarios;
    private DialogCambiarPassword dialogCambiarPassword;

    private Coordinador() {
        usuarioDAO  = new UsuarioDAOImpl();
        clienteDAO  = new ClienteDAOImpl();
        productoDAO = new ProductoDAOImpl();
        compraDAO   = new CompraDAOImpl();
    }

    public static Coordinador getInstancia() {
        if (instancia == null)
            instancia = new Coordinador();
        return instancia;
    }

    // =============================
    // INICIAR / LOGIN / SESION
    // =============================

    public void iniciar() {
        login = new Login();
        login.setCoordinador(this);
        login.setVisible(true);
    }

    public String login(String username, String password) {
        if (Util.esTextoVacio(username)) return "El usuario es obligatorio.";
        if (Util.esTextoVacio(password)) return "La contrasena es obligatoria.";

        UsuarioVO u = usuarioDAO.buscarPorUsername(username.trim());
        if (u == null)      return "Usuario no encontrado.";
        if (!u.isActivo())  return "Usuario inactivo.";
        if (!HashUtil.verificar(password, u.getPassword())) return "Contrasena incorrecta.";

        usuarioActivo = u;
        abrirMenu();
        return null;
    }

    private void abrirMenu() {
        if (menuPrincipal == null) {
            menuPrincipal = new MenuPrincipal();
            menuPrincipal.setCoordinador(this);
        }
        menuPrincipal.configurarRol(usuarioActivo);
        login.setVisible(false);
        menuPrincipal.setVisible(true);
        menuPrincipal.toFront();
    }

    public void cerrarSesion() {
        usuarioActivo = null;
        cerrarDialogos();
        if (menuPrincipal != null) menuPrincipal.setVisible(false);
        login.limpiar();
        login.setVisible(true);
        login.toFront();
    }

    private void cerrarDialogos() {
        if (dialogRegistroUsuario != null) dialogRegistroUsuario.setVisible(false);
        if (dialogClientes != null)        dialogClientes.setVisible(false);
        if (dialogFormCliente != null)     dialogFormCliente.setVisible(false);
        if (dialogProductos != null)       dialogProductos.setVisible(false);
        if (dialogFormProducto != null)    dialogFormProducto.setVisible(false);
        if (dialogCompra != null)          dialogCompra.setVisible(false);
        if (dialogHistorial != null)       dialogHistorial.setVisible(false);
        if (dialogUsuarios != null)        dialogUsuarios.setVisible(false);
        if (dialogCambiarPassword != null) dialogCambiarPassword.setVisible(false);
    }

    public boolean esAdmin() {
        return usuarioActivo != null && usuarioActivo.esAdmin();
    }

    public UsuarioVO getUsuarioActivo() { return usuarioActivo; }

    // =============================
    // MOSTRAR VENTANAS
    // =============================

    public void mostrarRegistroUsuario() {
        if (dialogRegistroUsuario == null) {
            dialogRegistroUsuario = new DialogRegistroUsuario(login);
            dialogRegistroUsuario.setCoordinador(this);
        }
        dialogRegistroUsuario.limpiar();
        dialogRegistroUsuario.setVisible(true);
    }

    public void mostrarClientes() {
        if (dialogClientes == null) {
            dialogClientes = new DialogClientes(menuPrincipal);
            dialogClientes.setCoordinador(this);
        }
        dialogClientes.refrescar();
        dialogClientes.setVisible(true);
    }

    public void mostrarFormCliente(ClienteVO cliente) {
        if (dialogFormCliente == null) {
            dialogFormCliente = new DialogFormCliente(menuPrincipal);
            dialogFormCliente.setCoordinador(this);
        }
        dialogFormCliente.cargar(cliente);
        dialogFormCliente.setVisible(true);
        // Al cerrar el formulario refrescar la lista
        if (dialogClientes != null) dialogClientes.refrescar();
    }

    public void mostrarProductos() {
        if (dialogProductos == null) {
            dialogProductos = new DialogProductos(menuPrincipal);
            dialogProductos.setCoordinador(this);
        }
        dialogProductos.refrescar();
        dialogProductos.setVisible(true);
    }

    public void mostrarFormProducto(ProductoVO producto) {
        if (dialogFormProducto == null) {
            dialogFormProducto = new DialogFormProducto(menuPrincipal);
            dialogFormProducto.setCoordinador(this);
        }
        dialogFormProducto.cargar(producto);
        dialogFormProducto.setVisible(true);
        if (dialogProductos != null) dialogProductos.refrescar();
    }

    public void mostrarCompra() {
        if (dialogCompra == null) {
            dialogCompra = new DialogCompra(menuPrincipal);
            dialogCompra.setCoordinador(this);
        }
        dialogCompra.limpiar();
        dialogCompra.setVisible(true);
    }

    public void mostrarHistorial() {
        if (dialogHistorial == null) {
            dialogHistorial = new DialogHistorial(menuPrincipal);
            dialogHistorial.setCoordinador(this);
        }
        dialogHistorial.refrescar();
        dialogHistorial.setVisible(true);
    }

    public void mostrarUsuarios() {
        if (!esAdmin()) return;
        if (dialogUsuarios == null) {
            dialogUsuarios = new DialogUsuarios(menuPrincipal);
            dialogUsuarios.setCoordinador(this);
        }
        dialogUsuarios.refrescar();
        dialogUsuarios.setVisible(true);
    }

    public void mostrarCambiarPassword() {
        if (dialogCambiarPassword == null) {
            dialogCambiarPassword = new DialogCambiarPassword(menuPrincipal);
            dialogCambiarPassword.setCoordinador(this);
        }
        dialogCambiarPassword.preparar(usuarioActivo);
        dialogCambiarPassword.setVisible(true);
    }

    // =============================
    // CLIENTES
    // =============================

    /** Lista todos los clientes como DTO (para llenar tablas) */
    public List<ClienteDTO> listarClientesDTO() {
        return aClienteDTO(clienteDAO.listarTodos());
    }

    /** Lista todos los clientes como DTO (alias usado por DialogCompra) */
    public List<ClienteDTO> listarClientes() {
        return listarClientesDTO();
    }

    public List<ClienteDTO> buscarClientes(String texto) {
        return aClienteDTO(clienteDAO.buscarPorNombre(texto));
    }

    public ClienteVO buscarClienteVO(int id) {
        return clienteDAO.buscarPorId(id);
    }

    public String guardarCliente(ClienteVO c) {
        if (Util.esTextoVacio(c.getNombre()))    return "El nombre es obligatorio.";
        if (Util.esTextoVacio(c.getApellido()))  return "El apellido es obligatorio.";
        if (c.getEdad() <= 0)                    return "La edad debe ser mayor a 0.";
        if (Util.esTextoVacio(c.getTelefono()))  return "El telefono es obligatorio.";

        if (c.getId() == 0) {
            int id = clienteDAO.insertar(c);
            return id > 0 ? null : "Error al registrar cliente.";
        } else {
            return clienteDAO.actualizar(c) ? null : "Error al actualizar cliente.";
        }
    }

    public String eliminarCliente(int id) {
        return clienteDAO.eliminar(id) ? null : "No se pudo eliminar. Puede tener compras asociadas.";
    }

    private List<ClienteDTO> aClienteDTO(List<ClienteVO> vos) {
        List<ClienteDTO> lista = new ArrayList<>();
        for (ClienteVO v : vos) {
            ClienteDTO d = new ClienteDTO(
                v.getId(),
                v.getNombreCompleto(),
                v.getEdad(),
                v.getTelefono(),
                v.getTipo()
            );
            lista.add(d);
        }
        return lista;
    }

    // =============================
    // PRODUCTOS
    // =============================

    public List<ProductoVO> listarProductos() {
        return productoDAO.listarTodos();
    }

    public List<ProductoVO> buscarProductos(String texto) {
        return productoDAO.buscarPorNombre(texto);
    }

    public ProductoVO buscarProductoVO(int id) {
        return productoDAO.buscarPorId(id);
    }

    public String guardarProducto(ProductoVO p) {
        if (Util.esTextoVacio(p.getNombre()))           return "El nombre es obligatorio.";
        if (p.getValorUnitario() == null ||
            p.getValorUnitario().compareTo(BigDecimal.ZERO) <= 0)
                                                         return "El valor debe ser mayor a 0.";
        if (p.getStock() < 0)                           return "El stock no puede ser negativo.";

        if (p.getId() == 0) {
            int id = productoDAO.insertar(p);
            return id > 0 ? null : "Error al registrar producto.";
        } else {
            return productoDAO.actualizar(p) ? null : "Error al actualizar producto.";
        }
    }

    public String eliminarProducto(int id) {
        return productoDAO.eliminar(id) ? null : "No se pudo eliminar. Puede tener compras asociadas.";
    }

    // =============================
    // COMPRAS
    // =============================

    public CompraDTO calcularCompra(int idCliente, int idProducto, int cantidad) {
        ClienteVO cl = clienteDAO.buscarPorId(idCliente);
        ProductoVO pr = productoDAO.buscarPorId(idProducto);
        if (cl == null || pr == null || cantidad <= 0) return null;

        BigDecimal subtotal  = pr.getValorUnitario().multiply(new BigDecimal(cantidad));
        BigDecimal descuento = Util.calcularDescuento(subtotal, cl.getTipo());
        BigDecimal total     = subtotal.subtract(descuento);

        CompraDTO dto = new CompraDTO();
        dto.setNombreCliente(cl.getNombreCompleto());
        dto.setTipoCliente(cl.getTipo());
        dto.setNombreProducto(pr.getNombre());
        dto.setCantidad(cantidad);
        dto.setValorUnitario(pr.getValorUnitario());
        dto.setSubtotal(subtotal);
        dto.setDescuento(descuento);
        dto.setTotalFinal(total);
        dto.setFecha(new Date());

        // Mensaje informativo del descuento
        double pct = Util.porcentajeDescuento(cl.getTipo());
        if (pct > 0)
            dto.setMensajeDescuento("Cliente tipo " + cl.getTipo() + ": " + (int)pct + "% de descuento aplicado.");
        else
            dto.setMensajeDescuento("Sin descuento.");

        return dto;
    }

    public String confirmarCompra(int idCliente, int idProducto, CompraDTO dto) {
        CompraVO c = new CompraVO(
            0, idCliente, idProducto,
            dto.getCantidad(), dto.getValorUnitario(),
            dto.getSubtotal(), dto.getDescuento(), dto.getTotalFinal(),
            dto.getTipoCliente(), dto.getFecha()
        );
        int id = compraDAO.insertar(c);
        if (id > 0) {
            ProductoVO pr = productoDAO.buscarPorId(idProducto);
            if (pr != null)
                productoDAO.actualizarStock(idProducto, pr.getStock() - dto.getCantidad());
            return null;
        }
        return "Error al registrar la compra.";
    }

    public List<CompraDTO> listarCompras() {
        List<CompraVO> vos = compraDAO.listarTodas();
        List<CompraDTO> lista = new ArrayList<>();
        for (CompraVO c : vos) {
            CompraDTO d = new CompraDTO();
            d.setId(c.getId());
            d.setCantidad(c.getCantidad());
            d.setValorUnitario(c.getValorUnitario());
            d.setSubtotal(c.getSubtotal());
            d.setDescuento(c.getDescuento());
            d.setTotalFinal(c.getTotalFinal());
            d.setFecha(c.getFecha());
            d.setTipoCliente(c.getTipoCliente());

            // Enriquecer con nombre de cliente y producto
            ClienteVO cl = clienteDAO.buscarPorId(c.getIdCliente());
            ProductoVO pr = productoDAO.buscarPorId(c.getIdProducto());
            d.setNombreCliente(cl != null ? cl.getNombreCompleto() : "ID " + c.getIdCliente());
            d.setNombreProducto(pr != null ? pr.getNombre() : "ID " + c.getIdProducto());
            lista.add(d);
        }
        return lista;
    }

    // =============================
    // USUARIOS
    // =============================

    public List<UsuarioDTO> listarUsuarios() {
        List<UsuarioVO> vos = usuarioDAO.listarTodos();
        List<UsuarioDTO> lista = new ArrayList<>();
        for (UsuarioVO v : vos) {
            lista.add(new UsuarioDTO(v.getId(), v.getUsername(), v.getRol(),
                    v.getNombreCompleto(), v.isActivo()));
        }
        return lista;
    }

    /** Registro desde el panel de administración (con rol elegido) */
    public String registrarUsuario(String username, String password, String confirmar,
                                   String rol, String nombreCompleto) {
        if (Util.esTextoVacio(username))      return "El username es obligatorio.";
        if (Util.esTextoVacio(nombreCompleto)) return "El nombre es obligatorio.";
        if (Util.esTextoVacio(password))      return "La contrasena es obligatoria.";
        if (!password.equals(confirmar))      return "Las contrasenas no coinciden.";
        if (password.length() < 4)            return "Minimo 4 caracteres.";
        if (usuarioDAO.buscarPorUsername(username.trim()) != null)
            return "El username ya existe.";

        UsuarioVO u = new UsuarioVO(0, username.trim(), HashUtil.sha256(password),
                rol, nombreCompleto.trim(), true);
        int id = usuarioDAO.insertar(u);
        return id > 0 ? null : "Error al crear usuario.";
    }

    /** Auto-registro público (siempre crea rol USUARIO) */
    public String registrarsePublico(String username, String password, String confirmar,
                                     String nombreCompleto) {
        return registrarUsuario(username, password, confirmar, "USUARIO", nombreCompleto);
    }

    public String actualizarUsuario(int id, String username, String rol,
                                    String nombreCompleto, boolean activo) {
        if (Util.esTextoVacio(username))       return "El username es obligatorio.";
        if (Util.esTextoVacio(nombreCompleto)) return "El nombre es obligatorio.";

        UsuarioVO u = new UsuarioVO(id, username.trim(), null, rol, nombreCompleto.trim(), activo);
        return usuarioDAO.actualizar(u) ? null : "Error al actualizar usuario.";
    }

    public String resetearPassword(int id, String nuevaPwd, String confirmar) {
        if (Util.esTextoVacio(nuevaPwd))   return "La contrasena es obligatoria.";
        if (!nuevaPwd.equals(confirmar))   return "Las contrasenas no coinciden.";
        if (nuevaPwd.length() < 4)         return "Minimo 4 caracteres.";
        return usuarioDAO.cambiarPassword(id, HashUtil.sha256(nuevaPwd)) ? null : "Error al cambiar contrasena.";
    }

    public String eliminarUsuario(int id) {
        if (usuarioActivo != null && usuarioActivo.getId() == id)
            return "No puede eliminar su propio usuario.";
        return usuarioDAO.eliminar(id) ? null : "Error al eliminar usuario.";
    }

    // =============================
    // CAMBIAR PASSWORD PROPIO
    // =============================

    public String cambiarPasswordPropio(String actual, String nueva, String confirmar) {
        if (Util.esTextoVacio(actual))  return "Ingrese la contrasena actual.";
        if (Util.esTextoVacio(nueva))   return "Ingrese nueva contrasena.";
        if (!nueva.equals(confirmar))   return "Las contrasenas no coinciden.";
        if (nueva.length() < 4)        return "Minimo 4 caracteres.";
        if (!HashUtil.verificar(actual, usuarioActivo.getPassword()))
            return "Contrasena actual incorrecta.";

        String nuevoHash = HashUtil.sha256(nueva);
        boolean ok = usuarioDAO.cambiarPassword(usuarioActivo.getId(), nuevoHash);
        if (ok) usuarioActivo.setPassword(nuevoHash);
        return ok ? null : "Error al actualizar.";
    }
}
