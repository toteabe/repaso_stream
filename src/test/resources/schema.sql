CREATE TABLE IF NOT EXISTS cliente (
                         id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR(100) NOT NULL,
                         apellido1 VARCHAR(100) NOT NULL,
                         apellido2 VARCHAR(100),
                         ciudad VARCHAR(100),
                         categoria INT UNSIGNED
);

CREATE TABLE IF NOT EXISTS comercial (
                           id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                           nombre VARCHAR(100) NOT NULL,
                           apellido1 VARCHAR(100) NOT NULL,
                           apellido2 VARCHAR(100),
                           comision FLOAT
);

CREATE TABLE IF NOT EXISTS pedido (
                        id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                        total DOUBLE NOT NULL,
                        fecha DATE,
                        cliente INT UNSIGNED,
                        comercial INT UNSIGNED,
                        FOREIGN KEY (cliente) REFERENCES cliente(id),
                          FOREIGN KEY (comercial) REFERENCES comercial(id)
);

SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE cliente;
TRUNCATE comercial;
TRUNCATE pedido;
SET FOREIGN_KEY_CHECKS = 1;
