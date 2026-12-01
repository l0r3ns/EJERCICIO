drop database if exists plataforma_curso;
create database plataforma_curso;
use plataforma_curso;

create table cursos(
id_curso int auto_increment primary key,
titulo varchar(40) not null unique,
descripcion text,
precio decimal(7,2) not null check (precio>0),
nivel set("Iniciacion","Intermedio","Avanzado") not null
);

create table estudiante(
id_estudiante int auto_increment primary key,
nombre varchar(25) not null,
email varchar(100) not null unique,
fecha_nacimiento date not null,
pais varchar(50) not null default "España"
);

create table matriculas(
id_matricula int auto_increment primary key,
id_estudiante int not null,
id_curso int not null ,
fecha_matricula date not null,
estado_pago enum("Pendiente","Pagado","Rembolsado"),
foreign key(id_curso) references cursos(id_curso),
foreign key(id_estudiante) references estudiante(id_estudiante),
unique key repetir(id_estudiante,id_curso)
);