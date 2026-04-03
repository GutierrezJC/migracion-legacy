-- ============================================================
-- Inversiones del Caribe SA - Datos de Prueba
-- Ejecutar DESPUÉS de que bd.sql ya esté aplicado
-- Clientes ya insertados:
--   30a6dedd-2aa5-11f1-a72f-a2413509ac9e → Carlos Martínez
--   30aa171a-2aa5-11f1-a72f-a2413509ac9e → Laura Gómez
--   dec72e21-248f-4f5d-aff8-4113e0969a5c → jeank gutierres
-- ============================================================

USE inversiones_caribe;

-- ============================================================
-- PROVEEDORES
-- ============================================================
INSERT INTO proveedores (id, cedula, nombre, telefono, email, direccion, created_at) VALUES
(
  'prov0001-1111-1111-1111-000000000001',
  '3101234567',
  'Distribuidora Nacional SA',
  '22001234',
  'ventas@distnacional.com',
  'Zona Industrial, San José',
  NOW()
),
(
  'prov0002-2222-2222-2222-000000000002',
  '3209876543',
  'Importaciones del Caribe Ltda',
  '25509876',
  'info@importcaribe.com',
  'Puerto Limón, CR',
  NOW()
);

-- ============================================================
-- EMPLEADOS
-- ============================================================
INSERT INTO empleados (id, cedula, nombre, apellidos, telefono, email, puesto, salario, fecha_ingreso, created_at) VALUES
(
  'empl0001-1111-1111-1111-000000000001',
  '1087650001',
  'Ana',
  'Rodríguez Mora',
  '83001111',
  'ana.rodriguez@invercaribe.com',
  'Vendedora',
  650000.00,
  '2023-03-15',
  NOW()
),
(
  'empl0002-2222-2222-2222-000000000002',
  '2056780002',
  'Miguel',
  'Torres Jiménez',
  '87002222',
  'miguel.torres@invercaribe.com',
  'Cajero',
  500000.00,
  '2024-01-10',
  NOW()
);

-- ============================================================
-- PRODUCTOS
-- ============================================================
INSERT INTO productos (id, codigo, nombre, descripcion, categoria, precio, stock, proveedor_id, created_at) VALUES
(
  'prod0001-1111-1111-1111-000000000001',
  'TV-32-001',
  'Televisor 32 pulgadas',
  'Smart TV HD con WiFi incorporado',
  'Electrodomésticos',
  180000.00,
  15,
  'prov0001-1111-1111-1111-000000000001',
  NOW()
),
(
  'prod0002-2222-2222-2222-000000000002',
  'LIC-001',
  'Licuadora 2L',
  'Licuadora de alta potencia 700W',
  'Electrodomésticos',
  36000.00,
  30,
  'prov0001-1111-1111-1111-000000000001',
  NOW()
),
(
  'prod0003-3333-3333-3333-000000000003',
  'NEV-SM-001',
  'Nevera pequeña 120L',
  'Refrigeradora compacta ideal para habitaciones',
  'Electrodomésticos',
  300000.00,
  8,
  'prov0002-2222-2222-2222-000000000002',
  NOW()
),
(
  'prod0004-4444-4444-4444-000000000004',
  'VEN-001',
  'Ventilador de pedestal',
  'Ventilador 3 velocidades con control remoto',
  'Electrodomésticos',
  24000.00,
  50,
  'prov0002-2222-2222-2222-000000000002',
  NOW()
),
(
  'prod0005-5555-5555-5555-000000000005',
  'MIC-001',
  'Microondas 20L',
  'Microondas digital con 10 niveles de potencia',
  'Electrodomésticos',
  90000.00,
  20,
  'prov0001-1111-1111-1111-000000000001',
  NOW()
);

-- ============================================================
-- VENTAS
-- V1: Carlos  | contado | TV         | subtotal=180000 total=180000 puntos=180000
-- V2: Laura   | contado | Lic+Vent   | subtotal=60000  total=60000  puntos=60000
-- V3: jeank   | credito | Microondas | subtotal=90000  total=112500 puntos=0
-- V4: Carlos  | credito | Nevera     | subtotal=300000 total=375000 puntos=0
-- ============================================================
INSERT INTO ventas (id, cliente_id, empleado_id, tipo, subtotal, total, puntos_generados, fecha, credito_id) VALUES
(
  'vent0001-1111-1111-1111-000000000001',
  '30a6dedd-2aa5-11f1-a72f-a2413509ac9e',
  'empl0001-1111-1111-1111-000000000001',
  'contado', 180000.00, 180000.00, 180000,
  '2026-03-10 10:30:00', NULL
),
(
  'vent0002-2222-2222-2222-000000000002',
  '30aa171a-2aa5-11f1-a72f-a2413509ac9e',
  'empl0002-2222-2222-2222-000000000002',
  'contado', 60000.00, 60000.00, 60000,
  '2026-03-15 14:00:00', NULL
),
(
  'vent0003-3333-3333-3333-000000000003',
  'dec72e21-248f-4f5d-aff8-4113e0969a5c',
  'empl0001-1111-1111-1111-000000000001',
  'credito', 90000.00, 112500.00, 0,
  '2025-12-05 09:00:00', NULL
),
(
  'vent0004-4444-4444-4444-000000000004',
  '30a6dedd-2aa5-11f1-a72f-a2413509ac9e',
  'empl0002-2222-2222-2222-000000000002',
  'credito', 300000.00, 375000.00, 0,
  '2026-02-01 11:00:00', NULL
);

