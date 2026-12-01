CREATE DATABASE IF NOT EXISTS bembos_sucursales
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE bembos_sucursales;

CREATE TABLE IF NOT EXISTS sucursal (
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(120) NOT NULL,
    region VARCHAR(100) NOT NULL,
    
    
    
    provincia VARCHAR(100) NOT NULL,
    distrito VARCHAR(100) NOT NULL,
    direccion VARCHAR(200) NOT NULL,
    fecha_registro DATE NOT NULL,
    gerente VARCHAR(120) NOT NULL,
    dni_gerente CHAR(8) NOT NULL,
    abierto BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (id)
) ENGINE=InnoDB;
