package com.learn.cleanarch.infrastructure.config;

import jakarta.ws.rs.core.Application;
import org.eclipse.microprofile.openapi.annotations.Components;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeIn;
import org.eclipse.microprofile.openapi.annotations.enums.SecuritySchemeType;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.security.SecurityScheme;
import org.eclipse.microprofile.openapi.annotations.servers.Server;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@OpenAPIDefinition(
    info = @Info(
        title = "Quarkus Clean Architecture API",
        version = "1.0.0",
        description = """
            ## Quarkus + Angular — Clean Architecture

            API REST construida con **Quarkus 3** siguiendo principios de Arquitectura Hexagonal
            (Ports & Adapters). Autenticación stateless con **JWT RSA** y control de acceso basado
            en roles (RBAC).

            ### Autenticación
            1. Obtén un token con `POST /api/auth/login`
            2. Haz clic en **Authorize** e ingresa `Bearer <tu-token>`
            3. Todos los endpoints protegidos aceptarán tu token automáticamente

            ### Roles
            | Rol   | Permisos |
            |-------|----------|
            | USER  | Leer productos y perfil propio |
            | ADMIN | CRUD de productos, gestión completa de usuarios |

            ### Credenciales de prueba
            | Usuario | Contraseña | Rol   |
            |---------|-----------|-------|
            | admin   | admin123  | ADMIN |
            | user1   | user123   | USER  |
            """,
        contact = @Contact(
            name  = "Quarkus Clean Arch",
            url   = "http://localhost:4200"
        )
    ),
    servers = {
        @Server(url = "http://localhost:8080", description = "Local / Docker Compose")
    },
    security = {
        @SecurityRequirement(name = "bearerAuth")
    },
    components = @Components(
        securitySchemes = {
            @SecurityScheme(
                securitySchemeName = "bearerAuth",
                type               = SecuritySchemeType.HTTP,
                scheme             = "bearer",
                bearerFormat       = "JWT",
                description        = "Token JWT obtenido de POST /api/auth/login. Formato: Bearer <token>"
            )
        }
    ),
    tags = {
        @Tag(name = "Authentication", description = "Registro y login de usuarios"),
        @Tag(name = "Products",       description = "CRUD de productos — requiere autenticación"),
        @Tag(name = "Users",          description = "Gestión de usuarios — mayoría requiere rol ADMIN")
    }
)
public class OpenApiConfig extends Application {}
