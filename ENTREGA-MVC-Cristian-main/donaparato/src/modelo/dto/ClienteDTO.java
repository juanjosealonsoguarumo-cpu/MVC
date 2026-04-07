package modelo.dto;

public class ClienteDTO {

    private int id;
    private String nombreCompleto;
    private int edad;
    private String telefono;
    private String tipo;
    private double porcentajeDescuento;

    public ClienteDTO() {
    }

    public ClienteDTO(int id, String nombreCompleto, int edad,
            String telefono, String tipo) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.telefono = telefono;
        setTipo(tipo);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String n) {
        this.nombreCompleto = n;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int e) {
        this.edad = e;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String t) {
        this.telefono = t;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String t) {
        this.tipo = t;
        if ("A".equalsIgnoreCase(t))
            this.porcentajeDescuento = 40.0;
        else if ("B".equalsIgnoreCase(t))
            this.porcentajeDescuento = 20.0;
        else if ("C".equalsIgnoreCase(t))
            this.porcentajeDescuento = 10.0;
        else
            this.porcentajeDescuento = 0.0;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    @Override
    public String toString() {
        return nombreCompleto;
    }
}
