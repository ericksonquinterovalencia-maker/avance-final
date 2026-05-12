/*CREATE DATABASE VECA;
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    nombre VARCHAR(100)
);
-- 3. Insertar el usuario de prueba
INSERT INTO usuarios (usuario, password, nombre) VALUES ('admin', '1234', 'Administrador');
DROP TABLE IF EXISTS usuarios;

DROP TABLE IF EXISTS usuarios;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    nombre VARCHAR(100)
);

-- Insertamos el usuario admin de nuevo para estar seguros
INSERT INTO usuarios (usuario, password, nombre) VALUES ('admin', '1234', 'Administrador');
CREATE DATABASE IF NOT EXISTS VECA;
DROP TABLE IF EXISTS usuarios;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    nombre VARCHAR(100)
);

-- Insertamos el usuario admin de nuevo para estar seguros
INSERT INTO usuarios (usuario, password, nombre) VALUES ('admin', '1234', 'Administrador');
USE VECA;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    nombre VARCHAR(100)
) ENGINE=InnoDB;

-- Limpiamos si había algo antes y ponemos el usuario de prueba
TRUNCATE TABLE usuarios;
INSERT INTO usuarios (usuario, password, nombre) VALUES ('admin', '1234', 'Administrador');
CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) UNIQUE,
    nombre VARCHAR(100),
    precio DECIMAL(10, 2),
    stock INT,
    categoria VARCHAR(50), -- Aquí pondremos "Samsung", "iPhone", "Motorola", etc.
    imagen VARCHAR(100)    -- Aquí irá el nombre del archivo: 's24ultra.png'
);
-- SAMSUNG
INSERT INTO productos (codigo, nombre, precio, stock, categoria, imagen) VALUES 
('S24U', 'Samsung Galaxy S24 Ultra', 1299.99, 10, 'Samsung', 's24ultra.png'),
('S23FE', 'Samsung Galaxy S23 FE', 599.00, 15, 'Samsung', 's23fe.png'),
('ZFL5', 'Samsung Galaxy Z Flip 5', 899.00, 5, 'Samsung', 'zflip5.jpg'),
('A54', 'Samsung Galaxy A54', 350.00, 20, 'Samsung', 'a54.png'),
('A14', 'Samsung Galaxy A14', 180.00, 25, 'Samsung', 'a14.png');

-- APPLE
INSERT INTO productos (codigo, nombre, precio, stock, categoria, imagen) VALUES 
('I15PM', 'iPhone 15 Pro Max', 1199.00, 8, 'iPhone', 'iphone15promax.png'),
('I14', 'iPhone 14', 799.00, 12, 'iPhone', 'iphone14.png'),
('I13', 'iPhone 13', 649.00, 10, 'iPhone', 'iphone13.png'),
('ISE', 'iPhone SE', 429.00, 15, 'iPhone', 'iphonese.png');

-- MOTOROLA
INSERT INTO productos (codigo, nombre, precio, stock, categoria, imagen) VALUES 
('RZ40', 'Motorola Razr 40', 750.00, 6, 'Motorola', 'razr40.png'),
('E40', 'Motorola Edge 40', 450.00, 10, 'Motorola', 'edge40.png'),
('G84', 'Motorola Moto G84', 280.00, 14, 'Motorola', 'motog84.png'),
('G54', 'Motorola Moto G54', 220.00, 18, 'Motorola', 'motog54.png');

-- HONOR Y XIAOMI
INSERT INTO productos (codigo, nombre, precio, stock, categoria, imagen) VALUES 
('M6P', 'Honor Magic 6 Pro', 950.00, 7, 'Honor', 'magic6pro.png'),
('H90', 'Honor 90', 420.00, 12, 'Honor', 'honor90.jpg'),
('HX8B', 'Honor X8b', 260.00, 20, 'Honor', 'honorx8b.png'),
('X13U', 'Xiaomi 13 Ultra', 900.00, 5, 'Xiaomi', 'xiaomi13u.jpg'),
('RN13', 'Redmi Note 13', 250.00, 30, 'Xiaomi', 'redminote13.png'),
('PX6', 'Poco X6', 320.00, 15, 'Xiaomi', 'pocox6.jpg'),
('PF5', 'Poco F5', 380.00, 10, 'Xiaomi', 'pocof5.png'),
('R12', 'Redmi 12', 160.00, 25, 'Xiaomi', 'redmi12.png');

-- 1. Desactivamos el modo seguro temporalmente
SET SQL_SAFE_UPDATES = 0;

-- 2. Ejecutamos las correcciones con los nombres exactos que me diste
UPDATE productos SET imagen = 's23fe.png' WHERE imagen = 's23fe.png';
UPDATE productos SET imagen = 'honor90.png' WHERE imagen = 'honor90.jpg';
UPDATE productos SET imagen = 'xiaomi13u.png' WHERE imagen = 'xiaomi13u.jpg';
UPDATE productos SET imagen = 'pocox6.png' WHERE imagen = 'pocox6.jpg';
UPDATE productos SET imagen = 'zflip5.png' WHERE imagen = 'zflip5.jpg';

-- 3. Lo volvemos a activar por seguridad
SET SQL_SAFE_UPDATES = 1;
-- Borramos el que está dando problemas
DELETE FROM productos WHERE codigo = 'S23FE';

-- Lo insertamos de nuevo con el nombre de imagen exacto: s23fe.png
INSERT INTO productos (codigo, nombre, precio, stock, categoria, imagen) 
VALUES ('S23FE', 'Samsung Galaxy S23 FE', 599.00, 15, 'Samsung', 's23fe.png');
SET SQL_SAFE_UPDATES = 0;

-- Forzamos el nombre exacto en minúsculas y quitamos espacios por si acaso
UPDATE productos 
SET imagen = TRIM('s23fe.png') 
WHERE codigo = 'S23FE' OR nombre LIKE '%S23 FE%';

SET SQL_SAFE_UPDATES = 1;
SET SQL_SAFE_UPDATES = 0;

-- Limpiamos espacios y forzamos el nombre exacto para el S23
UPDATE productos 
SET imagen = 's23fe.png' 
WHERE codigo = 'S23FE';

SET SQL_SAFE_UPDATES = 1;
SET SQL_SAFE_UPDATES = 0;

DELETE FROM productos WHERE codigo = 'S23FE';

SET SQL_SAFE_UPDATES = 1;
-- 1. Crear tabla de ventas (para guardar quién compró y cuánto)
CREATE TABLE ventas (
    id_venta INT AUTO_INCREMENT PRIMARY KEY,
    cedula_cliente VARCHAR(15),
    nombre_cliente VARCHAR(100),
    total_pagado DECIMAL(10,2),
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
ALTER TABLE usuarios ADD COLUMN rol VARCHAR(20);*/






