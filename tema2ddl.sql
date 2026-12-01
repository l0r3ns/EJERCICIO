
-- Muestra todas las bases de datos existentes en el servidor
SHOW databases;
-- Crea una base de datos llamada ejemplo2 con el juego de caracteres UTF8
create database ejemplo2 character set utf8;
-- Selecciona la  base de datos ejemplo2
use ejemplo2;
-- Muestra todas las variables del sistema character_set_database y collation_database
-- Esas variables muestran el codigo de caracteres y el cortejamiento que usa la base de datos
select @@character_set_database, @@collation_database;
-- Visualiza la sentencia de SQL que creo la base de datos ejemplo2
Show create database ejemplo2;

drop database ejemplo2;

drop database if exists proveedores;
-- crea la base de datos proveedores 
create database proveedores charset utf8mb4;
-- selecciona la base de datos porveedores
use proveedores;
-- crea la tabla categoria
create table categoria(
-- La columna id es una clave primaria entera sin signo con autoincremento
id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
-- La columna nombre es un varchar de longitud 100 que no admite valores nulos
nombre VARCHAR(100) NOT NULL
);

create table pieza(
-- la columna id es una clave primaria entera sin signo de incremento
id int unsigned auto_increment primary key, 
-- la columna nombre es un varchar de longitud 100 que no admite valores nulos
nombre 	varchar(100) not null,
-- la columna colo es un varchar de longitud 50 que no admite valores nulos
color varchar(50) not null, 
-- la columna precio guarda valores decimales de 7 digitos en total y 2 decimales.
-- No admite valores nulos t estos deben ser mayores que 0
precio decimal(7,2) not null check (precio>0),
-- la columna id categoria almacenara valores sin signo
-- No admite valores nulos
id_categoria int unsigned not null,
-- la columna id categoria es un clave foranea que referencia a la columna id de la tabla categoria que es la clave primaria 
foreign key (id_categoria) references categoria(id)
);
-- Se inserta una fila en categoria
insert into categoria (nombre) values("Herramientas");
-- Muestra las filas que hay en categoria
select*from categoria;

insert into pieza (nombre, color, precio, id_categoria) values("taladro","Azul","5","1");
select*from pieza;

drop database if exists agencia;
create database agencia charset utf8mb4;
use agencia;

create table turista(
id int unsigned auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(100) not null,
direccion varchar(100) not null,
telefono varchar(9) not null
);

insert into turista (nombre, apellidos, direccion, telefono) values("pepe","filpo","benalmadena","611586480"),("manolo","martinez","malaga","789259632");
select*from turista;


create table hotel (
id int unsigned auto_increment primary key,
nombre varchar(50) not null,
direccion varchar(100) not null,
ciudad varchar(25) not null,
plazas int unsigned not null default 0,
telefono varchar(9) not null 
);

insert into hotel (nombre,direccion,ciudad,plazas,telefono)values
("royal","avenida pricipal", "malaga","251","65795222"),("principe","calle larios", "malaga","252","6548943");
select * from hotel;

create table reserva(
id_turista int unsigned not null,
id_hotel int unsigned not null,
fecha_entrada datetime not null,
fecha_salida datetime not null,
regimen enum("MP","PC"),
primary key(id_turista,id_hotel),
foreign key(id_turista) references turista(id) on delete set null,
foreign key(id_hotel) references hotel(id) 
);

insert into reserva(id_turista, id_hotel,fecha_entrada,fecha_salida, regimen)values
(1,1,"2026-07-07 12:00","2026-07-14 12:00","MP"),(2,1,"2026-07-07 12:00","2026-07-20 12:00","PC");
select*from reserva;


drop database if exists agencia;
create database agencia charset utf8mb4;
use agencia;

create table turista(
id int unsigned auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(100) not null,
direccion varchar(100) not null,
telefono varchar(9) not null
);

insert into turista (nombre, apellidos, direccion, telefono) values("pepe","filpo","benalmadena","611586480"),("manolo","martinez","malaga","789259632");
select*from turista;


create table hotel (
id int unsigned auto_increment primary key,
nombre varchar(50) not null,
direccion varchar(100) not null,
ciudad varchar(25) not null,
plazas int unsigned not null default 0,
telefono varchar(9) not null 
);

insert into hotel (nombre,direccion,ciudad,plazas,telefono)values
("royal","avenida pricipal", "malaga","251","65795222"),("principe","calle larios", "malaga","252","6548943");
select * from hotel;

create table reserva(
id_turista int unsigned not null,
id_hotel int unsigned not null,
fecha_entrada datetime not null,
fecha_salida datetime not null,
regimen enum("MP","PC"),
primary key(id_turista,id_hotel),
foreign key(id_turista) references turista(id) on delete cascade,
foreign key(id_hotel) references hotel(id) 
);

insert into reserva(id_turista, id_hotel,fecha_entrada,fecha_salida, regimen)values
(1,1,"2026-07-07 12:00","2026-07-14 12:00","MP"),(2,1,"2026-07-07 12:00","2026-07-20 12:00","PC");
select * from reserva;

delete from turista where id=1;


drop database if exists agencia;
create database agencia charset utf8mb4;
use agencia;

create table turista(
id int unsigned auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(100) not null,
direccion varchar(100) not null,
telefono varchar(9) not null
);

insert into turista (nombre, apellidos, direccion, telefono) values("pepe","filpo","benalmadena","611586480"),("manolo","martinez","malaga","789259632");
select*from turista;


create table hotel (
id int unsigned auto_increment primary key,
nombre varchar(50) not null,
direccion varchar(100) not null,
ciudad varchar(25) not null,
plazas int unsigned not null default 0,
telefono varchar(9) not null 
);

insert into hotel (nombre,direccion,ciudad,plazas,telefono)values
("royal","avenida pricipal", "malaga","251","65795222"),("principe","calle larios", "malaga","252","6548943");
select * from hotel;

create table reserva(
id int unsigned auto_increment primary key,
id_turista int unsigned ,
id_hotel int unsigned ,
fecha_entrada datetime not null,
fecha_salida datetime not null,
regimen enum("MP","PC"),
UNIQUE(id_turista,id_hotel),
foreign key(id_turista) references turista(id) on delete set null,
foreign key(id_hotel) references hotel(id) on delete set null
);

insert into reserva(id_turista, id_hotel,fecha_entrada,fecha_salida, regimen)values
(1,1,"2026-07-07 12:00","2026-07-14 12:00","MP"),(2,1,"2026-07-07 12:00","2026-07-20 12:00","PC");
select*from reserva;

alter table usuario modify nombre varchar(50) not null;
describe hotel ;

alter table hotel change nombre nombre_hotel varchar(30) not null;
alter table hotel change nombre_hotel nombre varchar(50) not null;

alter table reserva alter regimen set default "MP";
alter table reserva alter regimen drop default;

alter table hotel add num_estellas int check(num_estrellas > 0 and num_estrellas <=5);

describe reserva;

insert into hotel(nombre, direccion, ciudad, plazas, telefono, num_estrellas)
values("malaga palacio", "Larios 11", "Malaga", 250,95232124,5);

alter table hotel drop num_estrellas;

alter table hotel add num_estellas int check(num_estrellas > 0 and num_estrellas <=5);

