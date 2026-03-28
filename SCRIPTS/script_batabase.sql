CREATE DATABASE IF NOT EXISTS db_inventario_cdsl;
USE db_inventario_cdsl;

CREATE TABLE rol (
    idRol       INT PRIMARY KEY AUTO_INCREMENT,
    rol         VARCHAR(50) NOT NULL
);

CREATE TABLE movimiento (
    idMovimiento INT PRIMARY KEY AUTO_INCREMENT,
    movimiento   VARCHAR(50) NOT NULL
);

CREATE TABLE producto (
    idProducto  INT PRIMARY KEY AUTO_INCREMENT,
    nombre      VARCHAR(50)  NOT NULL,
    precio      DECIMAL(10,2) NOT NULL,
    estatus     TINYINT(1)   NOT NULL DEFAULT 1,
    cantidad    INT          NOT NULL DEFAULT 0
);

CREATE TABLE usuario (
    idUsuario   INT PRIMARY KEY AUTO_INCREMENT,
    nombre      VARCHAR(100) NOT NULL,
    correo      VARCHAR(50)  NOT NULL,
    contrasena  VARCHAR(100) NOT NULL,
    idRol       INT          NOT NULL,
    estatus     TINYINT(1)   NOT NULL DEFAULT 1,
    FOREIGN KEY (idRol) REFERENCES rol(idRol)
);

CREATE TABLE movimientoInventario (
    idMovimientoInventario INT PRIMARY KEY AUTO_INCREMENT,
    idMovimiento           INT      NOT NULL,
    idProducto             INT      NOT NULL,
    idUsuario              INT      NOT NULL,
    cantidad               INT      NOT NULL,
    fecha                  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idMovimiento) REFERENCES movimiento(idMovimiento),
    FOREIGN KEY (idProducto)   REFERENCES producto(idProducto),
    FOREIGN KEY (idUsuario)    REFERENCES usuario(idUsuario)
);

-- Roles
INSERT INTO rol (rol)
VALUE ('ADMIN');

INSERT INTO rol (rol)
VALUE('ALMACENISTA');

-- Movimientos
INSERT INTO movimiento (movimiento) VALUE ('ENTRADA');
INSERT INTO movimiento (movimiento) VALUE ('SALIDA');

-- Usuarios
--   admin@castores.com    -> Admin123!
--   almacen@castores.com  -> Almacenista123!
INSERT INTO usuario (nombre, correo, contrasena, idRol)
VALUE(
    'Administrador',
    'admin@castores.com',
    '$2a$10$nL7ZJ4Prq15NAHvAfASTte3TxkViQ.hWoEs3LgqbX0W7mqRwy7xYm',
    1);

INSERT INTO usuario (nombre, correo, contrasena, idRol)
VALUE(
    'Almacenista',
    'almacen@castores.com',
    '$2a$10$Z9oGT7IwXz4Gmd/IIXsqzOs2sDd9sWEovAfDDtSGx0teJkp8uFxem',
    2);

-- Productos
INSERT INTO producto (nombre, precio, cantidad, estatus) VALUES                                                                                                                                                                                                  ('Audífonos inalámbricos', 450.00, 35, 1),
  ('Mouse inalámbrico',      320.00, 40, 1),                                                                                                                                                                                                   ('Teclado USB',            280.00, 30, 1),
  ('Memoria USB',      150.00, 90, 1),
  ('Lámpara LED', 360.00, 25, 1),
  ('Bocina Bluetooth',       550.00, 20, 1),
  ('Teclado USB',      185.00, 60, 1);

