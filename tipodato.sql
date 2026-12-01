select @@global.sql_mode;
select @@session.sql_mode;

create database tiposdatos;
use tiposdatos;

create table test(data tinyint unsigned);

set sql_mode  =" ";
insert into test values (256);

