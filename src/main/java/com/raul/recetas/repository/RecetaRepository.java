package com.raul.recetas.repository;

import com.raul.recetas.model.Receta;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface RecetaRepository extends MongoRepository<Receta, String> {
}
