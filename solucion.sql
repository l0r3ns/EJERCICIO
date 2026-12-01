use jardineria;
-- Ejercicio 1 · 5 filas
SELECT codigo_pedido, fecha_pedido, fecha_esperada, fecha_entrega, codigo_cliente
FROM pedido
WHERE estado = 'Entregado'
 AND fecha_pedido BETWEEN '2008-01-01' AND '2008-12-31'
 AND fecha_entrega IS NOT NULL
 AND fecha_entrega > fecha_esperada
ORDER BY fecha_entrega DESC, codigo_pedido;
-- Ejercicio 2 · 3 filas
SELECT codigo_producto, nombre, gama, cantidad_en_stock, precio_venta, precio_proveedor
FROM producto
WHERE gama IN ('Frutales', 'Ornamentales')
 AND precio_proveedor IS NOT NULL
 AND precio_venta > 50
 AND cantidad_en_stock BETWEEN 15 AND 40
 AND precio_venta < precio_proveedor * 2
ORDER BY precio_venta DESC, codigo_producto;
-- Ejercicio 3 · 3 filas
SELECT nombre_cliente, ciudad, region, limite_credito
FROM cliente
WHERE pais = 'Spain'
 AND limite_credito BETWEEN 15000 AND 100000
 AND (ciudad LIKE 'F%' OR ciudad LIKE 'M%' OR ciudad LIKE 'B%')
 AND linea_direccion2 IS NULL
 AND region IS NOT NULL
ORDER BY limite_credito DESC, nombre_cliente;
-- Ejercicio 4 · 16 filas
SELECT codigo_pedido, fecha_pedido, fecha_esperada, estado, codigo_cliente
FROM pedido
WHERE (estado = 'Rechazado' OR estado = 'Pendiente')
 AND fecha_entrega IS NULL
 AND fecha_esperada < '2009-02-01'
 AND comentarios IS NOT NULL
 AND codigo_cliente NOT IN (5, 7)
ORDER BY fecha_esperada, codigo_pedido;
-- Ejercicio 5 · 5 filas
SELECT nombre, apellido1, email, codigo_oficina, puesto
FROM empleado
WHERE puesto <> 'Representante Ventas'
 AND codigo_jefe IS NOT NULL
 AND email LIKE '%@jardineria.es'
 AND codigo_oficina IN ('TAL-ES', 'MAD-ES', 'BCN-ES')
ORDER BY codigo_oficina, apellido1, nombre;
-- Ejercicio 6 · 8 filas
SELECT estado,
 YEAR(fecha_pedido) AS anio,
 COUNT(*) AS n_pedidos,
 MIN(fecha_pedido) AS fecha_primera,
 MAX(fecha_pedido) AS fecha_ultima
FROM pedido
WHERE fecha_pedido >= '2007-01-01'
GROUP BY estado, YEAR(fecha_pedido)
ORDER BY anio, estado;
-- Ejercicio 7 · 3 filas
SELECT proveedor,
 COUNT(*) AS n_productos,
 AVG(precio_venta) AS precio_medio,
 SUM(cantidad_en_stock) AS stock_total
FROM producto
WHERE precio_proveedor IS NOT NULL
GROUP BY proveedor
HAVING COUNT(*) >= 10
 AND AVG(precio_venta) > 22
 AND SUM(cantidad_en_stock) > 1000
ORDER BY n_productos DESC, proveedor;
-- Ejercicio 8 · 6 filas
SELECT forma_pago,
 YEAR(fecha_pago) AS anio,
 COUNT(*) AS n_pagos,
 SUM(total) AS importe_total,
 AVG(total) AS importe_medio
FROM pago
GROUP BY forma_pago, YEAR(fecha_pago)
ORDER BY anio, forma_pago;
-- Ejercicio 9 · 3 filas
SELECT codigo_cliente,
 COUNT(*) AS n_pagos,
 SUM(total) AS importe_total,
 MIN(fecha_pago) AS primer_pago,
 MAX(fecha_pago) AS ultimo_pago
FROM pago
GROUP BY codigo_cliente
HAVING COUNT(*) >= 2
 AND SUM(total) > 10000
ORDER BY importe_total DESC, codigo_cliente;
-- Ejercicio 10 · 9 filas
SELECT codigo_producto,
 COUNT(*) AS n_lineas,
 SUM(cantidad) AS unidades,
 AVG(precio_unidad) AS precio_medio
FROM detalle_pedido
GROUP BY codigo_producto
HAVING COUNT(*) >= 3
 AND SUM(cantidad) >= 50
 AND AVG(precio_unidad) > 15
ORDER BY unidades DESC, codigo_product