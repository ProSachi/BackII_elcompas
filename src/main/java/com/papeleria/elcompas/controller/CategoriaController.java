package com.papeleria.elcompas.controller;

import com.papeleria.elcompas.DTO.CategoriaResponseDTO;
import com.papeleria.elcompas.DTO.CrearCategoriaDTO;
import com.papeleria.elcompas.service.CategoriaService; // Importamos el servicio

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "API Categorias", description = "Documentación de las API de categorias")
@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService; // Inyectamos el Servicio

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
       public List<CategoriaResponseDTO> getAllCategorias() {
        return categoriaService.getAllCategorias();

    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> createCategoria(@Valid @RequestBody CrearCategoriaDTO dto) {
        CategoriaResponseDTO nuevaCategoria = categoriaService.createCategoria(dto);
        return new ResponseEntity<>(nuevaCategoria, HttpStatus.CREATED);
    }


   
    @DeleteMapping("/{id}")
    public ResponseEntity<CategoriaResponseDTO> deleteCategoria(@Valid @PathVariable Long id, CategoriaResponseDTO dto) {
        categoriaService.deleteCategoria(id, dto);
        return ResponseEntity.noContent().build(); // Devuelve un 204 No Content
    }
}