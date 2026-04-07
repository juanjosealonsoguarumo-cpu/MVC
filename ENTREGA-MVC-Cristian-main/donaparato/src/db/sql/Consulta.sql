CREATE DATABASE IF NOT EXISTS donaparato;
USE donaparato;

-- =========================
-- TABLA USUARIOS
-- =========================
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL,
    nombre_completo VARCHAR(100) NOT NULL,
    activo BOOLEAN DEFAULT TRUE
);

-- =========================
-- TABLA CLIENTES
-- =========================
CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    edad INT NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    tipo VARCHAR(20)
);

-- =========================
-- TABLA PRODUCTOS
-- =========================
CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    valor_unitario DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    categoria VARCHAR(50)
);

-- =========================
-- TABLA COMPRAS
-- =========================
CREATE TABLE compras (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT,
    id_producto INT,
    cantidad INT,
    valor_unitario DECIMAL(10,2),
    subtotal DECIMAL(10,2),
    descuento DECIMAL(10,2),
    total_final DECIMAL(10,2),
    tipo_cliente VARCHAR(20),
    fecha DATETIME,

    FOREIGN KEY (id_cliente) REFERENCES clientes(id),
    FOREIGN KEY (id_producto) REFERENCES productos(id)
);

-- =========================
-- USUARIO ADMIN POR DEFECTO
-- =========================
INSERT INTO usuarios 
(username, password, rol, nombre_completo, activo)
VALUES 
(
'admin',
'admin12345',
'ADMIN',
'Administrador Sistema',
true
);

-- contraseña admin = admin