package com.raul.recetas.controller;

import com.raul.recetas.dto.RecetaDTO;
import com.raul.recetas.service.RecetaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
public class RecetaRestController {

    @Autowired
    private RecetaService recetaService;

    @GetMapping
    public List<RecetaDTO> listar() {
        return recetaService.listarTodas().stream()
                .map(RecetaDTO::from)
                .toList();
    }

    @GetMapping("/{id}")
    public RecetaDTO buscarPorId(@PathVariable String id) {
        return RecetaDTO.from(recetaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<RecetaDTO> crear(@Valid @RequestBody RecetaDTO dto) {
        RecetaDTO creada = RecetaDTO.from(recetaService.crear(dto.toReceta()));
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public RecetaDTO actualizar(@PathVariable String id, @Valid @RequestBody RecetaDTO dto) {
        return RecetaDTO.from(recetaService.actualizar(id, dto.toReceta()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        recetaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
