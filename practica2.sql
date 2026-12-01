

-- 1. Crea una base de datos llamada wordpress para la aplicación web WordPress.
CREATE DATABASE IF NOT EXISTS wordpress;

-- 2. Crea un usuario llamado wp_local_user que tenga todos los privilegios sobre la base de datos wordpress. Tenga en cuenta que el usuario wp_local_user sólo podrá conectarse desde la máquina local.
CREATE USER IF NOT EXISTS 'wp_local_user'@'localhost' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON wordpress.* TO 'wp_local_user'@'localhost';

-- 3. Crea un usuario llamado wp_remote_user que tenga todos los privilegios sobre la base de datos wordpress y que pueda conectarse desde cualquier máquina.
CREATE USER IF NOT EXISTS 'wp_remote_user'@'%' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON wordpress.* TO 'wp_remote_user'@'%';

-- 4. Crea un usuario llamado wp_read_user que sólo tenga permisos de lectura sobre la base de datos wordpress y que pueda conectarse desde cualquier máquina.
CREATE USER IF NOT EXISTS 'wp_read_user'@'%' IDENTIFIED BY '1234';
GRANT SELECT ON wordpress.* TO 'wp_read_user'@'%';

-- 5.Vuelva a crear un usuario llamado wp_read_user que tenga todos los privilegios sobre la base de datos wordpress y que sí pueda conectarse desde cualquier máquina. Utilice una contraseña diferente a la que utilizó para el usuario anterior.
DROP USER IF EXISTS 'wp_read_user'@'%';
CREATE USER 'wp_read_user'@'%' IDENTIFIED BY '4321';
GRANT ALL PRIVILEGES ON wordpress.* TO 'wp_read_user'@'%';

-- 6.Quítele los privilegios de CREATE, DROP, INSERT, DELETE y UPDATE al usuario wp_read_user que puede conectarse desde cualquier máquina sobre a base de datos wordpress.
REVOKE CREATE, DROP, INSERT, DELETE, UPDATE ON wordpress.* FROM 'wp_read_user'@'%';

-- 7.Muestre un listado de todos lo usuarios que ha creado en MySQL.
SELECT user, host FROM mysql.user;

-- 8.Muestre los permisos que tiene el usuario wp_read_user que puede conectarse desde cualquier máquina.
SHOW GRANTS FOR 'wp_read_user'@'%';

-- 9. Elimine el usuario wp_read_user que puede conectarse desde cualquier máquina.
DROP USER IF EXISTS 'wp_read_user'@'%';






-- 1.Crea 3 roles. El primero de ellos tendrá todos los privilegios. El segundo, el privilegio select y el tercero los privilegios INSERT, UPDATE y DELETE. Todos estos privilegios afectarán a todas las bases de datos del servidor.
CREATE ROLE IF NOT EXISTS 'rol_lectura_escritura', 'rol_lectura', 'rol_escritura';

GRANT ALL PRIVILEGES ON *.* TO 'rol_lectura_escritura';
GRANT SELECT ON *.* TO 'rol_lectura';
GRANT INSERT, UPDATE, DELETE ON *.* TO 'rol_escritura';

-- 2. Crea un usuario llamado administrador, al que se le asignará el primer rol.
DROP USER IF EXISTS 'administrador'@'localhost';
CREATE USER IF NOT EXISTS 'administrador'@'localhost' IDENTIFIED BY '1234';
GRANT 'rol_lectura_escritura' TO 'administrador'@'localhost';

-- 3. Crea dos cuentas de usuario, lector1 y lector2, a las que se les asignará el segundo rol.
DROP USER IF EXISTS 'lector1'@'localhost';
CREATE USER 'lector1'@'localhost' IDENTIFIED BY '1234';
DROP USER IF EXISTS 'lector2'@'localhost';
CREATE USER IF NOT EXISTS 'lector2'@'localhost' IDENTIFIED BY '1234';
GRANT 'rol_lectura' TO 'lector1'@'localhost', 'lector2'@'localhost';

-- 4. Crea dos cuentas de usuario, modificador1 y modificador2, a las que se les asignará el tercer rol.
DROP USER IF EXISTS 'modificador1'@'localhost';
CREATE USER 'modificador1'@'localhost' IDENTIFIED BY '1234';
DROP USER IF EXISTS 'modificador2'@'localhost';
CREATE USER 'modificador2'@'localhost' IDENTIFIED BY '1234';
GRANT 'rol_escritura' TO 'modificador1'@'localhost', 'modificador2'@'localhost';

-- 5. Establece para cada cuenta de usuario los roles predeterminados para que puedan acceder al servidor.
SET DEFAULT ROLE 'rol_lectura_escritura' TO 'administrador'@'localhost';
SET DEFAULT ROLE 'rol_lectura' TO 'lector1'@'localhost', 'lector2'@'localhost';
SET DEFAULT ROLE 'rol_escritura' TO 'modificador1'@'localhost', 'modificador2'@'localhost';

-- 7 Revoca el privilegio DELETE del tercer rol. Inicia sesión con el usuario modificador2 y ejecuta una sentencia delete. ¿Qué sucede? 
REVOKE DELETE ON *.* FROM 'rol_escritura';

-- 8 Elimina todos los roles que has creado. Inicia sesión con el usuario administrador y ejecuta una sentencia select. ¿Qué sucede?
DROP ROLE IF EXISTS 'rol_lectura_escritura','rol_lectura','rol_escritura';


SELECT user, host FROM mysql.user;

