package com.papeleria.elcompas.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CrearProductoDTO {
    @NotBlank @Size(max=100)
    private String nombre;
    @Positive
    private double precio;
    @PositiveOrZero
    private int stock;
    @NotNull
    private Long categoriaId; // Solo pedimos el ID, no el objeto completo
 // Getters y Setters whit lombok
}
