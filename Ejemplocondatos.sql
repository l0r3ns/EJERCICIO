drop database if exists escuela;
create database escuela charset utf8mb4;
use escuela;

create table alumnos(
id int unsigned auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(50) not null,
curso varchar(10) not null
);

insert into alumnos (nombre, apellidos, curso) values
("Ana","Pérez López","1º ESO"),
("Juan","Torres Ruiz","1º ESO"),
("Lucía","Martínez Gil","2º ESO");
select*from alumnos;

create table profesor(
id int unsigned primary key,
nombre varchar(50) not null,
apellidos varchar(50) not null,
especialidad varchar(25) not null
);

insert into profesor (id, nombre, apellidos, especialidad) values
(10,"María","Pérez López","Matemáticas"),
(11,"José","Romero Díaz","Historia");
select*from profesor;