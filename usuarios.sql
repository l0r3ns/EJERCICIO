
create user if not exists 'miguel'@'localhost' identified by '1234';

drop user if exists 'miguel'@'localhost';
create user if not exists 'miguel'@'localhost' identified by '1234';
select user, host from mysql.user;
grant all privileges on world.* to 'miguel'@'localhost';
revoke all privileges, grant option from  'miguel'@'localhost';

drop user if exists 'antonio'@'localhost';
create user if not exists 'antonio'@'localhost' identified by '1234';
grant select,insert,update,delete on world.* to 'miguel'@'localhost';

drop user if exists 'pepe'@'localhost';
create user if not exists 'pepe'@'localhost' identified by '1234';
grant select on world.city to 'miguel'@'localhost' with grant option;

revoke select,insert,update,delete on world.* from  'miguel'@'localhost';

grant select on world.country to 'antonio'@'localhost';

show grants for 'antonio'@'localhost';

drop role if exists 'rol_lectura_escritura','rol_lectura','rol_escritura';
create role 'rol_lectura_escritura','rol_lectura','rol_escritura';

grant all on world.* to 'rol_lectura_escritura';
grant select on world.* to 'rol_lectura';
grant insert, update, delete on world.* to 'rol_escritura';

drop user if exists 'admin'@'localhost';
create user if not exists 'admin'@'localhost' identified by '1234';

drop user if exists 'usuartio_lectura_1'@'localhost';
create user if not exists 'usuartio_lectura_1'@'localhost' identified by '1234';

drop user if exists 'usuartio_lectura_2'@'localhost';
create user if not exists 'usuartio_lectura_2'@'localhost' identified by 'pasword3';

drop user if exists 'usuartio_ecritura_1'@'localhost';
create user if not exists 'usuartio_escritura_1'@'localhost' identified by '1234';
      
drop user if exists 'usuartio_ecritura_2'@'localhost';
create user if not exists 'usuartio_escritura_2'@'localhost' identified by '1234';   

grant 'rol_lectura_escritura' to 'admin'@'localhost';
grant 'rol_lectura' to 'usuartio_lectura_1'@'localhost', 'usuartio_lectura_2'@'localhost';
grant 'rol_escritura' to 'usuartio_escritura_1'@'localhost', 'usuartio_escritura_2'@'localhost';

set default role 'rol_lectura_escritura' to 'admin'@'localhost';
set default role 'rol_lectura' to 'usuartio_lectura_1'@'localhost', 'usuartio_lectura_2'@'localhost';
set default role 'rol_escritura' to 'usuartio_escritura_1'@'localhost', 'usuartio_escritura_2'@'localhost';

show grants for 'admin'@'localhost';

revoke rol_lectura_escritura from 'admin'@'localhost';

drop role if exists rol_lectura_escritura;

select mysql.user.user
from mysql.user
where mysql.user.account_locked ='Y' and mysql.user.password_expired='Y' and mysql.user.authentication_string='';