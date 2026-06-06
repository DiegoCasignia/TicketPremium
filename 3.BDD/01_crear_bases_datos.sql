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

-- Tabla PARTIDO_FUTBOL
CREATE TABLE PARTIDO_FUTBOL (
    codigo INT AUTO_INCREMENT,
    equipo_local VARCHAR(100) NOT NULL,
    equipo_visitante VARCHAR(100) NOT NULL,
    fecha DATETIME NOT NULL,
    lugar VARCHAR(200) NOT NULL,
    PRIMARY KEY (codigo),
    INDEX idx_fecha (fecha)
) ENGINE=InnoDB;

-- Tabla LOCALIDAD_PARTIDO
CREATE TABLE LOCALIDAD_PARTIDO (
    codigo_partido INT NOT NULL,
    codigo_localidad VARCHAR(50) NOT NULL,
    disponibilidad INT NOT NULL DEFAULT 0,
    precio DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (codigo_partido, codigo_localidad),
    CONSTRAINT fk_localidad_partido 
        FOREIGN KEY (codigo_partido) 
        REFERENCES PARTIDO_FUTBOL(codigo)
        ON DELETE CASCADE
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
    PRIMARY KEY (id_detalle),
    CONSTRAINT fk_detalle_compra 
        FOREIGN KEY (id_compra) 
        REFERENCES COMPRA(id_compra)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    INDEX idx_partido (codigo_partido)
) ENGINE=InnoDB;