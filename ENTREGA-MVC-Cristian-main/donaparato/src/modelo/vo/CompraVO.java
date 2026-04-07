package modelo.vo;

import java.math.BigDecimal;
import java.util.Date;

public class CompraVO {

    private int id;
    private int idCliente;
    private int idProducto;
    private int cantidad;
    private BigDecimal valorUnitario;
    private BigDecimal subtotal;
    private BigDecimal descuento;
    private BigDecimal totalFinal;
    private String tipoCliente;
    private Date fecha;

    public CompraVO() {}

    public CompraVO(int id, int idCliente, int idProducto, int cantidad,
            BigDecimal valorUnitario, BigDecimal subtotal,
            BigDecimal descuento, BigDecimal totalFinal,
            String tipoCliente, Date fecha) {
        this.id = id;
        this.idCliente = idCliente;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.valorUnitario = valorUnitario;
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.totalFinal = totalFinal;
        this.tipoCliente = tipoCliente;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int i) { this.idCliente = i; }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int i) { this.idProducto = i; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int c) { this.cantidad = c; }

    public BigDecimal getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(BigDecimal v) { this.valorUnitario = v; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal s) { this.subtotal = s; }

    public BigDecimal getDescuento() { return descuento; }
    public void setDescuento(BigDecimal d) { this.descuento = d; }

    public BigDecimal getTotalFinal() { return totalFinal; }
    public void setTotalFinal(BigDecimal t) { this.totalFinal = t; }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String t) { this.tipoCliente = t; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date f) { this.fecha = f; }
}
