package com.learn.cleanarch.presentation.resource;

import com.learn.cleanarch.application.dto.request.LoginRequest;
import com.learn.cleanarch.application.dto.request.RegisterRequest;
import com.learn.cleanarch.application.dto.response.AuthResponse;
import com.learn.cleanarch.application.dto.response.ErrorResponse;
import com.learn.cleanarch.application.usecase.auth.LoginUseCase;
import com.learn.cleanarch.application.usecase.auth.RegisterUseCase;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/api/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Authentication", description = "Registro y login de usuarios")
public class AuthResource {

    @Inject LoginUseCase    loginUseCase;
    @Inject RegisterUseCase registerUseCase;

    @POST
    @Path("/register")
    @Operation(
        summary     = "Registrar nuevo usuario",
        description = "Crea una cuenta con rol USER por defecto y devuelve un JWT listo para usar."
    )
    @APIResponses({
        @APIResponse(responseCode = "201", description = "Usuario creado — devuelve JWT",
            content = @Content(schema = @Schema(implementation = AuthResponse.class))),
        @APIResponse(responseCode = "400", description = "Datos de entrada inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @APIResponse(responseCode = "409", description = "El usuario o email ya existe",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @RequestBody(description = "Datos de registro", required = true,
        content = @Content(schema = @Schema(implementation = RegisterRequest.class)))
    public Response register(@Valid RegisterRequest request) {
        AuthResponse response = registerUseCase.execute(request);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @POST
    @Path("/login")
    @Operation(
        summary     = "Iniciar sesión",
        description = "Autentica con username y password. Devuelve un JWT válido por **24 horas**. " +
                      "Usa este token en el botón **Authorize** arriba."
    )
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Login exitoso — devuelve JWT",
            content = @Content(schema = @Schema(implementation = AuthResponse.class))),
        @APIResponse(responseCode = "400", description = "Datos de entrada inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @APIResponse(responseCode = "401", description = "Credenciales incorrectas",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @RequestBody(description = "Credenciales de acceso", required = true,
        content = @Content(schema = @Schema(implementation = LoginRequest.class)))
    public Response login(@Valid LoginRequest request) {
        AuthResponse response = loginUseCase.execute(request);
        return Response.ok(response).build();
    }
}
