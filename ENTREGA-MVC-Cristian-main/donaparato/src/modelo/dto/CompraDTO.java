package modelo.dto;

import java.math.BigDecimal;
import java.util.Date;

public class CompraDTO {

    private int id;
    private String nombreCliente;
    private String tipoCliente;
    private String nombreProducto;
    private int cantidad;
    private BigDecimal valorUnitario;
    private BigDecimal subtotal;
    private BigDecimal descuento;
    private BigDecimal totalFinal;
    private String mensajeDescuento;
    private Date fecha;

    public CompraDTO() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String n) {
        this.nombreCliente = n;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String t) {
        this.tipoCliente = t;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String n) {
        this.nombreProducto = n;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int c) {
        this.cantidad = c;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal bigDecimal) {
        this.valorUnitario = bigDecimal;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal2) {
        this.subtotal = subtotal2;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(BigDecimal descuento2) {
        this.descuento = descuento2;
    }

    public BigDecimal getTotalFinal() {
        return totalFinal;
    }

    public void setTotalFinal(BigDecimal bigDecimal) {
        this.totalFinal = bigDecimal;
    }

    public String getMensajeDescuento() {
        return mensajeDescuento;
    }

    public void setMensajeDescuento(String m) {
        this.mensajeDescuento = m;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date f) {
        this.fecha = f;
    }
}
