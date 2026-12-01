use jardineria;

-- 1
select codigo_pedido,fecha_pedido,fecha_esperada,fecha_entrega,codigo_cliente
from pedido 
where estado = 'entregado' 
and year(fecha_pedido)=2008 
and fecha_entrega is not null
and fecha_entrega>fecha_esperada
order by fecha_entrega desc, codigo_pedido;



-- 2
select codigo_producto, nombre, gama, cantidad_en_stock, precio_venta, precio_proveedor
from producto
where gama in ('Frutales', 'Ornamentales')
and precio_proveedor is not null
and precio_venta > 50
and cantidad_en_stock between 15 and 40
and precio_venta < (2*precio_proveedor)
order by precio_venta desc, codigo_producto;

-- 3
select nombre_cliente,ciudad,region,limite_credito
from cliente
where pais='Spain'
and limite_credito between 15000 and 100000
and  (ciudad like 'F%' or  ciudad like 'M%' or ciudad like 'B%')
and linea_direccion2 is null 
and region is not null 
order by limite_credito desc, nombre_cliente;

-- 4
select codigo_pedido 