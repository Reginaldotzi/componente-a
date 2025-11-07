# Componente A - Gestion de Clientes y Pedidos

Sistema de gestion de clientes y pedidos usando Spring Boot 3 y MariaDB.

## Tecnologias

- Java 17
- Spring Boot 3.2.1
- Spring Data JPA
- MariaDB
- Maven
- Swagger/OpenAPI 3

## Base de Datos

MariaDB - Puerto 3306
Base de datos: `logistica_clientes`

## Puerto

El servidor corre en: `http://localhost:8081`

## Documentacion API

Una vez iniciada la aplicacion, la documentacion Swagger esta disponible en:

- Swagger UI: http://localhost:8081/swagger-ui.html
- OpenAPI JSON: http://localhost:8081/api-docs

## Endpoints Principales

### Clientes
- POST `/api/clientes` - Crear cliente
- GET `/api/clientes` - Listar todos los clientes
- GET `/api/clientes/{id}` - Obtener cliente por ID
- PUT `/api/clientes/{id}` - Actualizar cliente
- DELETE `/api/clientes/{id}` - Eliminar cliente

### Pedidos
- POST `/api/pedidos` - Crear pedido
- GET `/api/pedidos` - Listar todos los pedidos
- GET `/api/pedidos/{id}` - Obtener pedido por ID
- PATCH `/api/pedidos/{id}/estado` - Actualizar estado
- DELETE `/api/pedidos/{id}` - Eliminar pedido

## Ejecutar el proyecto

```bash
mvn spring-boot:run
```