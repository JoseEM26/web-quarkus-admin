package com.learn.cleanarch.presentation.resource;

import com.learn.cleanarch.application.dto.request.ChangeUserRoleRequest;
import com.learn.cleanarch.application.dto.request.ChangeUserStatusRequest;
import com.learn.cleanarch.application.dto.response.ErrorResponse;
import com.learn.cleanarch.application.dto.response.UserResponse;
import com.learn.cleanarch.application.usecase.user.*;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Users", description = "Gestión de usuarios — mayoría requiere rol ADMIN")
public class UserResource {

    @Inject GetAllUsersUseCase    getAllUsersUseCase;
    @Inject GetUserByIdUseCase    getUserByIdUseCase;
    @Inject GetCurrentUserUseCase getCurrentUserUseCase;
    @Inject ChangeUserRoleUseCase changeUserRoleUseCase;
    @Inject ToggleUserStatusUseCase toggleUserStatusUseCase;
    @Inject DeleteUserUseCase     deleteUserUseCase;
    @Inject SecurityIdentity      securityIdentity;

    @GET
    @RolesAllowed("ADMIN")
    @Operation(summary = "Listar todos los usuarios", description = "Solo ADMIN. Devuelve la lista completa de usuarios registrados.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Lista de usuarios",
            content = @Content(schema = @Schema(implementation = UserResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN")
    })
    public List<UserResponse> getAll() {
        return getAllUsersUseCase.execute();
    }

    @GET
    @Path("/me")
    @RolesAllowed({"USER", "ADMIN"})
    @Operation(summary = "Perfil propio", description = "Devuelve la información del usuario autenticado actualmente.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Perfil del usuario actual",
            content = @Content(schema = @Schema(implementation = UserResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado")
    })
    public UserResponse getMe() {
        String username = securityIdentity.getPrincipal().getName();
        return getCurrentUserUseCase.execute(username);
    }

    @GET
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    @Operation(summary = "Obtener usuario por ID", description = "Solo ADMIN.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Usuario encontrado",
            content = @Content(schema = @Schema(implementation = UserResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN"),
        @APIResponse(responseCode = "404", description = "Usuario no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public UserResponse getById(
        @Parameter(description = "ID del usuario", required = true, example = "1")
        @PathParam("id") Long id
    ) {
        return getUserByIdUseCase.execute(id);
    }

    @PUT
    @Path("/{id}/role")
    @RolesAllowed("ADMIN")
    @Operation(summary = "Cambiar rol de usuario", description = "Solo ADMIN. Cambia el rol entre USER y ADMIN.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Rol actualizado",
            content = @Content(schema = @Schema(implementation = UserResponse.class))),
        @APIResponse(responseCode = "400", description = "Rol inválido"),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN"),
        @APIResponse(responseCode = "404", description = "Usuario no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public UserResponse changeRole(
        @Parameter(description = "ID del usuario", required = true) @PathParam("id") Long id,
        @Valid ChangeUserRoleRequest request
    ) {
        return changeUserRoleUseCase.execute(id, request);
    }

    @PUT
    @Path("/{id}/status")
    @RolesAllowed("ADMIN")
    @Operation(summary = "Activar / desactivar usuario", description = "Solo ADMIN. Cambia el estado activo del usuario.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Estado actualizado",
            content = @Content(schema = @Schema(implementation = UserResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN"),
        @APIResponse(responseCode = "404", description = "Usuario no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public UserResponse toggleStatus(
        @Parameter(description = "ID del usuario", required = true) @PathParam("id") Long id,
        @Valid ChangeUserStatusRequest request
    ) {
        return toggleUserStatusUseCase.execute(id, request);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    @Operation(summary = "Eliminar usuario", description = "Solo ADMIN. Elimina permanentemente al usuario.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "204", description = "Usuario eliminado"),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN"),
        @APIResponse(responseCode = "404", description = "Usuario no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public Response delete(
        @Parameter(description = "ID del usuario", required = true) @PathParam("id") Long id
    ) {
        deleteUserUseCase.execute(id);
        return Response.noContent().build();
    }
}
