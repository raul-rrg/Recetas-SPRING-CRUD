package com.raul.recetas.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecetaNotFoundException.class)
    public ResponseEntity<String> handleNotFound(RecetaNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBadRequest(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body("Datos inválidos: " + e.getMessage());
    }

    @ExceptionHandler({DataAccessResourceFailureException.class})
    public ResponseEntity<String> handleDbConnection(DataAccessResourceFailureException e) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("No se puede conectar a la base de datos. Verifica que MongoDB esté en ejecución.");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneric(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error inesperado: " + e.getMessage());
    }

    public String manejar(Exception e) {
        if (e instanceof RecetaNotFoundException) {
            return e.getMessage();
        }
        if (e instanceof IllegalArgumentException) {
            return "Datos inválidos: " + e.getMessage();
        }
        if (e instanceof DataAccessResourceFailureException || esErrorConexion(e)) {
            return "No se puede conectar a la base de datos.\nVerifica que MongoDB esté en ejecución (puerto 27017).";
        }
        if (e instanceof DataAccessException dae) {
            return "Error en la base de datos: " + dae.getMostSpecificCause().getMessage();
        }
        return "Error inesperado: " + e.getMessage();
    }

    private boolean esErrorConexion(Exception e) {
        Throwable causa = e;
        while (causa != null) {
            String nombre = causa.getClass().getSimpleName();
            if (nombre.contains("MongoTimeout") || nombre.contains("MongoSocket")
                    || nombre.contains("MongoConnection") || nombre.contains("ServerSelection")) {
                return true;
            }
            causa = causa.getCause();
        }
        return false;
    }
}
