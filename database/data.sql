USE sgt;

-- 1. clientes (5 registros)
INSERT INTO clientes (nombre, documento_identidad, telefono, email) VALUES
('Ana Lucía Morales', '1845920140101', '5512-3401', 'ana.morales@correo.com'),
('Carlos Eduardo Pérez', '2390817260101', '5512-3402', 'carlos.perez@correo.com'),
('María José Castillo', '2918273640108', '5512-3403', 'maria.castillo@correo.com'),
('Luis Fernando Gómez', '1756483920101', '5512-3404', 'luis.gomez@correo.com'),
('Sofía Alejandra Ruiz', '3049586710101', '5512-3405', 'sofia.ruiz@correo.com');

-- 2. vehiculos (5 registros)
INSERT INTO vehiculos (cliente_id, placa, marca, modelo) VALUES
(1, 'P-401KLM', 'Toyota', 'Corolla 2018'),
(2, 'P-512NRT', 'Hyundai', 'Tucson 2020'),
(3, 'P-623VXZ', 'Mazda', 'CX-5 2019'),
(4, 'P-734BGH', 'Nissan', 'Sentra 2017'),
(5, 'P-845JLP', 'Kia', 'Rio 2021');

-- 3. proveedores (5 registros)
INSERT INTO proveedores (nombre, contacto) VALUES
('Repuestos del Norte', 'ventas@repuestosnorte.com - 2245-1001'),
('AutoPartes Central', 'pedidos@autopartescentral.com - 2245-1002'),
('Lubricantes y Filtros SA', 'contacto@lubrifiltros.com - 2245-1003'),
('Frenos y Suspensión Express', 'info@frenosexpress.com - 2245-1004'),
('Importadora Eléctrica Automotriz', 'soporte@iea.com - 2245-1005');

-- 4. pedidos_compra (5 registros)
INSERT INTO pedidos_compra (proveedor_id, fecha_pedido) VALUES
(1, '2026-12-01'),
(2, '2026-12-03'),
(3, '2026-12-05'),
(4, '2026-12-08'),
(5, '2026-12-10');

-- 5. repuesto_tipos (5 registros)
INSERT INTO repuesto_tipos (nombre) VALUES
('Filtración'),
('Frenos'),
('Lubricantes'),
('Suspensión'),
('Sistema Eléctrico');

-- 6. repuestos (5 registros)
INSERT INTO repuestos (nombre, repuesto_tipo_id, proveedor_id, precio_compra, precio_venta, cantidad_stock, stock_minimo) VALUES
('Filtro de aceite sintético', 1, 3, 45.00, 75.00, 40, 10),
('Pastillas de freno delanteras', 2, 4, 180.00, 280.00, 25, 6),
('Aceite motor 5W-30 (1 galón)', 3, 3, 130.00, 195.00, 35, 8),
('Amortiguador delantero', 4, 1, 350.00, 520.00, 15, 4),
('Batería 12V 60Ah', 5, 5, 550.00, 790.00, 12, 3);

-- 7. pedidos_compra_detalle (5 registros)
INSERT INTO pedidos_compra_detalle (pedido_compra_id, repuesto_id, cantidad, costo_unitario) VALUES
(1, 4, 6, 350.00),
(2, 1, 15, 45.00),
(3, 3, 20, 130.00),
(4, 2, 10, 180.00),
(5, 5, 5, 550.00);

-- 8. mantenimiento_tipos (5 registros)
INSERT INTO mantenimiento_tipos (nombre) VALUES
('Mantenimiento Preventivo'),
('Mantenimiento Correctivo'),
('Sistema de Frenos'),
('Suspensión y Dirección'),
('Diagnóstico Eléctrico');

-- 9. servicio_estados (5 registros)
INSERT INTO servicio_estados (nombre) VALUES
('Recibido'),
('En Proceso'),
('En Espera de Repuesto'),
('Completado'),
('Entregado');

-- 10. servicios (5 registros)
INSERT INTO servicios (vehiculo_id, mantenimiento_tipo_id, fecha_recepcion, fecha_entrega, descripcion_problema, costo_mano_obra, estado_id) VALUES
(1, 1, '2026-12-02', '2026-12-02', 'Cambio de aceite y filtro de rutina', 150.00, 5),
(2, 3, '2026-12-04', '2026-12-05', 'Rechinido al frenar en ruedas delanteras', 250.00, 4),
(3, 4, '2026-12-06', NULL, 'Golpeteo en tren delantero al pasar túmulos', 320.00, 2),
(4, 5, '2026-12-09', NULL, 'Vehículo no enciende por las mañanas', 180.00, 3),
(5, 2, '2026-12-11', '2026-12-12', 'Revisión general y afinación menor', 220.00, 4);

-- 11. servicios_repuestos (5 registros)
INSERT INTO servicios_repuestos (servicio_id, repuesto_id, cantidad_usada, precio_unitario_venta) VALUES
(1, 1, 1, 75.00),
(1, 3, 1, 195.00),
(2, 2, 1, 280.00),
(3, 4, 2, 520.00),
(5, 1, 1, 75.00);

-- 12. tecnicos (5 registros)
INSERT INTO tecnicos (nombre, valor_por_hora) VALUES
('Jorge Armando López', 85.00),
('Diego Alejandro Mendoza', 95.00),
('Kevin Estuardo Herrera', 75.00),
('Mario Roberto Castañeda', 90.00),
('Andrés Felipe Vargas', 80.00);

-- 13. servicios_tecnicos (5 registros)
INSERT INTO servicios_tecnicos (servicio_id, tecnico_id, horas_trabajadas) VALUES
(1, 1, 1.50),
(2, 2, 2.50),
(3, 4, 3.00),
(4, 3, 2.00),
(5, 5, 2.00);

-- 14. facturas (5 registros)
INSERT INTO facturas (servicio_id, fecha_emision, total_repuestos, total_mano_obra, impuestos, total_final) VALUES
(1, '2026-12-02', 270.00, 150.00, 50.40, 470.40),
(2, '2026-12-05', 280.00, 250.00, 63.60, 593.60),
(3, '2026-12-07', 1040.00, 320.00, 163.20, 1523.20),
(4, '2026-12-10', 0.00, 180.00, 21.60, 201.60),
(5, '2026-12-12', 75.00, 220.00, 35.40, 330.40);