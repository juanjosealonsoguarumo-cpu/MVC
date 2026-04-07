package db;

import util.HashUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    private static final String nombreBd = "donaparato";
    private static final String url = "jdbc:mysql://localhost:3306/" + nombreBd
            + "?useUnicode=true&useJDBCCompliantTimezoneShift=true"
            + "&useLegacyDatetimeCode=false&serverTimezone=UTC";
    private static final String user = "root";
    private static final String pass = "";

    private static Conexion instancia;
    private Connection connection;

    private Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, pass);
            inicializarEsquema();
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("[DB] " + e.getMessage());
        }
    }

    public static Conexion getInstancia() {
        if (instancia == null)
            instancia = new Conexion();
        return instancia;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed())
                connection = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.err.println("[DB] " + e.getMessage());
        }
        return connection;
    }

    public void cerrar() {
        try {
            if (connection != null && !connection.isClosed())
                connection.close();
        } catch (SQLException e) {
            System.err.println("[DB] " + e.getMessage());
        }
    }

    private void inicializarEsquema() throws SQLException {
        Statement st = connection.createStatement();

        st.execute(
                "CREATE TABLE IF NOT EXISTS usuarios (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  username VARCHAR(50) NOT NULL UNIQUE," +
                        "  password CHAR(64) NOT NULL," +
                        "  rol VARCHAR(10) NOT NULL," +
                        "  nombre_completo VARCHAR(120) NOT NULL," +
                        "  activo TINYINT(1) NOT NULL DEFAULT 1" +
                        ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");

        st.execute(
                "CREATE TABLE IF NOT EXISTS clientes (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  nombre VARCHAR(80) NOT NULL," +
                        "  apellido VARCHAR(80) NOT NULL," +
                        "  edad INT NOT NULL," +
                        "  telefono VARCHAR(20) NOT NULL," +
                        "  tipo CHAR(1) DEFAULT NULL" +
                        ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");

        // CORRECCIÓN: "stock INTNOT NULL" → "stock INT NOT NULL" (faltaba espacio)
        st.execute(
                "CREATE TABLE IF NOT EXISTS productos (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  nombre VARCHAR(120) NOT NULL," +
                        "  valor_unitario DECIMAL(15,2) NOT NULL," +
                        "  stock INT NOT NULL DEFAULT 0," +
                        "  categoria VARCHAR(60) DEFAULT 'General'" +
                        ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");

        st.execute(
                "CREATE TABLE IF NOT EXISTS compras (" +
                        "  id INT AUTO_INCREMENT PRIMARY KEY," +
                        "  id_cliente INT NOT NULL," +
                        "  id_producto INT NOT NULL," +
                        "  cantidad INT NOT NULL," +
                        "  valor_unitario DECIMAL(15,2) NOT NULL," +
                        "  subtotal DECIMAL(15,2) NOT NULL," +
                        "  descuento DECIMAL(15,2) NOT NULL DEFAULT 0," +
                        "  total_final DECIMAL(15,2) NOT NULL," +
                        "  tipo_cliente CHAR(1) DEFAULT NULL," +
                        "  fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP," +
                        "  FOREIGN KEY (id_cliente)  REFERENCES clientes(id)," +
                        "  FOREIGN KEY (id_producto) REFERENCES productos(id)" +
                        ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");

        ResultSet rs = st.executeQuery("SELECT COUNT(*) AS c FROM usuarios");
        if (rs.next() && rs.getInt("c") == 0) {
            String hashAdmin = HashUtil.sha256("admin123");
            String hashUser  = HashUtil.sha256("user123");
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO usuarios (username,password,rol,nombre_completo,activo) VALUES(?,?,?,?,1)");
            ps.setString(1, "admin");
            ps.setString(2, hashAdmin);
            ps.setString(3, "ADMIN");
            ps.setString(4, "Administrador del Sistema");
            ps.executeUpdate();
            ps.setString(1, "usuario");
            ps.setString(2, hashUser);
            ps.setString(3, "USUARIO");
            ps.setString(4, "Usuario General");
            ps.executeUpdate();
            ps.close();
        }
        rs.close();
        st.close();
    }
}
