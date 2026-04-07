package modelo.dto;

public class UsuarioDTO {

    private int id;
    private String username;
    private String rol;
    private String nombreCompleto;
    private boolean activo;

    public UsuarioDTO() {
    }

    public UsuarioDTO(int id, String username, String rol,
            String nombreCompleto, boolean activo) {
        this.id = id;
        this.username = username;
        this.rol = rol;
        this.nombreCompleto = nombreCompleto;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String u) {
        this.username = u;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String r) {
        this.rol = r;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String n) {
        this.nombreCompleto = n;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean a) {
        this.activo = a;
    }

    public boolean esAdmin() {
        return "ADMIN".equalsIgnoreCase(rol);
    }

    @Override
    public String toString() {
        return nombreCompleto + " [" + rol + "]";
    }
}
