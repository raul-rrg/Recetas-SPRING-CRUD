package com.raul.recetas.service.impl;

import com.raul.recetas.exception.RecetaNotFoundException;
import com.raul.recetas.model.Receta;
import com.raul.recetas.repository.RecetaRepository;
import com.raul.recetas.service.RecetaService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class RecetaServiceImpl implements RecetaService {

    @Autowired
    private RecetaRepository repository;

    @Autowired
    private Validator validator;

    @Override
    public List<Receta> listarTodas() {
        return repository.findAll();
    }

    @Override
    public Receta buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecetaNotFoundException(id));
    }

    @Override
    public Receta crear(Receta receta) {
        receta.setFechaCreacion(LocalDateTime.now());
        validar(receta);
        return repository.save(receta);
    }

    @Override
    public Receta actualizar(String id, Receta receta) {
        Receta existente = buscarPorId(id);
        existente.setNombre(receta.getNombre());
        existente.setDescripcion(receta.getDescripcion());
        existente.setIngredientes(receta.getIngredientes());
        existente.setCategoria(receta.getCategoria());
        existente.setDificultad(receta.getDificultad());
        existente.setTiempoMinutos(receta.getTiempoMinutos());
        validar(existente);
        return repository.save(existente);
    }

    @Override
    public void eliminar(String id) {
        buscarPorId(id);
        repository.deleteById(id);
    }



    private void validar(Receta receta) {
        // Comprueba que los campos cumplen las restricciones definidas en el modelo (@NotBlank, @Size, @Min...)
        Set<ConstraintViolation<Receta>> erroresDeValidacion = validator.validate(receta);

        if (!erroresDeValidacion.isEmpty()) {
            // Construimos un mensaje con todos los campos que han fallado
            String mensajeError = "";
            for (ConstraintViolation<Receta> error : erroresDeValidacion) {
                if (!mensajeError.isEmpty()) {
                    mensajeError += ", ";
                }
                mensajeError += error.getPropertyPath() + ": " + error.getMessage();
            }
            // Lanzamos la excepción para que el controlador la capture y la muestre al usuario
            throw new IllegalArgumentException(mensajeError);
        }
    }
}
