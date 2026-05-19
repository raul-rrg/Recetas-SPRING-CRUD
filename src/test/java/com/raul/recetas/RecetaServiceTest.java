package com.raul.recetas;

import com.raul.recetas.exception.RecetaNotFoundException;
import com.raul.recetas.model.Receta;
import com.raul.recetas.repository.RecetaRepository;
import com.raul.recetas.service.impl.RecetaServiceImpl;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecetaServiceTest {

    @Mock
    private RecetaRepository repository;

    @Mock
    private Validator validator;

    @InjectMocks
    private RecetaServiceImpl recetaService;

    private Receta recetaEjemplo() {
        Receta r = new Receta();
        r.setId("abc123");
        r.setNombre("Tortilla");
        r.setDescripcion("Tortilla española clásica");
        r.setIngredientes(List.of("huevos", "patatas", "aceite"));
        r.setCategoria("COMIDA");
        r.setDificultad("FACIL");
        r.setTiempoMinutos(30);
        r.setFechaCreacion(LocalDateTime.now());
        return r;
    }

    @Test
    void listarTodas_retornaLista() {
        when(repository.findAll()).thenReturn(List.of(recetaEjemplo()));
        List<Receta> resultado = recetaService.listarTodas();
        assertEquals(1, resultado.size());
        verify(repository).findAll();
    }

    @Test
    void buscarPorId_existente_retornaReceta() {
        when(repository.findById("abc123")).thenReturn(Optional.of(recetaEjemplo()));
        Receta resultado = recetaService.buscarPorId("abc123");
        assertEquals("Tortilla", resultado.getNombre());
    }

    @Test
    void buscarPorId_inexistente_lanzaExcepcion() {
        when(repository.findById("xxx")).thenReturn(Optional.empty());
        assertThrows(RecetaNotFoundException.class, () -> recetaService.buscarPorId("xxx"));
    }

    @Test
    void crear_guardaYRetornaReceta() {
        Receta receta = recetaEjemplo();
        receta.setId(null);
        when(validator.validate(any(Receta.class))).thenReturn(new HashSet<>());
        when(repository.save(any(Receta.class))).thenReturn(receta);

        Receta resultado = recetaService.crear(receta);

        assertNotNull(resultado);
        verify(repository).save(receta);
    }

    @Test
    void eliminar_existente_eliminaReceta() {
        when(repository.findById("abc123")).thenReturn(Optional.of(recetaEjemplo()));
        doNothing().when(repository).deleteById("abc123");

        recetaService.eliminar("abc123");

        verify(repository).deleteById("abc123");
    }
}
