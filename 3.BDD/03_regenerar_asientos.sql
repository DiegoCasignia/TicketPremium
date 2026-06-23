-- Regenerar asientos: 30 por localidad, 3 por fila (10 filas)
USE federacion_futbol_db;

DELETE FROM ASIENTO;

DELIMITER $$
CREATE PROCEDURE regenerar_asientos()
BEGIN
    DECLARE done INT DEFAULT FALSE;
    DECLARE localidad_id INT;
    DECLARE letras CHAR(10) DEFAULT 'ABCDEFGHIJ';
    DECLARE cur CURSOR FOR SELECT id_localidad FROM LOCALIDAD;
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET done = TRUE;

    OPEN cur;
    read_loop: LOOP
        FETCH cur INTO localidad_id;
        IF done THEN
            LEAVE read_loop;
        END IF;

        SET @fila := 0;
        WHILE @fila < 10 DO
            SET @letra := SUBSTRING(letras, @fila + 1, 1);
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

CALL regenerar_asientos();
DROP PROCEDURE IF EXISTS regenerar_asientos;

SELECT COUNT(*) AS total_asientos FROM ASIENTO;
