# EvaluacionAPI

Esta API permite gestionar proyectos, desarrolladores, tecnologías y estados. Está construida con Spring Boot y se conecta a una base de datos MySQL. Los endpoints permiten realizar operaciones CRUD y búsquedas por nombre.

## Requisitos
- Java 17
- Maven
- MySQL

## Pasos para ejecutar
1. Clonar el repositorio.
2. Crear la base de datos `proyectodb` en MySQL.
3. Ejecutar los scripts `db.sql` y `data.sql` para crear y poblar las tablas.
4. Configurar `application.yml` con tus credenciales de MySQL.
5. Ejecutar: mvn spring-boot:run

## Endpoints principales

### Proyectos
- `GET /api/v1/proyectos` → Lista todos los proyectos
- `GET /api/v1/proyectos/{id}` → Obtiene un proyecto por ID
- `POST /api/v1/proyectos` → Crea un nuevo proyecto
- `PUT /api/v1/proyectos/{id}` → Actualiza un proyecto
- `DELETE /api/v1/proyectos/{id}` → Elimina un proyecto
- `GET /api/v1/proyectos/search/{word}` → Busca proyectos por palabra clave

### Estados
- `GET /api/v1/estados` → Lista todos los estados

## Estructura del código
- `Controller` → Controladores REST
- `Service` → Lógica de negocio
- `Repository` → Acceso a datos
- `Model` → Entidades JPA
- `DTO` → Objetos de transferencia
- `Converter` → Mapeo entre entidades y DTOs

