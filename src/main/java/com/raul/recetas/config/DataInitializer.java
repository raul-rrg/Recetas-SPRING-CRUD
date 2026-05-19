package com.raul.recetas.config;

import com.raul.recetas.model.Receta;
import com.raul.recetas.repository.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RecetaRepository repository;

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;

        repository.saveAll(List.of(
                receta("Tortilla española",
                        "Tortilla clásica de patatas con cebolla pochada",
                        List.of("patatas", "huevos", "cebolla", "aceite de oliva", "sal"),
                        "COMIDA", "MEDIA", 40),

                receta("Gazpacho andaluz",
                        "Sopa fría de tomate perfecta para el verano",
                        List.of("tomates", "pepino", "pimiento verde", "ajo", "pan", "aceite", "vinagre", "sal"),
                        "CENA", "FACIL", 15),

                receta("Brownie de chocolate",
                        "Brownie húmedo y esponjoso con pepitas de chocolate",
                        List.of("chocolate negro", "mantequilla", "huevos", "azúcar", "harina", "nueces"),
                        "POSTRE", "MEDIA", 45),

                receta("Tostadas con aguacate",
                        "Desayuno saludable con aguacate y tomate cherry",
                        List.of("pan de masa madre", "aguacate", "tomate cherry", "limón", "sal", "pimienta"),
                        "DESAYUNO", "FACIL", 10),

                receta("Nachos con guacamole",
                        "Nachos crujientes acompañados de guacamole casero",
                        List.of("nachos", "aguacate", "cebolla roja", "tomate", "jalapeño", "cilantro", "limón"),
                        "SNACK", "FACIL", 20),

                receta("Paella valenciana",
                        "Paella tradicional con pollo, conejo y verduras",
                        List.of("arroz", "pollo", "conejo", "judías verdes", "tomate", "pimentón", "azafrán", "aceite"),
                        "COMIDA", "DIFICIL", 90)
        ));

        System.out.println(">>> Datos de ejemplo insertados en MongoDB <<<");
    }

    private Receta receta(String nombre, String descripcion, List<String> ingredientes,
                          String categoria, String dificultad, int tiempo) {
        Receta r = new Receta();
        r.setNombre(nombre);
        r.setDescripcion(descripcion);
        r.setIngredientes(ingredientes);
        r.setCategoria(categoria);
        r.setDificultad(dificultad);
        r.setTiempoMinutos(tiempo);
        r.setFechaCreacion(LocalDateTime.now());
        return r;
    }
}
