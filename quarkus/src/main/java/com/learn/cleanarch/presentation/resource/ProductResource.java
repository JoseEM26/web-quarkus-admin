package com.learn.cleanarch.presentation.resource;

import com.learn.cleanarch.application.dto.request.CreateProductRequest;
import com.learn.cleanarch.application.dto.request.UpdateProductRequest;
import com.learn.cleanarch.application.dto.response.ErrorResponse;
import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.application.dto.response.ProductStatsResponse;
import com.learn.cleanarch.application.usecase.product.*;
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

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Products", description = "CRUD de productos — requiere autenticación")
public class ProductResource {

    @Inject CreateProductUseCase   createProductUseCase;
    @Inject GetProductsUseCase     getProductsUseCase;
    @Inject GetProductByIdUseCase  getProductByIdUseCase;
    @Inject UpdateProductUseCase   updateProductUseCase;
    @Inject DeleteProductUseCase   deleteProductUseCase;
    @Inject GetProductStatsUseCase getProductStatsUseCase;
    @Inject SearchProductsUseCase  searchProductsUseCase;
    @Inject SecurityIdentity       securityIdentity;

    @GET
    @RolesAllowed({"USER", "ADMIN"})
    @Operation(summary = "Listar todos los productos",
               description = "Devuelve la lista completa de productos. Accesible por USER y ADMIN.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Lista de productos",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public List<ProductResponse> getAll() {
        return getProductsUseCase.execute();
    }

    @GET
    @Path("/stats")
    @RolesAllowed({"USER", "ADMIN"})
    @Operation(summary = "Estadísticas de productos",
               description = "Devuelve totales, conteo en stock / agotados, valor total e precio promedio.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Estadísticas calculadas",
            content = @Content(schema = @Schema(implementation = ProductStatsResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado")
    })
    public ProductStatsResponse getStats() {
        return getProductStatsUseCase.execute();
    }

    @GET
    @Path("/search")
    @RolesAllowed({"USER", "ADMIN"})
    @Operation(summary = "Buscar productos",
               description = "Búsqueda case-insensitive en nombre y descripción. Sin `q` devuelve todos.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Resultados de búsqueda",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado")
    })
    public List<ProductResponse> search(
        @Parameter(description = "Término de búsqueda (nombre o descripción)", example = "laptop")
        @QueryParam("q") String query
    ) {
        if (query == null || query.isBlank()) return getProductsUseCase.execute();
        return searchProductsUseCase.execute(query);
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"USER", "ADMIN"})
    @Operation(summary = "Obtener producto por ID")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Producto encontrado",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "404", description = "Producto no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ProductResponse getById(
        @Parameter(description = "ID del producto", required = true, example = "1")
        @PathParam("id") Long id
    ) {
        return getProductByIdUseCase.execute(id);
    }

    @POST
    @RolesAllowed({"ADMIN"})
    @Operation(summary = "Crear producto", description = "Solo ADMIN. El campo `createdBy` se toma del token JWT.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "201", description = "Producto creado",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @APIResponse(responseCode = "400", description = "Datos inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN")
    })
    public Response create(@Valid CreateProductRequest request) {
        String currentUser = securityIdentity.getPrincipal().getName();
        ProductResponse response = createProductUseCase.execute(request, currentUser);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({"ADMIN"})
    @Operation(summary = "Actualizar producto", description = "Solo ADMIN. Reemplaza todos los campos del producto.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "200", description = "Producto actualizado",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @APIResponse(responseCode = "400", description = "Datos inválidos"),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN"),
        @APIResponse(responseCode = "404", description = "Producto no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ProductResponse update(
        @Parameter(description = "ID del producto", required = true)
        @PathParam("id") Long id,
        @Valid UpdateProductRequest request
    ) {
        return updateProductUseCase.execute(id, request);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed({"ADMIN"})
    @Operation(summary = "Eliminar producto", description = "Solo ADMIN. Elimina permanentemente el producto.")
    @SecurityRequirement(name = "bearerAuth")
    @APIResponses({
        @APIResponse(responseCode = "204", description = "Producto eliminado"),
        @APIResponse(responseCode = "401", description = "Token inválido o expirado"),
        @APIResponse(responseCode = "403", description = "Se requiere rol ADMIN"),
        @APIResponse(responseCode = "404", description = "Producto no encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public Response delete(
        @Parameter(description = "ID del producto", required = true)
        @PathParam("id") Long id
    ) {
        deleteProductUseCase.execute(id);
        return Response.noContent().build();
    }
}
