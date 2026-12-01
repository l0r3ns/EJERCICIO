
-- Parte A:DISEÑO FÍSICO DE BASES DE DATOS
drop database if exists plataforma_proyectos;
create database plataforma_proyectos;
use plataforma_proyectos;

-- 1 Creamos tabla desarrolladores
create table desarrolladores(
id_desarrollador int auto_increment primary key,
usuario varchar(25) not null unique,
email varchar(50) not null unique,
fecha_registro date not null,
fecha_fin date,
nivel_experiencia enum("junior","mid","senior") not null
);

-- 2 Creamos tabla proyecto
create table proyecto(
id_proyecto int auto_increment primary key,
nombre varchar(100) not null,
descripcion text,
fecha_inicio date not null,
fecha_fin date,
estado enum("planificado","en desarrollo","finalizado") not null
);

-- 3 Creamos tabla asignaciones
create table asignaciones(
id_asignacion int auto_increment primary key,
id_desarrollador int not null unique,
id_proyecto int not null ,
rol varchar(30) not null,
fecha_asignacion date not null,
foreign key(id_desarrollador) references desarrolladores(id_desarrollador),
foreign key(id_proyecto) references proyecto(id_proyecto)
);


-- Parte B: GESTIÓN DE USUARIOS Y ROLES

-- 1 Creamos el usuario
drop user if exists'proyectos_app'@'localhost' ;
create user 'proyectos_app'@'localhost' identified by 'DevPass$2026';

-- 2 Creamos el rol lectura
drop role if exists 'rol_lectura';
create role 'rol_lectura';
grant select on plataforma_proyectos.* to 'rol_lectura';

-- 3 Creamos el rol edicion
drop role if exists 'rol_edicion';
create role 'rol_edicion';
grant insert, update on plataforma_proyectos.* to 'rol_edicion';

-- 4 Asignamos los roles al usuario y dejamos como rol predeterminado rol_lectura
grant 'rol_edicion' to 'proyectos_app'@'localhost';
grant 'rol_lectura' to 'proyectos_app'@'localhost';
set default role 'rol_lectura' to 'proyectos_app'@'localhost';

-- 5 Eliminamos los roles y los datos
drop user if exists'proyectos_app'@'localhost' ;
drop role if exists 'rol_edicion';
drop role if exists 'rol_lectura';




