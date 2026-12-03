
package com.sena.skyheart.exceptions;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.sena.skyheart.exceptions.CustomExceptions.ReglaNegocioException;
import com.sena.skyheart.exceptions.CustomExceptions.SolicitudInvalidaException;
import com.sena.skyheart.exceptions.CustomExceptions.ValidacionMultipleException;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Recurso no encontrado en la base de datos
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> manejarRecursoNoEncontrado(
            EntityNotFoundException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request);
    }

    // Argumento inválido
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> manejarArgumentoInvalido(
            IllegalArgumentException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request);
    }

    // Ruta inexistente
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiErrorResponse> manejarRutaNoEncontrada(
            NoResourceFoundException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.NOT_FOUND,
                "La ruta solicitada no existe",
                request);
    }

    // Controlador inexistente
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiErrorResponse> manejarControladorNoEncontrado(
            NoHandlerFoundException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.NOT_FOUND,
                "No existe un controlador para esta ruta",
                request);
    }

    // Recurso no encontrado (excepción personalizada)
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<ApiErrorResponse> manejarRecursoNoEncontrado(
            RecursoNoEncontradoException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request);
    }

    // Recurso duplicado
    @ExceptionHandler(RecursoDuplicadoException.class)
    public ResponseEntity<ApiErrorResponse> manejarRecursoDuplicado(
            RecursoDuplicadoException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request);
    }

    // Incumplimiento de una regla de negocio
    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<ApiErrorResponse> manejarReglaNegocio(
            ReglaNegocioException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.UNPROCESSABLE_CONTENT,
                ex.getMessage(),
                request);
    }

    // Solicitud inválida
    @ExceptionHandler(SolicitudInvalidaException.class)
    public ResponseEntity<ApiErrorResponse> manejarSolicitudInvalida(
            SolicitudInvalidaException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request);
    }

    // Errores de validación de los DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> manejarErroresValidacion(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String, String> errores = new LinkedHashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errores.put(error.getField(), error.getDefaultMessage());
        }

        return construirRespuesta(
                HttpStatus.BAD_REQUEST,
                "Error en los datos enviados",
                request,
                errores);
    }

    // Manejo de múltiples errores de validación personalizados
    @ExceptionHandler(ValidacionMultipleException.class)
    public ResponseEntity<ApiErrorResponse> manejarValidacionMultiple(
            ValidacionMultipleException ex,
            HttpServletRequest request) {

        return construirRespuesta(
                HttpStatus.UNPROCESSABLE_CONTENT,
                ex.getMessage(),
                request,
                ex.getErrores());
    }

    // Manejo de errores inesperados
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> manejarErrorGeneral(
            Exception ex,
            HttpServletRequest request) {

        ex.printStackTrace();

        return construirRespuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocurrió un error interno en el servidor",
                request);
    }

    // Construcción de respuesta de error normal
    private ResponseEntity<ApiErrorResponse> construirRespuesta(
            HttpStatus status,
            String mensaje,
            HttpServletRequest request) {

        ApiErrorResponse error = ApiErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(mensaje)
                .path(request.getRequestURI())
                .build();

        return ResponseEntity
                .status(status)
                .body(error);
    }

    // Construcción de respuesta con múltiples errores
    private ResponseEntity<ApiErrorResponse> construirRespuesta(
            HttpStatus status,
            String mensaje,
            HttpServletRequest request,
            Map<String, String> errores) {

        ApiErrorResponse error = ApiErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(mensaje)
                .path(request.getRequestURI())
                .errores(errores)
                .build();

        return ResponseEntity
                .status(status)
                .body(error);
    }
}
