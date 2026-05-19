package com.raul.recetas.model;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "recetas")
public class Receta {
    @Id
    private String id;
    @NotBlank
    @Size(min = 3, max = 100)
    private String nombre;
    @NotBlank
    private String descripcion;
    @NotEmpty
    private List<String> ingredientes;
    private String categoria; // DESAYUNO, COMIDA, CENA, POSTRE, SNACK
    private String dificultad; // FACIL, MEDIA, DIFICIL
    @Min(1)
    @Max(600)
    private Integer tiempoMinutos;
    private LocalDateTime fechaCreacion;
}
