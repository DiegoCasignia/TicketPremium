-- ============================================
-- SCRIPT: 02_carga_datos_iniciales.sql
-- Carga de datos de prueba
-- ============================================

USE federacion_futbol_db;

-- Insertar partidos de fútbol
INSERT INTO PARTIDO_FUTBOL (equipo_local, equipo_visitante, fecha, lugar) VALUES
('Barcelona SC', 'Emelec', '2026-05-25 19:00:00', 'Estadio Monumental, Guayaquil'),
('Liga de Quito', 'Aucas', '2026-05-28 18:30:00', 'Estadio Rodrigo Paz Delgado, Quito'),
('Nacional', 'Peñarol', '2026-06-02 20:00:00', 'Estadio Centenario, Montevideo'),
('Independiente del Valle', 'Barcelona SC', '2026-06-10 19:00:00', 'Estadio Banco Guayaquil, Quito'),
('Emelec', 'Liga de Quito', '2026-06-15 20:30:00', 'Estadio George Capwell, Guayaquil'),
('Aucas', 'Nacional', '2026-06-22 18:00:00', 'Estadio Gonzalo Pozo, Quito'),
('Peñarol', 'Independiente del Valle', '2026-07-05 19:30:00', 'Estadio Campeón del Siglo, Montevideo'),
('Barcelona SC', 'Nacional', '2026-07-12 20:00:00', 'Estadio Monumental, Guayaquil');

-- Insertar localidades para el partido 1 (Barcelona SC vs Emelec)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(1, 'PALCO', 50, 150.00),
(1, 'TRIBUNA', 300, 80.00),
(1, 'GENERAL', 1500, 35.00),
(1, 'GENERAL_VISITA', 500, 35.00);

-- Insertar localidades para el partido 2 (Liga de Quito vs Aucas)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(2, 'PALCO', 40, 120.00),
(2, 'TRIBUNA', 250, 65.00),
(2, 'GENERAL', 1200, 30.00),
(2, 'GENERAL_VISITA', 400, 30.00);

-- Insertar localidades para el partido 3 (Nacional vs Peñarol)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(3, 'PALCO', 60, 200.00),
(3, 'TRIBUNA', 500, 100.00),
(3, 'GENERAL', 2000, 50.00),
(3, 'GENERAL_VISITA', 800, 50.00);

-- Insertar localidades para el partido 4 (Independiente del Valle vs Barcelona SC)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(4, 'PALCO', 30, 130.00),
(4, 'TRIBUNA', 200, 70.00),
(4, 'GENERAL', 1000, 30.00),
(4, 'GENERAL_VISITA', 300, 30.00);

-- Insertar localidades para el partido 5 (Emelec vs Liga de Quito)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(5, 'PALCO', 45, 140.00),
(5, 'TRIBUNA', 280, 75.00),
(5, 'GENERAL', 1400, 35.00),
(5, 'GENERAL_VISITA', 450, 35.00);

-- Insertar localidades para el partido 6 (Aucas vs Nacional)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(6, 'PALCO', 25, 110.00),
(6, 'TRIBUNA', 180, 60.00),
(6, 'GENERAL', 900, 25.00),
(6, 'GENERAL_VISITA', 350, 25.00);

-- Insertar localidades para el partido 7 (Peñarol vs Independiente del Valle)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(7, 'PALCO', 55, 180.00),
(7, 'TRIBUNA', 400, 90.00),
(7, 'GENERAL', 1800, 45.00),
(7, 'GENERAL_VISITA', 600, 45.00);

-- Insertar localidades para el partido 8 (Barcelona SC vs Nacional)
INSERT INTO LOCALIDAD_PARTIDO (codigo_partido, codigo_localidad, disponibilidad, precio) VALUES
(8, 'PALCO', 50, 160.00),
(8, 'TRIBUNA', 320, 85.00),
(8, 'GENERAL', 1600, 40.00),
(8, 'GENERAL_VISITA', 550, 40.00);

-- Verificar datos insertados
SELECT p.codigo, p.equipo_local, p.equipo_visitante, p.fecha, p.lugar,
       COUNT(l.codigo_localidad) AS total_localidades
FROM PARTIDO_FUTBOL p
LEFT JOIN LOCALIDAD_PARTIDO l ON p.codigo = l.codigo_partido
GROUP BY p.codigo
ORDER BY p.fecha;