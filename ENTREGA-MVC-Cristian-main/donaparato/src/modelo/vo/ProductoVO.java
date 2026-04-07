package modelo.vo;

import java.math.BigDecimal;

// CORRECCIÓN: valorUnitario cambiado de double a BigDecimal para evitar
// errores de redondeo con valores monetarios (coincide con DECIMAL(15,2) en la BD)
public class ProductoVO {

    private int id;
    private String nombre;
    private BigDecimal valorUnitario;
    private int stock;
    private String categoria;

    public ProductoVO() {
    }

    public ProductoVO(int id, String nombre, BigDecimal valorUnitario,
            int stock, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.valorUnitario = valorUnitario;
        this.stock = stock;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String n) {
        this.nombre = n;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal v) {
        this.valorUnitario = v;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int s) {
        this.stock = s;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String c) {
        this.categoria = c;
    }
    		
    @Override
    public String toString() {
        return nombre + " ($ " + (valorUnitario != null ? String.format("%,.2f", valorUnitario) : "0") + ")";
    }

}
