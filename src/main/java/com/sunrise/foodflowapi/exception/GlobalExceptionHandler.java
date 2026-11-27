package com.sunrise.foodflowapi.exception;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalExceptionHandler{

    @ExceptionHandler(ResourceNotFoundException.class)
    ProblemDetail handleResourceNotFound(ResourceNotFoundException exception){

        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getLocalizedMessage());

        String resourceName = exception.getResourceName();
        problemDetail.setType(URI.create("https://api.sunrise.com/docs/" + exception.getResourceName() + "NotFound"));
        problemDetail.setTitle(resourceName + "Not Found");

        return problemDetail;
    }

    @ExceptionHandler(NotFoundException.class)
    ProblemDetail handleNotFound (NotFoundException exception){

        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getLocalizedMessage());

        String message = exception.getMessage();
        problemDetail.setType(URI.create("https://api.sunrise.com/docs/" + exception.getLocalizedMessage()));
        problemDetail.setTitle(message + "Not found");
        return problemDetail;

    }

    // for handle the validation in request record (class)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail handleValidation(MethodArgumentNotValidException exception){

        Map<String, String> errors = new HashMap<>();

        exception.getFieldErrors().forEach(field -> errors.put(field.getField(), field.getDefaultMessage()));

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getLocalizedMessage());

        problemDetail.setType(URI.create("FoodFlow-api.com/docs/MethodArgumentNotValidException"));
        problemDetail.setTitle("Validation failed");
        problemDetail.setDetail("Validation failed for " + errors.size() + " field(s).");
        problemDetail.setProperty("errors", errors);

        return problemDetail;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleInvalidJson(HttpMessageNotReadableException exception){

        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        problemDetail.setType(URI.create("https://FoodFlow-api.com/docs/invalid-json"));
        problemDetail.setTitle("Invalid JSON");
        problemDetail.setDetail("The request body contain invalid JSON. Check you syntax.");

        return problemDetail;
    }

    @ExceptionHandler(DuplicationPaymentException.class)
    public ProblemDetail handleDuplicate (DuplicationPaymentException exception){

        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getLocalizedMessage());

        String message = exception.getMessage();
        problemDetail.setType(URI.create("https://api.sunrise.com/docs/"));
        problemDetail.setTitle(message + " Duplicate.");
        return problemDetail;

    }

    @ExceptionHandler(OrderCancellationException.class)
    public ProblemDetail handleOrderCancellation(OrderCancellationException exception){

        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage());

        problemDetail.setTitle("Order cancellation failed!");
        problemDetail.setProperty("errorCode", "ORDER CANNOT BE CANCELLED.");
        return problemDetail;
    }

}
