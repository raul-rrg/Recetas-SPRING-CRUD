package com.raul.recetas.exception;

public class RecetaNotFoundException extends RuntimeException {

    public RecetaNotFoundException(String id) {
        super("Receta no encontrada con id: " + id);
    }
}
