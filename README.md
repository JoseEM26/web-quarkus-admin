# Quarkus + Angular — Clean Architecture

> REST API con Quarkus 3, frontend Angular 17, PostgreSQL 16 y Docker Compose.
> Arquitectura hexagonal · JWT (RSA) · BCrypt · Swagger UI

---

## Levantar el stack

```bash
docker compose up --build -d
```

Espera a que los tres contenedores estén `Healthy` (unos 15 s en el primer build).

---

## Servicios

| Servicio       | URL                                    |
|----------------|----------------------------------------|
| Frontend       | http://localhost:4200                  |
| API REST       | http://localhost:8080/api              |
| Swagger UI     | http://localhost:8080/swagger-ui       |
| PostgreSQL     | `localhost:5433` — db: `cleanarch_db`  |

---

## Usuarios

Creados automáticamente al iniciar por `DevDataSeeder.java`.

| Usuario | Contraseña | Rol   | Email               |
|---------|------------|-------|---------------------|
| `admin` | `admin123` | ADMIN | admin@example.com   |
| `user1` | `user123`  | USER  | user1@example.com   |

Login: `POST /api/auth/login` → devuelve JWT válido por **24 h**.

---

## Base de datos

| Campo      | Valor           |
|------------|-----------------|
| Host       | `localhost:5433` |
| Database   | `cleanarch_db`  |
| Usuario    | `postgres`      |
| Contraseña | `postgres`      |

---

## Comandos útiles

```bash
# Levantar stack (primera vez o tras cambios)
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

---

## Stack técnico

| Capa          | Tecnología                                      |
|---------------|-------------------------------------------------|
| Backend       | Quarkus 3 · Java 21 · REST · Hibernate Panache  |
| Arquitectura  | Hexagonal (ports & adapters)                    |
| Autenticación | JWT RSA · BCrypt · Quarkus Security             |
| Frontend      | Angular 17 · TypeScript · RxJS                  |
| Base de datos | PostgreSQL 16                                   |
| Infra         | Docker Compose · multi-stage build              |
