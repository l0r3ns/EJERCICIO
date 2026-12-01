drop database if exists ventas;
create database ventas character set latin1;
use ventas;

create table cliente (
id int unsigned auto_increment primary key,
nombre varchar(25),
primer_apellido varchar(15) not null,
ciudad varchar(100),
categoria int unsigned
);

create table comercial (
id int unsigned auto_increment primary key,
nombre varchar(100) not null,
apellido1 varchar(100) not null,
apellido2 varchar(100) ,
ciudad varchar(100),
comision float
);

-- una vez que ha ejecutado el script y ha craqdo la base de datos en mysql server, ¿que sentencia sql
-- deberia ejecutar para modificar el encoding de la base de datos y utilizar utf8mb4 en lugar de latin1?

alter database ventas character set utf8mb4;

-- modifique la columna nombre de la tabla para que pueda almacenar cadenas de hasta 100 caracteres y para que no pueda ser null

alter table cliente modify nombre varchar(100) not null;
show create table cliente;