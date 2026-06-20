# Quarkus + Angular — Clean Architecture

> REST API construida con **Quarkus 3** bajo arquitectura hexagonal (Ports & Adapters).
> Frontend en **Angular 17** con Angular Material. Autenticación **JWT RSA** con RBAC.
> Todo orquestado con **Docker Compose**.

---

## Levantar el stack

```bash
# 1. Verificar puertos
.\check-ports.ps1

# 2. Levantar todo (~30 s la primera vez)
docker compose up --build -d
```

---

## Servicios

| Servicio       | URL                                          |
|----------------|----------------------------------------------|
| Frontend       | http://localhost:4200                        |
| API REST       | http://localhost:8080/api                    |
| **Swagger UI** | **http://localhost:8080/swagger-ui**         |
| PostgreSQL     | `localhost:5433` — db: `cleanarch_db`        |

---

## API — 15 endpoints

### Auth — `/api/auth` (público)

| Método | Endpoint            | Descripción                          |
|--------|---------------------|--------------------------------------|
| POST   | `/api/auth/register` | Registrar usuario (rol USER)        |
| POST   | `/api/auth/login`    | Login → JWT válido 24 horas         |

### Products — `/api/products` (requiere JWT)

| Método | Endpoint                   | Acceso      | Descripción                        |
|--------|----------------------------|-------------|-------------------------------------|
| GET    | `/api/products`            | USER · ADMIN | Listar todos los productos         |
| GET    | `/api/products/stats`      | USER · ADMIN | Estadísticas: total, stock, valor  |
| GET    | `/api/products/search?q=`  | USER · ADMIN | Búsqueda por nombre / descripción  |
| GET    | `/api/products/{id}`       | USER · ADMIN | Obtener producto por ID            |
| POST   | `/api/products`            | ADMIN        | Crear producto                     |
| PUT    | `/api/products/{id}`       | ADMIN        | Actualizar producto                |
| DELETE | `/api/products/{id}`       | ADMIN        | Eliminar producto                  |

### Users — `/api/users` (requiere JWT)

| Método | Endpoint                   | Acceso       | Descripción                        |
|--------|----------------------------|--------------|------------------------------------|
| GET    | `/api/users`               | ADMIN        | Listar todos los usuarios          |
| GET    | `/api/users/me`            | USER · ADMIN | Perfil del usuario autenticado     |
| GET    | `/api/users/{id}`          | ADMIN        | Obtener usuario por ID             |
| PUT    | `/api/users/{id}/role`     | ADMIN        | Cambiar rol: USER ↔ ADMIN          |
| PUT    | `/api/users/{id}/status`   | ADMIN        | Activar / desactivar cuenta        |
| DELETE | `/api/users/{id}`          | ADMIN        | Eliminar usuario                   |

---

## Usuarios de prueba

| Usuario | Contraseña | Rol   | Email               |
|---------|------------|-------|---------------------|
| `admin` | `admin123` | ADMIN | admin@example.com   |
| `user1` | `user123`  | USER  | user1@example.com   |

Creados automáticamente al iniciar por `DevDataSeeder.java`.  
Login devuelve un JWT Bearer — úsalo en Swagger con el botón **Authorize**.

---

## Base de datos

| Campo      | Valor           |
|------------|-----------------|
| Host       | `localhost:5433` |
| Database   | `cleanarch_db`  |
| Usuario    | `postgres`      |
| Contraseña | `postgres`      |

---

## Arquitectura — Hexagonal (Ports & Adapters)

```
┌────────────────────────────────────────────────────────┐
│  PRESENTATION  AuthResource · ProductResource · UserResource │
├────────────────────────────────────────────────────────┤
│  APPLICATION   Use Cases · DTOs · Mappers · Ports      │
├────────────────────────────────────────────────────────┤
│  DOMAIN        User · Product · Role · Repository ifaces│
├────────────────────────────────────────────────────────┤
│  INFRASTRUCTURE  JPA/Panache · JwtAdapter · BCrypt · DB │
└────────────────────────────────────────────────────────┘
```

---

## Stack tecnológico

| Capa          | Tecnología                                              |
|---------------|---------------------------------------------------------|
| Backend       | Quarkus 3.8.6 · Java 21 · RESTEasy Reactive             |
| Arquitectura  | Hexagonal (Ports & Adapters) · Use Case pattern         |
| Auth          | MicroProfile JWT · SmallRye JWT RSA · BCrypt            |
| ORM           | Hibernate ORM Panache · JPA                             |
| Docs          | SmallRye OpenAPI · Swagger UI · `@OpenAPIDefinition`    |
| Frontend      | Angular 17.3 · Standalone Components · Signals · RxJS  |
| UI            | Angular Material 17 · CDK · Responsive layout          |
| Base de datos | PostgreSQL 16                                           |
| Infra         | Docker Compose · Multi-stage build · Healthchecks       |

---

## Comandos útiles

```bash
# Levantar (con rebuild de imágenes)
docker compose up --build -d

# Logs del API en tiempo real
docker compose logs -f api

# Parar (datos persisten en el volumen)
docker compose down

# Parar Y borrar datos
docker compose down -v

# Verificar puertos antes de arrancar
.\check-ports.ps1
```
