package com.papeleria.elcompas.service;

import java.util.List;

import com.papeleria.elcompas.DTO.CategoriaResponseDTO;
import com.papeleria.elcompas.DTO.CrearCategoriaDTO;

public interface CategoriaService {

    public CategoriaResponseDTO createCategoria(CrearCategoriaDTO dto);
    public List<CategoriaResponseDTO> getAllCategorias();
    public void deleteCategoria(Long id, CategoriaResponseDTO dto);

}