-- ============================================================
-- VENTA ITEMS
-- ============================================================
INSERT INTO venta_items (id, venta_id, producto_id, producto_nombre, cantidad, precio_unitario, subtotal) VALUES
(
  'vi010001-1111-1111-1111-000000000001',
  'vent0001-1111-1111-1111-000000000001',
  'prod0001-1111-1111-1111-000000000001',
  'Televisor 32 pulgadas', 1, 180000.00, 180000.00
),
(
  'vi020001-1111-1111-1111-000000000002',
  'vent0002-2222-2222-2222-000000000002',
  'prod0002-2222-2222-2222-000000000002',
  'Licuadora 2L', 1, 36000.00, 36000.00
),
(
  'vi020002-2222-2222-2222-000000000002',
  'vent0002-2222-2222-2222-000000000002',
  'prod0004-4444-4444-4444-000000000004',
  'Ventilador de pedestal', 1, 24000.00, 24000.00
),
(
  'vi030001-3333-3333-3333-000000000003',
  'vent0003-3333-3333-3333-000000000003',
  'prod0005-5555-5555-5555-000000000005',
  'Microondas 20L', 1, 90000.00, 90000.00
),
(
  'vi040001-4444-4444-4444-000000000004',
  'vent0004-4444-4444-4444-000000000004',
  'prod0003-3333-3333-3333-000000000003',
  'Nevera pequeña 120L', 1, 300000.00, 300000.00
);

-- ============================================================
-- CREDITOS
-- CRED1 (jeank): fecha_inicio 2025-12-05, sin abonos → en mora (>2 meses)
-- CRED2 (Carlos): 1 abono ya pagado → saldo 312,500
-- ============================================================
INSERT INTO creditos
  (id, venta_id, cliente_id, monto_original, monto_total, saldo_pendiente,
   cuota_mensual, meses_plazo, fecha_inicio, fecha_ultimo_abono, estado, intereses_moratorios)
VALUES
(
  'cred0001-1111-1111-1111-000000000001',
  'vent0003-3333-3333-3333-000000000003',
  'dec72e21-248f-4f5d-aff8-4113e0969a5c',
  90000.00, 112500.00, 112500.00,
  18750.00, 6, '2025-12-05', NULL, 'activo', 0.00
),
(
  'cred0002-2222-2222-2222-000000000002',
  'vent0004-4444-4444-4444-000000000004',
  '30a6dedd-2aa5-11f1-a72f-a2413509ac9e',
  300000.00, 375000.00, 312500.00,
  62500.00, 6, '2026-02-01', '2026-03-01', 'activo', 0.00
);

-- Enlazar ventas con sus créditos
UPDATE ventas SET credito_id = 'cred0001-1111-1111-1111-000000000001'
WHERE id = 'vent0003-3333-3333-3333-000000000003';

UPDATE ventas SET credito_id = 'cred0002-2222-2222-2222-000000000002'
WHERE id = 'vent0004-4444-4444-4444-000000000004';

-- ============================================================
-- ABONOS
-- Primera cuota de Carlos ya pagada
-- ============================================================
INSERT INTO abonos (id, credito_id, monto, fecha) VALUES
(
  'abon0001-1111-1111-1111-000000000001',
  'cred0002-2222-2222-2222-000000000002',
  62500.00,
  '2026-03-01 10:00:00'
);

-- ============================================================
-- ACTUALIZAR STOCK (descontar lo vendido)
-- ============================================================
UPDATE productos SET stock = 14 WHERE id = 'prod0001-1111-1111-1111-000000000001';
UPDATE productos SET stock = 29 WHERE id = 'prod0002-2222-2222-2222-000000000002';
UPDATE productos SET stock =  7 WHERE id = 'prod0003-3333-3333-3333-000000000003';
UPDATE productos SET stock = 49 WHERE id = 'prod0004-4444-4444-4444-000000000004';
UPDATE productos SET stock = 19 WHERE id = 'prod0005-5555-5555-5555-000000000005';

-- ============================================================
-- ACTUALIZAR PUNTOS (ventas de contado: 1 punto por colón)
-- Carlos: 15 + 180,000 = 180,015
-- Laura:   0 +  60,000 =  60,000
-- ============================================================
UPDATE clientes SET puntos = 180015 WHERE id = '30a6dedd-2aa5-11f1-a72f-a2413509ac9e';
UPDATE clientes SET puntos =  60000 WHERE id = '30aa171a-2aa5-11f1-a72f-a2413509ac9e';
