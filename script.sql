CREATE DATABASE IF NOT EXISTS tienda_vinilos;

USE tienda_vinilos;

DROP TABLE IF EXISTS lineas_pedido;
DROP TABLE IF EXISTS pedidos;
DROP TABLE IF EXISTS vinilos;
DROP TABLE IF EXISTS categorias;
DROP TABLE IF EXISTS usuarios;

CREATE TABLE categorias (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    rol ENUM('CLIENTE', 'ADMIN') NOT NULL DEFAULT 'CLIENTE'
) ENGINE=InnoDB;

CREATE TABLE pedidos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(20) NOT NULL UNIQUE,
    fecha DATETIME NOT NULL,
    total DECIMAL(10, 2) NOT NULL CHECK (total >= 0),
    id_usuario INT NOT NULL,
    CONSTRAINT fk_pedido_usuario FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
) ENGINE=InnoDB;

CREATE TABLE vinilos (
    id INT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    artista VARCHAR(150) NOT NULL,
    descripcion TEXT,
    stock INT NOT NULL DEFAULT 0 CHECK (stock >= 0),
    precio DECIMAL(10, 2) NOT NULL CHECK (precio > 0),
    imagen VARCHAR(255),
    id_categoria INT NOT NULL,
    CONSTRAINT fk_vinilo_categoria FOREIGN KEY (id_categoria) REFERENCES categorias(id)
) ENGINE = InnoDB;

CREATE TABLE lineas_pedido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cantidad INT NOT NULL CHECK (cantidad > 0),
    precio_unitario DECIMAL(10, 2) NOT NULL CHECK (precio_unitario > 0),
    id_pedido INT NOT NULL,
    id_vinilo INT NOT NULL,
    CONSTRAINT fk_pedido_lineas FOREIGN KEY (id_pedido) REFERENCES pedidos(id) ON DELETE CASCADE,
    CONSTRAINT fk_vinilo_lineas FOREIGN KEY (id_vinilo) REFERENCES vinilos(id)
) ENGINE = InnoDB;

-- -----------------------------------------------------
-- --------------   DATOS DE PRUEBA   ------------------
-- -----------------------------------------------------

INSERT INTO categorias(nombre) VALUES
    ('Rock'), -- ID 1
    ('Pop'), -- ID 2
    ('R&B'), -- ID 3
    ('Jazz'), -- ID 4
    ('Rap'), -- ID 5
    ('Reggae'), -- ID 6
    ('Electrónica'), -- ID 7
    ('Urbano'); -- ID 8

INSERT INTO vinilos(id, nombre, artista, descripcion, stock, precio, imagen, id_categoria) VALUES
    (1, 'The Dark Side of the Moon', 'Pink Floyd', 'Edición remasterizada con la icónica portada del prisma y sonido envolvente.', 10, 36.99, 'dark_side_moon.jpeg', 1),
    (2, 'Abbey Road', 'The Beatles', 'Edición aniversario de uno de los discos más célebres y reeditados del rock.', 8, 33.99, 'abbey_road.jpeg', 1),
    (3, 'Back in Black', 'AC/DC', 'Clásico imprescindible del hard rock prensado en vinilo estándar de alta pegada.', 13, 23.99, 'back_in_black.png', 1),
    (4, 'Thriller', 'Michael Jackson', 'El álbum más vendido de la historia.', 20, 23.99, 'thriller.jpg', 2),
    (5, 'Lux', 'Rosalía', 'Edición doble en vinilo transparente con canciones exclusivas del formato físico.', 15, 41.90, 'lux.jpeg', 2),
    (6, 'Back to Black', 'Amy Winehouse', 'Obra maestra del soul contemporáneo que impulsó el resurgir del vinilo moderno.', 5, 33.99, 'back_to_black.jpg', 3),
    (7, 'Kind of Blue', 'Miles Davis', 'Referente absoluto del jazz, muy valorado por la calidez de su grabación analógica.', 15, 14.99, 'kind_of_blue.jpeg', 4),
    (8, 'Good Kid, M.A.A.D City', 'Kendrick Lamar', 'Doble LP considerado un pilar del hip-hop moderno en tiendas especializadas.', 34, 51.80, 'good_kid.jpg', 5),
    (9, 'Legend', 'Bob Marley & The Wailers', 'Recopilatorio esencial del reggae y uno de los vinilos más vendidos de forma constante.', 21, 31.99, 'legend.jpg', 6),
    (10, 'Random Access Memories', 'Daft Punk', 'Doble vinilo muy apreciado por audiófilos gracias a su cuidadosa masterización analógica.', 3, 31.99, 'ram.jpg', 7),
    (11, 'Debí tirar más fotos', 'Bad Bunny', 'Doble LP en vinilo de color blanco, fenómeno de ventas dentro de la música urbana.', 7, 40.99, 'dtmf.jpeg', 8),
    (12, 'The Life of a Showgirl', 'Taylor Swift', 'Edición coleccionista en vinilo de color naranja muy demandada por su diseño visual.', 10, 40.99, 'life_showgirl.jpg', 2),
    (13, 'Cuarto Azul', 'Aitana', 'Doble LP prensado en color azul Klein, uno de los mayores éxitos del pop nacional reciente.', 40, 28.99, 'cuarto_azul.jpg', 2),
    (14, 'Buenas Noches', 'Quevedo', 'Edición en doble vinilo del segundo álbum de estudio del artista canario.', 16, 32.99, 'buenas_noches.jpeg', 8),
    (15, 'El Madrileño', 'C. Tangana', 'Clásico contemporáneo de la música española que fusiona sonidos tradicionales y modernos.', 29, 25.99, 'madrilenio.jpeg', 2),
    (16, 'Hit Me Hard and Soft', 'Billie Eilish', 'Prensado en vinilo reciclado sostenible con patrones de color únicos.', 5, 40.99, 'hard_soft.jpg', 2),
    (17, 'Me Muevo con Dios', 'Cruz Cafuné', 'Doble LP muy cotizado dentro de la escena hip-hop y urbana nacional.', 25, 36.99, 'mmcd.jpeg', 5);

INSERT INTO usuarios(nombre, email, rol) VALUES
    ('Administrador', 'admin@ejemplo.com', 'ADMIN'), -- ID 1
    ('Cliente Ejemplo', 'cliente@ejemplo.com', 'CLIENTE'); -- ID 2

INSERT INTO pedidos(numero, fecha, total, id_usuario) VALUES
    ('PED-0001', '2026-12-02 11:52:00', 28.99, 2); -- ID 1

INSERT INTO lineas_pedido(cantidad, precio_unitario, id_pedido, id_vinilo) VALUES
    (1, 28.99, 1, 13); -- 1x Cuarto Azul Cliente Ejemplo