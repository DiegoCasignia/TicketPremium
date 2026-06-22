-- ============================================
-- SCRIPT: 01_crear_bases_datos.sql
-- Creación de bases de datos y tablas
-- ============================================

-- Crear base de datos Federación de Fútbol
DROP DATABASE IF EXISTS federacion_futbol_db;
CREATE DATABASE federacion_futbol_db 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_spanish_ci;

USE federacion_futbol_db;

-- Tabla ESTADIO
CREATE TABLE ESTADIO (
    id_estadio INT AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(200),
    ciudad VARCHAR(100),
    capacidad_total INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id_estadio)
) ENGINE=InnoDB;

-- Tabla LOCALIDAD (secciones por estadio)
CREATE TABLE LOCALIDAD (
    id_localidad INT AUTO_INCREMENT,
    id_estadio INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    capacidad INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id_localidad),
    CONSTRAINT fk_localidad_estadio 
        FOREIGN KEY (id_estadio) 
        REFERENCES ESTADIO(id_estadio)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Tabla ASIENTO (asientos numerados por localidad)
CREATE TABLE ASIENTO (
    id_asiento INT AUTO_INCREMENT,
    id_localidad INT NOT NULL,
    numero VARCHAR(20) NOT NULL,
    PRIMARY KEY (id_asiento),
    CONSTRAINT fk_asiento_localidad 
        FOREIGN KEY (id_localidad) 
        REFERENCES LOCALIDAD(id_localidad)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Tabla USUARIO
CREATE TABLE USUARIO (
    id_usuario INT AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    telefono VARCHAR(20),
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL DEFAULT 'CLIENTE',
    PRIMARY KEY (id_usuario)
) ENGINE=InnoDB;

-- Tabla PARTIDO_FUTBOL
CREATE TABLE PARTIDO_FUTBOL (
    codigo INT AUTO_INCREMENT,
    equipo_local VARCHAR(100) NOT NULL,
    equipo_visitante VARCHAR(100) NOT NULL,
    fecha DATETIME NOT NULL,
    lugar VARCHAR(200) NOT NULL,
    id_estadio INT,
    PRIMARY KEY (codigo),
    INDEX idx_fecha (fecha),
    CONSTRAINT fk_partido_estadio 
        FOREIGN KEY (id_estadio) 
        REFERENCES ESTADIO(id_estadio)
        ON DELETE SET NULL
        ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Tabla LOCALIDAD_PARTIDO
CREATE TABLE LOCALIDAD_PARTIDO (
    codigo_partido INT NOT NULL,
    codigo_localidad VARCHAR(50) NOT NULL,
    id_localidad INT,
    disponibilidad INT NOT NULL DEFAULT 0,
    precio DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (codigo_partido, codigo_localidad),
    CONSTRAINT fk_localidad_partido 
        FOREIGN KEY (codigo_partido) 
        REFERENCES PARTIDO_FUTBOL(codigo)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_localidad_partido_localidad 
        FOREIGN KEY (id_localidad) 
        REFERENCES LOCALIDAD(id_localidad)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    INDEX idx_disponibilidad (disponibilidad)
) ENGINE=InnoDB;

-- ============================================
-- Crear base de datos TicketPremium
-- ============================================
DROP DATABASE IF EXISTS ticketpremium_db;
CREATE DATABASE ticketpremium_db 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_spanish_ci;

USE ticketpremium_db;

-- Tabla COMPRA
CREATE TABLE COMPRA (
    id_compra INT AUTO_INCREMENT,
    fecha_compra DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    subtotal DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    iva DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    total DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    estado VARCHAR(20) NOT NULL DEFAULT 'COMPLETADA',
    PRIMARY KEY (id_compra),
    INDEX idx_fecha_compra (fecha_compra)
) ENGINE=InnoDB;

-- Tabla DETALLE_COMPRA
CREATE TABLE DETALLE_COMPRA (
    id_detalle INT AUTO_INCREMENT,
    id_compra INT NOT NULL,
    codigo_partido INT NOT NULL,
    codigo_localidad VARCHAR(50) NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal_linea DECIMAL(10,2) NOT NULL,
    asientos VARCHAR(500) DEFAULT NULL,
    PRIMARY KEY (id_detalle),
    CONSTRAINT fk_detalle_compra 
        FOREIGN KEY (id_compra) 
        REFERENCES COMPRA(id_compra)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    INDEX idx_partido (codigo_partido)
) ENGINE=InnoDB;
