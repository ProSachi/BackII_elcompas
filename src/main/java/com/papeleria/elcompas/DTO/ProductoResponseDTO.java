package com.papeleria.elcompas.DTO;

import lombok.Data;

@Data
public class ProductoResponseDTO {
    private Long id;
    private String nombre;
    private double precio;
    private String nombreCategoria; // Aplanamos la estructura para el cliente
// Getters y Setters whit lombok
}
