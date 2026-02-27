En esta práctica se ha ampliado un proyecto existente de Spring Boot (API REST) incorporando la capa de persistencia con Spring Data JPA.

Se ha estructurado la aplicación en tres capas principales:

Entities: Modelado de las tablas mediante anotaciones JPA.

Repositories: Acceso a datos usando CrudRepository y consultas derivadas.

Service: Lógica de negocio entre los controladores y la base de datos.

Se han implementado relaciones entre entidades, control de errores HTTP y persistencia con H2 en memoria, siguiendo una arquitectura en capas:

Controller → Service → Repository → Base de Datos

El objetivo ha sido aplicar correctamente el patrón de separación de responsabilidades y comprender el funcionamiento de Spring Data JPA en una API REST.
