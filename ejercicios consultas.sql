use reservas;

select*
from usuarios;

select distinct nombre
from usuarios;

select * from polideportivos where ciudad='Zaragoza';

select * from usuarios order by apellidos,nombre;

select * from usuarios order by apellidos desc,nombre;

select nombre "Nombre de usuario" from usuarios;

select id,codigo,tipo,precio,1.21 * precio "precio_iva" from pistas;

select * from usuarios where ciudad != 'Zaragoza';

select * from usuarios where id>10 and ciudad = 'Zaragoza';

select * from usuarios where ciudad = 'Zaragoza' or ciudad = 'Huesca';

select * from usuarios where not (ciudad = 'Zaragoza');

select nombre from polideportivos where ciudad like 'Z_______';

select nombre from polideportivos where ciudad like 'Z%';

select nombre from polideportivos where ciudad like '_a_t%';

select nombre, apellidos from usuarios where fecha_nacimiento is not null;

select * from polideportivos where ciudad in ('Zaragoza','Huesca','Teruel');

select * from polideportivos where ciudad not in ('Zaragoza','Huesca','Teruel');

select * from usuarios where fecha_nacimiento >= '2013-01-01' and fecha_nacimiento <='2013-12-31';

select * from usuarios where year(fecha_nacimiento)=2013;

-- Muestra en una sola columna los apellidos y los nombre ordenados por apellidos

select concat(apellidos, ',',nombre) from usuarios order by apellidos,nombre;

select * from usuarios order by apellidos, nombre limit 10;

select count(*) from polideportivos where ciudad = 'Zaragoza';

select sum(precio) from pistas where id_polideportivo =23;

select precio from pistas order by precio limit 1;
select min(precio) as "Pista mas barata" from pistas;
select max(precio) as "Pista mas cara" from pistas;
select avg(precio) as "Pista media" from pistas;

select upper('SQl es un lenguaje de consulta estructurado');
select lower('SQl es un lenguaje de consulta estructurado');
select length('SQl es un lenguaje de consulta estructurado');

select concat('Buenos','dias');
select trim(' curso de sql  ');

select replace('ABC ABC ABC', 'A','C');
select reverse('olam');
select now();
select sysdate();
select round(234.415,2);

select * from usuarios where fecha_nacimiento>='2013-01-01' and fecha_nacimiento< date_add('2013-01-01',interval 1 year);

select date_add('2013-01-01',interval 6 month);

select * from usuarios where fecha_nacimiento>='2013-01-01' and fecha_nacimiento< '2013-01-01'+interval 1 year
order by fecha_nacimiento;

select date_add('2013-01-01', interval 12 month);
select '2013-01-01'+interval 12 month;
select '2013-01-01'+interval 365 day;

select datediff('2022-02-23','2022-01-01');
select datediff('2022-01-01','2022-02-23');
select '2013-01-01' - interval 12 month;

select * from polideportivos order by ciudad;
select ciudad, count(*) N_polideportivos from polideportivos group by ciudad order by ciudad;

select ciudad, count(*) N_usuarios from usuarios group by ciudad order by ciudad;

select ciudad, count(*) as N_polideportivos from polideportivos group by ciudad having count(*)>10 order by ciudad;

select tipo, count(*) as N_pistas from pistas group by tipo order by tipo;

select tipo, count(*) as N_pistas from pistas group by tipo having count(*)>50 order by tipo;

select tipo, round(avg(precio),2) as precio_promedio from pistas group by tipo order by tipo;
