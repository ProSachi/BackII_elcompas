package com.papeleria.elcompas.Mapper;

import com.papeleria.elcompas.DTO.CategoriaResponseDTO;
import com.papeleria.elcompas.DTO.CrearCategoriaDTO;
import com.papeleria.elcompas.model.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoriaMapper {
    
    CategoriaResponseDTO toResponseDTO(Categoria categoria);
    
    Categoria toEntity(CrearCategoriaDTO dto);
}
