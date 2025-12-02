-- Crear esquema
DROP SCHEMA IF EXISTS proyectodb;
CREATE SCHEMA proyectodb DEFAULT CHARACTER SET utf8mb4;
USE proyectodb;

-- Tabla estados
CREATE TABLE estados (
  estado_id INT AUTO_INCREMENT PRIMARY KEY,
  estado_nombre VARCHAR(45) NOT NULL
);

-- Tabla proyectos
CREATE TABLE proyectos (
  proyecto_id INT AUTO_INCREMENT PRIMARY KEY,
  proyecto_nombre VARCHAR(150) NOT NULL,
  descripcion VARCHAR(150),
  fecha_inicio DATE,
  fecha_fin DATE,
  url_repositorio VARCHAR(150),
  url_demo VARCHAR(150),
  picture VARCHAR(150),
  estado_id INT,
  CONSTRAINT fk_proyecto_estado FOREIGN KEY (estado_id)
    REFERENCES estados(estado_id)
);

-- Tabla desarrolladores
CREATE TABLE desarrolladores (
  desarrollador_id INT AUTO_INCREMENT PRIMARY KEY,
  des_nombre VARCHAR(40) NOT NULL,
  des_apellido VARCHAR(60),
  des_email VARCHAR(90),
  linkedin_url VARCHAR(150),
  github_url VARCHAR(150),
  proyecto_id INT,
  CONSTRAINT fk_desarrollador_proyecto FOREIGN KEY (proyecto_id)
    REFERENCES proyectos(proyecto_id)
);

-- Tabla tecnologias
CREATE TABLE tecnologias (
  tecnologia_id INT AUTO_INCREMENT PRIMARY KEY,
  tecnologia_nombre VARCHAR(100) NOT NULL,
  proyecto_id INT,
  CONSTRAINT fk_tecnologia_proyecto FOREIGN KEY (proyecto_id)
    REFERENCES proyectos(proyecto_id)
);
