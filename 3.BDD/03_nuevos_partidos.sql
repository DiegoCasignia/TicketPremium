-- ============================================
-- Insertar nuevos estadios
-- ============================================
INSERT INTO ESTADIO (nombre, direccion, ciudad, capacidad_total) VALUES
('Houston Stadium', 'NRG Parkway', 'Houston', 72000),
('Boston Stadium', 'Gillette Stadium Way', 'Foxborough', 66000),
('Toronto Stadium', '170 Princes Blvd', 'Toronto', 30000),
('Guadalajara Stadium', 'Av. Rafael Sanzio', 'Zapopan', 49000);

-- ============================================
-- Insertar localidades para los nuevos estadios
-- Estadio 8: Houston, 9: Boston, 10: Toronto, 11: Guadalajara
-- ============================================
INSERT INTO LOCALIDAD (id_estadio, nombre, capacidad) VALUES
(8, 'PALCO', 1000),
(8, 'TRIBUNA', 8000),
(8, 'GENERAL', 50000),
(8, 'GENERAL_VISITA', 13000),
(9, 'PALCO', 800),
(9, 'TRIBUNA', 7000),
(9, 'GENERAL', 45000),
(9, 'GENERAL_VISITA', 12000),
(10, 'PALCO', 500),
(10, 'TRIBUNA', 4000),
(10, 'GENERAL', 20000),
(10, 'GENERAL_VISITA', 5500),
(11, 'PALCO', 700),
(11, 'TRIBUNA', 6000),
(11, 'GENERAL', 32000),
(11, 'GENERAL_VISITA', 10300);

-- ============================================
-- Generar asientos para nuevas localidades (29-44)
-- Cada localidad: 10 filas (A-J) x 3 columnas = 30 asientos
-- ============================================
DELIMITER $$
CREATE PROCEDURE generar_asientos_nuevos()
BEGIN
    DECLARE localidad_id INT;
    DECLARE done INT DEFAULT FALSE;
    DECLARE cur CURSOR FOR SELECT id_localidad FROM LOCALIDAD WHERE id_localidad >= 29;
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = TRUE;

    OPEN cur;
    read_loop: LOOP
        FETCH cur INTO localidad_id;
        IF done THEN LEAVE read_loop; END IF;

        SET @fila := 0;
        WHILE @fila < 10 DO
            SET @letra := SUBSTRING('ABCDEFGHIJ', @fila + 1, 1);
            SET @col := 1;
            WHILE @col <= 3 DO
                INSERT INTO ASIENTO (id_localidad, numero)
                VALUES (localidad_id, CONCAT(@letra, @col));
                SET @col := @col + 1;
            END WHILE;
            SET @fila := @fila + 1;
        END WHILE;
    END LOOP;
    CLOSE cur;
END$$
DELIMITER ;

CALL generar_asientos_nuevos();
DROP PROCEDURE IF EXISTS generar_asientos_nuevos;

-- ============================================
-- Insertar partidos
-- ============================================
INSERT INTO PARTIDO_FUTBOL (equipo_local, equipo_visitante, fecha, lugar, id_estadio) VALUES
('Portugal', 'Uzbekistán', '2026-06-23 12:00:00', 'Houston Stadium, Houston', 8),
('Inglaterra', 'Ghana', '2026-06-23 15:00:00', 'Boston Stadium, Foxborough', 9),
('Panamá', 'Croacia', '2026-06-23 18:00:00', 'Toronto Stadium, Toronto', 10),
('Colombia', 'RD Congo', '2026-06-23 21:00:00', 'Guadalajara Stadium, Zapopan', 11);

-- ============================================
-- Insertar localidades por partido
-- Partidos 9-12, localidades PALCO/TRIBUNA/GENERAL/GENERAL_VISITA
-- ============================================
-- Partido 9 (Portugal vs Uzbekistán) - Houston (localidades 29-32)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(9, 'PALCO', 29, 100, 250.00),
(9, 'TRIBUNA', 30, 800, 120.00),
(9, 'GENERAL', 31, 3000, 55.00),
(9, 'GENERAL_VISITA', 32, 1000, 55.00);

-- Partido 10 (Inglaterra vs Ghana) - Boston (localidades 33-36)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(10, 'PALCO', 33, 80, 280.00),
(10, 'TRIBUNA', 34, 700, 130.00),
(10, 'GENERAL', 35, 2800, 60.00),
(10, 'GENERAL_VISITA', 36, 900, 60.00);

-- Partido 11 (Panamá vs Croacia) - Toronto (localidades 37-40)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(11, 'PALCO', 37, 60, 200.00),
(11, 'TRIBUNA', 38, 500, 100.00),
(11, 'GENERAL', 39, 2000, 45.00),
(11, 'GENERAL_VISITA', 40, 600, 45.00);

-- Partido 12 (Colombia vs RD Congo) - Guadalajara (localidades 41-44)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, id_localidad, disponibilidad, precio) VALUES
(12, 'PALCO', 41, 70, 230.00),
(12, 'TRIBUNA', 42, 600, 110.00),
(12, 'GENERAL', 43, 2500, 50.00),
(12, 'GENERAL_VISITA', 44, 800, 50.00);
