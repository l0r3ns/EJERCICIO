create database if not exists tienda;
use tienda;

create table clientes(
id_cliente int not null,
nombre varchar(50) not null,
email varchar(100) not null
);

create table pedidos(
id_pedido int not null,
fecha date not null,
importe decimal(10,2) not null,
id_cliente int not null
);

alter table clientes add constraint pk_clientes primary key(id_clientes);
alter table pedidos add constraint pk_pedidos primary key(id_pedidos);

alter table pedidos add constraint fk_pedidos_clientes foreign key (id_cliente) references clientes(id_cliente);

alter table pedido
drop foreign key fk_pedidos_clientes;

alter table clientes
drop primary key;