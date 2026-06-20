package com.learn.cleanarch.presentation.resource;

import com.learn.cleanarch.application.dto.request.LoginRequest;
import com.learn.cleanarch.application.dto.request.RegisterRequest;
import com.learn.cleanarch.application.dto.response.AuthResponse;
import com.learn.cleanarch.application.usecase.auth.LoginUseCase;
import com.learn.cleanarch.application.usecase.auth.RegisterUseCase;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/api/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Authentication", description = "Register and login endpoints")
public class AuthResource {

    @Inject
    LoginUseCase loginUseCase;

    @Inject
    RegisterUseCase registerUseCase;

    @POST
    @Path("/register")
    @Operation(summary = "Register a new user")
    public Response register(@Valid RegisterRequest request) {
        AuthResponse response = registerUseCase.execute(request);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @POST
    @Path("/login")
    @Operation(summary = "Login and get JWT token")
    public Response login(@Valid LoginRequest request) {
        AuthResponse response = loginUseCase.execute(request);
        return Response.ok(response).build();
    }
}
