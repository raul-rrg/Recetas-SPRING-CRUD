package com.raul.recetas.service;

import com.raul.recetas.model.Receta;

import java.util.List;

public interface RecetaService {

    List<Receta> listarTodas();

    Receta buscarPorId(String id);

    Receta crear(Receta receta);

    Receta actualizar(String id, Receta receta);

    void eliminar(String id);
}
