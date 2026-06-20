package com.learn.cleanarch.presentation.resource;

import com.learn.cleanarch.application.dto.request.CreateProductRequest;
import com.learn.cleanarch.application.dto.request.UpdateProductRequest;
import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.application.usecase.product.*;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Products", description = "Product management endpoints")
public class ProductResource {

    @Inject
    CreateProductUseCase createProductUseCase;

    @Inject
    GetProductsUseCase getProductsUseCase;

    @Inject
    GetProductByIdUseCase getProductByIdUseCase;

    @Inject
    UpdateProductUseCase updateProductUseCase;

    @Inject
    DeleteProductUseCase deleteProductUseCase;

    // SecurityIdentity works with both real JWT tokens AND @TestSecurity mocks
    @Inject
    SecurityIdentity securityIdentity;

    @GET
    @RolesAllowed({"USER", "ADMIN"})
    @Operation(summary = "Get all products")
    @SecurityRequirement(name = "bearerAuth")
    public List<ProductResponse> getAll() {
        return getProductsUseCase.execute();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"USER", "ADMIN"})
    @Operation(summary = "Get product by ID")
    @SecurityRequirement(name = "bearerAuth")
    public ProductResponse getById(@PathParam("id") Long id) {
        return getProductByIdUseCase.execute(id);
    }

    @POST
    @RolesAllowed({"ADMIN"})
    @Operation(summary = "Create a new product (ADMIN only)")
    @SecurityRequirement(name = "bearerAuth")
    public Response create(@Valid CreateProductRequest request) {
        String currentUser = securityIdentity.getPrincipal().getName();
        ProductResponse response = createProductUseCase.execute(request, currentUser);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({"ADMIN"})
    @Operation(summary = "Update a product (ADMIN only)")
    @SecurityRequirement(name = "bearerAuth")
    public ProductResponse update(@PathParam("id") Long id, @Valid UpdateProductRequest request) {
        return updateProductUseCase.execute(id, request);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed({"ADMIN"})
    @Operation(summary = "Delete a product (ADMIN only)")
    @SecurityRequirement(name = "bearerAuth")
    public Response delete(@PathParam("id") Long id) {
        deleteProductUseCase.execute(id);
        return Response.noContent().build();
    }
}
