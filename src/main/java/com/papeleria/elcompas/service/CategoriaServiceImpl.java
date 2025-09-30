package com.papeleria.elcompas.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.papeleria.elcompas.DTO.CategoriaResponseDTO;
import com.papeleria.elcompas.DTO.CrearCategoriaDTO;
import com.papeleria.elcompas.Mapper.CategoriaMapper;
import com.papeleria.elcompas.model.Categoria;
import com.papeleria.elcompas.model.Producto;
import com.papeleria.elcompas.repository.CategoriaRepository;
import com.papeleria.elcompas.repository.ProductoRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaMapper categoriaMapper;

    @Override
    public CategoriaResponseDTO createCategoria(CrearCategoriaDTO dto) {
        // Lógica de negocio: Validar que el nombre no esté repetido
        categoriaRepository.findByNombre(dto.getNombre()).ifPresent(c -> {
            throw new IllegalArgumentException("La categoría '" + c.getNombre() + "' ya existe.");
        });
        Categoria categoria = categoriaMapper.toEntity(dto);
        Categoria guardada = categoriaRepository.save(categoria);
        return categoriaMapper.toResponseDTO(guardada);

    }

    @Override
    public List<CategoriaResponseDTO> getAllCategorias() {
        return categoriaRepository.findAll().stream()
                .map(categoriaMapper::toResponseDTO)
                .collect(Collectors.toList());

    }

    @Override
    public void deleteCategoria(Long id, CategoriaResponseDTO dto) {
        // Lógica de negocio: No permitir eliminar si tiene productos asociados

        categoriaRepository.findByNombre(dto.getNombre()).ifPresentOrElse(c -> {
            List<Producto> productosAsociados = productoRepository.findByCategoriaId(id);
            if (!productosAsociados.isEmpty()) {
                throw new IllegalStateException("No se puede eliminar la categoría '" + dto.getNombre()
                        + "' porque tiene productos asociados.");
            }
            categoriaRepository.deleteById(id);
        },
                () -> {

                    throw new IllegalArgumentException("La categoría '" + dto.getNombre() + "' no existe.");
                });

    }

}