-- ============================================
-- SCRIPT: 02_carga_datos_iniciales.sql
-- Carga de datos de prueba
-- ============================================

USE federacion_futbol_db;

-- ============================================
-- Insertar estadios
-- ============================================
INSERT INTO ESTADIO (nombre, direccion, ciudad, capacidad_total) VALUES
('Estadio Monumental', 'Av. Barcelona', 'Guayaquil', 60000),
('Estadio Rodrigo Paz Delgado', 'Av. La Prensa', 'Quito', 41000),
('Estadio Centenario', 'Av. Ricaldoni', 'Montevideo', 60000),
('Estadio Banco Guayaquil', 'Av. Simón Bolívar', 'Quito', 12000),
('Estadio George Capwell', 'Av. Quito', 'Guayaquil', 22000),
('Estadio Gonzalo Pozo', 'Av. Ajaví', 'Quito', 18000),
('Estadio Campeón del Siglo', 'Ruta 102', 'Montevideo', 40000);

-- ============================================
-- Insertar localidades (secciones) por estadio
-- ============================================
-- Estadio 1: Monumental
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(1, 'PALCO', 500),
(1, 'TRIBUNA', 5000),
(1, 'GENERAL', 40000),
(1, 'GENERAL_VISITA', 14500);

-- Estadio 2: Rodrigo Paz
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(2, 'PALCO', 400),
(2, 'TRIBUNA', 4000),
(2, 'GENERAL', 30000),
(2, 'GENERAL_VISITA', 6600);

-- Estadio 3: Centenario
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(3, 'PALCO', 600),
(3, 'TRIBUNA', 6000),
(3, 'GENERAL', 40000),
(3, 'GENERAL_VISITA', 13400);

-- Estadio 4: Banco Guayaquil
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(4, 'PALCO', 200),
(4, 'TRIBUNA', 2000),
(4, 'GENERAL', 8000),
(4, 'GENERAL_VISITA', 1800);

-- Estadio 5: George Capwell
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(5, 'PALCO', 300),
(5, 'TRIBUNA', 3000),
(5, 'GENERAL', 15000),
(5, 'GENERAL_VISITA', 3700);

-- Estadio 6: Gonzalo Pozo
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(6, 'PALCO', 200),
(6, 'TRIBUNA', 2000),
(6, 'GENERAL', 12000),
(6, 'GENERAL_VISITA', 3800);

-- Estadio 7: Campeón del Siglo
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(7, 'PALCO', 500),
(7, 'TRIBUNA', 5000),
(7, 'GENERAL', 28000),
(7, 'GENERAL_VISITA', 6500);

-- ============================================
-- Generar asientos numerados para cada localidad
-- ============================================
DELIMITER $$
CREATE PROCEDURE generar_asientos()
BEGIN
    DECLARE done INT DEFAULT FALSE;
    DECLARE localidad_id INT;
    DECLARE localidad_capacidad INT;
    DECLARE letras CHAR(26) DEFAULT 'ABCDEFGHIJKLMNOPQRSTUVWXYZ';
    DECLARE cur CURSOR FOR SELECT id_localidad, capacidad FROM LOCALIDAD;
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = TRUE;

    OPEN cur;
    read_loop: LOOP
        FETCH cur INTO localidad_id, localidad_capacidad;
        IF done THEN
            LEAVE read_loop;
        END IF;

        SET @fila := 0;
        SET @asientos_por_fila := 3;
        SET @total_generados := 0;
        SET @max_asientos := 30;

        WHILE @total_generados < localidad_capacidad AND @total_generados < @max_asientos DO
            SET @letra := SUBSTRING(letras, @fila + 1, 1);
            SET @col := 1;
            WHILE @col <= @asientos_por_fila AND @total_generados < localidad_capacidad AND @total_generados < @max_asientos DO
                INSERT INTO ASIENTO (id_localidad, numero)
                VALUES (localidad_id, CONCAT(@letra, @col));
                SET @col := @col + 1;
                SET @total_generados := @total_generados + 1;
            END WHILE;
            SET @fila := @fila + 1;
        END WHILE;
    END LOOP;

    CLOSE cur;
END$$
DELIMITER ;

CALL generar_asientos();
DROP PROCEDURE IF EXISTS generar_asientos;

-- ============================================
-- Insertar usuarios de ejemplo
-- ============================================
INSERT INTO USUARIO (nombre, email, telefono, username, password, rol) VALUES
('Admin Sistema', 'admin@sistema.com', '0999999999', 'admin', 'admin123', 'ADMIN'),
('Juan Pérez', 'juan@email.com', '0987654321', 'juan', '123456', 'CLIENTE'),
('María García', 'maria@email.com', '0976543210', 'maria', '123456', 'CLIENTE');

-- ============================================
-- Insertar partidos de fútbol
-- ============================================
INSERT INTO PARTIDO_FUTBOL (equipo_local, equipo_visitante, fecha, lugar, id_estadio) VALUES
('Barcelona SC', 'Emelec', '2026-05-25 19:00:00', 'Estadio Monumental, Guayaquil', 1),
('Liga de Quito', 'Aucas', '2026-05-28 18:30:00', 'Estadio Rodrigo Paz Delgado, Quito', 2),
('Nacional', 'Peñarol', '2026-06-02 20:00:00', 'Estadio Centenario, Montevideo', 3),
('Independiente del Valle', 'Barcelona SC', '2026-06-10 19:00:00', 'Estadio Banco Guayaquil, Quito', 4),
('Emelec', 'Liga de Quito', '2026-06-15 20:30:00', 'Estadio George Capwell, Guayaquil', 5),
('Aucas', 'Nacional', '2026-06-22 18:00:00', 'Estadio Gonzalo Pozo, Quito', 6),
('Peñarol', 'Independiente del Valle', '2026-07-05 19:30:00', 'Estadio Campeón del Siglo, Montevideo', 7),
('Barcelona SC', 'Nacional', '2026-07-12 20:00:00', 'Estadio Monumental, Guayaquil', 1);

