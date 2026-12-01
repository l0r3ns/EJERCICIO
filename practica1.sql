-- eliminamos la base de datos si existe
drop database if exists instituto;

-- creamos la base de datos
create database instituto;

-- inicializamos la base de datos
use instituto; 
 
-- creamos las tablas
create table profesores(
DNI char(9) primary key,
nombre varchar(40) not null,
direccion varchar(50) not null,
telefono varchar(15) not null
);


create table modulos(
codigo varchar(10) primary key,
nombre varchar(40) not null,
curso varchar(10) not null,
DNI_profesor char(9),
constraint dni_profesor_fk foreign key(DNI_profesor) references profesores(DNI)
);

create table alumnos(
N_exp varchar(10) primary key,
Nombre varchar(40) not null,
apellidos varchar(50) not null,
Fecha_nac date not null,
N_exp_delegado varchar(10),
grupo varchar(10) not null,
foreign key(N_exp_delegado) references alumnos(N_exp)
);

create table matriculaciones(
N_exp_alumno varchar(10),
Codigo_modulo varchar(10),
primary key (N_exp_alumno, Codigo_modulo),
foreign key(N_exp_alumno) references alumnos(N_exp)
);

-- eliminamos la clave foranea
alter table modulos drop foreign key dni_profesor_fk;

-- eliminamos la clave primaria
alter table modulos drop primary key;

--  Modificación de Tipo de Dato en `modulos`
alter table modulos modify codigo int(4) zerofill;

-- Redefinición de Clave Primaria en `modulos`
alter table modulos add primary key (codigo);

--  Recreación de Clave Foránea en `modulos`
alter table modulos add constraint dni_profesor_fk foreign key(DNI_profesor) references profesores(DNI);

-- Ajuste de Clave Foránea en `matriculaciones`
alter table matriculaciones modify Codigo_modulo int(4) zerofill;

-- Creación de Clave Foránea en `matriculaciones`
alter table matriculaciones add constraint Codigo_modulo_fk foreign key(Codigo_modulo) references modulos(codigo);


-- eliminamos la base de datos si existe
drop database if exists ejemplos_alter;

-- creamos la base de datos
create database ejemplos_alter;

--  Selección de la base de datos
use ejemplos_alter;

-- creamos las tablas
create table usuario(
id int unsigned auto_increment primary key,
nombre_usuario varchar(25),
rol enum ("Estudiante","Profesor") not null 
);

-- Modificación de Tipo y Restricción
alter table usuario modify nombre_usuario varchar(50) not null;

-- Renombrado de Columna
alter table usuario change nombre_usuario  nombre varchar(50) not null ;

-- Asignación de Valor por Defecto
alter table usuario alter rol set default 'Profesor';

-- Eliminación de Valor por Defecto
alter table usuario alter rol drop default;

-- Añadir fecha de nacimiento
 alter table usuario add fecha_nacimiento date not null;
 
-- Añadir primer apellido con posición específica
 alter table usuario add apellido1 varchar(50) after nombre;
 
 -- Añadir segundo apellido con posición específica
alter table usuario add apellido2 varchar(50) after apellido1;
  
-- Eliminación de Columna
 alter table usuario drop fecha_nacimiento;
 
 -- mostrar estructura
 desc usuario;
 
 -- mostrar tablas
 show tables;
 
 -- mostrar sentencia
 show create table usuario;



