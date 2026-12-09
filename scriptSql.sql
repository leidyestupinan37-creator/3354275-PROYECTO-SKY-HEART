
-- ==========================================
-- BASE DE DATOS SKY HEART
-- ==========================================

CREATE DATABASE IF NOT EXISTS skyheart;
USE skyheart;


-- ==========================================
-- 1. TIPOS DE DOCUMENTO
-- ==========================================

INSERT INTO tipo_documento (nombre)
SELECT datos.nombre
FROM (
    SELECT 'CC' AS nombre
    UNION ALL SELECT 'CE'
    UNION ALL SELECT 'TI'
    UNION ALL SELECT 'PP'
    UNION ALL SELECT 'RC'
) AS datos
WHERE NOT EXISTS (
    SELECT 1
    FROM tipo_documento td
    WHERE td.nombre = datos.nombre
);


-- ==========================================
-- 2. ROLES DEL SISTEMA
-- ==========================================

INSERT INTO roles (rol, descripcion)
VALUES
(
    'ROLE_ADMIN',
    'Administrador general encargado de gestionar el sistema, usuarios y reportes.'
),
(
    'ROLE_CLIENTE',
    'Cliente encargado de consultar productos y realizar pedidos.'
),
(
    'ROLE_DOMICILIARIO',
    'Encargado de realizar las entregas de los pedidos.'
),
(
    'ROLE_BODEGA',
    'Encargado de gestionar inventarios, productos e ingresos de mercancía.'
)
ON DUPLICATE KEY UPDATE
descripcion = VALUES(descripcion);


-- ==========================================
-- 3. TIPOS DE CLIENTE
-- ==========================================

INSERT INTO tipos_cliente (nombre)
SELECT datos.nombre
FROM (
    SELECT 'REGULAR' AS nombre
    UNION ALL SELECT 'FRECUENTE'
) AS datos
WHERE NOT EXISTS (
    SELECT 1
    FROM tipos_cliente tc
    WHERE tc.nombre = datos.nombre
);


-- ==========================================
-- 4. DEPARTAMENTOS
-- Solamente Bogotá y Cundinamarca
-- ==========================================

INSERT INTO departamentos (codigo, nombre)
VALUES
('11', 'Bogotá D.C.'),
('25', 'Cundinamarca')
ON DUPLICATE KEY UPDATE
nombre = VALUES(nombre);


-- ==========================================
-- 5. CIUDADES DE LAS TIENDAS
-- Bogotá D.C. y Zipaquirá
-- ==========================================

INSERT INTO ciudades (codigo, nombre, departamento_codigo)
VALUES
('11001', 'Bogotá D.C.', '11'),
('25899', 'Zipaquirá', '25')
ON DUPLICATE KEY UPDATE
nombre = VALUES(nombre),
departamento_codigo = VALUES(departamento_codigo);


-- ==========================================
-- 6. VERIFICAR LOS DATOS
-- ==========================================

SELECT * FROM tipo_documento;

SELECT * FROM roles;

SELECT * FROM tipos_cliente;

SELECT * FROM departamentos;

SELECT * FROM ciudades;

-- ==========================================
-- FIN DEL SCRIPT SKY HEART
-- ==========================================
