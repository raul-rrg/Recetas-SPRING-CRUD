package com.raul.recetas.dto;

import com.raul.recetas.model.Receta;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecetaDTO {

    private String id;
    private String nombre;
    private String descripcion;
    private List<String> ingredientes;
    private String categoria;
    private String dificultad;
    private Integer tiempoMinutos;
    private LocalDateTime fechaCreacion;

    public static RecetaDTO from(Receta r) {
        return new RecetaDTO(
            r.getId(), r.getNombre(), r.getDescripcion(),
            r.getIngredientes(), r.getCategoria(), r.getDificultad(),
            r.getTiempoMinutos(), r.getFechaCreacion()
        );
    }

    public Receta toReceta() {
        Receta r = new Receta();
        r.setNombre(this.nombre);
        r.setDescripcion(this.descripcion);
        r.setIngredientes(this.ingredientes);
        r.setCategoria(this.categoria);
        r.setDificultad(this.dificultad);
        r.setTiempoMinutos(this.tiempoMinutos);
        return r;
    }
}
