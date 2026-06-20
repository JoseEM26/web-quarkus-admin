package com.learn.cleanarch.infrastructure.exception;

import com.learn.cleanarch.application.dto.response.ErrorResponse;
import com.learn.cleanarch.domain.exception.DomainException;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

    private static final Logger LOG = Logger.getLogger(GlobalExceptionMapper.class);

    @Override
    public Response toResponse(Exception exception) {
        // Let framework-level JAX-RS exceptions (401, 403 from @RolesAllowed) pass through unchanged
        if (exception instanceof WebApplicationException wae) {
            return wae.getResponse();
        }

        if (exception instanceof DomainException domain) {
            return Response.status(domain.getStatusCode())
                .entity(ErrorResponse.of(domain.getStatusCode(), getErrorName(domain.getStatusCode()), domain.getMessage()))
                .build();
        }

        if (exception instanceof ConstraintViolationException cve) {
            List<String> violations = cve.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.toList());
            return Response.status(400)
                .entity(ErrorResponse.of(400, "Validation Error", "Request validation failed", violations))
                .build();
        }

        LOG.errorf(exception, "Unexpected error: %s", exception.getMessage());
        return Response.status(500)
            .entity(ErrorResponse.of(500, "Internal Server Error", "An unexpected error occurred"))
            .build();
    }

    private String getErrorName(int status) {
        return switch (status) {
            case 400 -> "Bad Request";
            case 401 -> "Unauthorized";
            case 403 -> "Forbidden";
            case 404 -> "Not Found";
            case 409 -> "Conflict";
            default -> "Error";
        };
    }
}