-- ============================================
-- Insertar localidades por partido (con id_localidad)
-- Estadio 1 (Monumental): PALCO=1, TRIBUNA=2, GENERAL=3, GENERAL_VISITA=4
-- Estadio 2 (Rodrigo Paz): PALCO=5, TRIBUNA=6, GENERAL=7, GENERAL_VISITA=8
-- Estadio 3 (Centenario): PALCO=9, TRIBUNA=10, GENERAL=11, GENERAL_VISITA=12
-- Estadio 4 (Banco Guayaquil): PALCO=13, TRIBUNA=14, GENERAL=15, GENERAL_VISITA=16
-- Estadio 5 (George Capwell): PALCO=17, TRIBUNA=18, GENERAL=19, GENERAL_VISITA=20
-- Estadio 6 (Gonzalo Pozo): PALCO=21, TRIBUNA=22, GENERAL=23, GENERAL_VISITA=24
-- Estadio 7 (Campeón del Siglo): PALCO=25, TRIBUNA=26, GENERAL=27, GENERAL_VISITA=28
-- ============================================
-- Insertar localidades para el partido 1 (Barcelona SC vs Emelec) - Monumental
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(1, 'PALCO', 1, 50, 150.00),
(1, 'TRIBUNA', 2, 300, 80.00),
(1, 'GENERAL', 3, 1500, 35.00),
(1, 'GENERAL_VISITA', 4, 500, 35.00);

-- Partido 2 (Liga de Quito vs Aucas) - Rodrigo Paz
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(2, 'PALCO', 5, 40, 120.00),
(2, 'TRIBUNA', 6, 250, 65.00),
(2, 'GENERAL', 7, 1200, 30.00),
(2, 'GENERAL_VISITA', 8, 400, 30.00);

-- Partido 3 (Nacional vs Peñarol) - Centenario
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(3, 'PALCO', 9, 60, 200.00),
(3, 'TRIBUNA', 10, 500, 100.00),
(3, 'GENERAL', 11, 2000, 50.00),
(3, 'GENERAL_VISITA', 12, 800, 50.00);

-- Partido 4 (Independiente del Valle vs Barcelona SC) - Banco Guayaquil
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(4, 'PALCO', 13, 30, 130.00),
(4, 'TRIBUNA', 14, 200, 70.00),
(4, 'GENERAL', 15, 1000, 30.00),
(4, 'GENERAL_VISITA', 16, 300, 30.00);

-- Partido 5 (Emelec vs Liga de Quito) - George Capwell
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(5, 'PALCO', 17, 45, 140.00),
(5, 'TRIBUNA', 18, 280, 75.00),
(5, 'GENERAL', 19, 1400, 35.00),
(5, 'GENERAL_VISITA', 20, 450, 35.00);

-- Partido 6 (Aucas vs Nacional) - Gonzalo Pozo
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(6, 'PALCO', 21, 25, 110.00),
(6, 'TRIBUNA', 22, 180, 60.00),
(6, 'GENERAL', 23, 900, 25.00),
(6, 'GENERAL_VISITA', 24, 350, 25.00);

-- Partido 7 (Peñarol vs Independiente del Valle) - Campeón del Siglo
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(7, 'PALCO', 25, 55, 180.00),
(7, 'TRIBUNA', 26, 400, 90.00),
(7, 'GENERAL', 27, 1800, 45.00),
(7, 'GENERAL_VISITA', 28, 600, 45.00);

-- Partido 8 (Barcelona SC vs Nacional) - Monumental
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(8, 'PALCO', 1, 50, 160.00),
(8, 'TRIBUNA', 2, 320, 85.00),
(8, 'GENERAL', 3, 1600, 40.00),
(8, 'GENERAL_VISITA', 4, 550, 40.00);

-- ============================================
-- Verificar datos insertados
-- ============================================
SELECT 'ESTADIOS' AS tabla, COUNT(*) AS total FROM ESTADIO
UNION ALL
SELECT 'LOCALIDADES', COUNT(*) FROM LOCALIDAD
UNION ALL
SELECT 'ASIENTOS', COUNT(*) FROM ASIENTO
UNION ALL
SELECT 'USUARIOS', COUNT(*) FROM USUARIO;

SELECT p.codigo, p.equipo_local, p.equipo_visitante, p.fecha, e.nombre AS estadio, p.lugar
FROM PARTIDO_FUTBOL p
LEFT JOIN ESTADIO e ON p.id_estadio = e.id_estadio
ORDER BY p.fecha;

SELECT p.codigo, p.equipo_local, p.equipo_visitante, lp.codigo_localidad, lp.disponibilidad, lp.precio
FROM PARTIDO_FUTBOL p
JOIN LOCALIDAD_PARTIDO lp ON p.codigo = lp.codigo_partido
ORDER BY p.codigo, lp.codigo_localidad;
