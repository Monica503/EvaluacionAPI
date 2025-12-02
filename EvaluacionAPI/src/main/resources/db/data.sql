USE proyectodb;
-- Insertar estados
INSERT INTO estados (estado_id, estado_nombre) VALUES
 (1, 'En desarrollo'),
 (2, 'Finalizado'),
 (3, 'Pendiente');

-- Insertar proyectos
INSERT INTO proyectos (proyecto_id, proyecto_nombre, descripcion, fecha_inicio, fecha_fin, url_repositorio, url_demo, picture, estado_id)
VALUES
(1, 'Sistema de Gestión Escolar', 'Aplicación para gestionar alumnos y profesores', '2025-01-01', '2025-06-30', 'https://github.com/ejemplo/escuela', 'https://demo.com/escuela', 'https://img.com/escuela.png', 1),
(2, 'E-commerce de Ropa', 'Tienda online de ropa con carrito de compras', '2025-02-15', '2025-08-15', 'https://github.com/ejemplo/tienda', 'https://demo.com/tienda', 'https://img.com/tienda.png', 2);

-- Insertar desarrolladores
INSERT INTO desarrolladores (desarrollador_id, des_nombre, des_apellido, des_email, linkedin_url, github_url, proyecto_id) VALUES
(1, 'Ana', 'López', 'ana@correo.com', 'https://linkedin.com/in/ana', 'https://github.com/ana', 1),
(2, 'Carlos', 'Pérez', 'carlos@correo.com', 'https://linkedin.com/in/carlos', 'https://github.com/carlos', 1),
(3, 'María', 'Gómez', 'maria@correo.com', 'https://linkedin.com/in/maria', 'https://github.com/maria', 2);

-- Insertar tecnologías
INSERT INTO tecnologias (tecnologia_id, tecnologia_nombre, proyecto_id) VALUES
(1, 'Spring Boot', 1),
(2, 'MySQL', 1),
(3, 'React', 2),
(4, 'PostgreSQL', 2);