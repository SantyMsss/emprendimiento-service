package com.example.emprendimiento.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmprendimientoDTO {

    private Long id;

    @NotNull(message = "El ID del emprendedor es obligatorio")
    private Long emprendedorId;

    private String logoEmprendimiento;

    @NotBlank(message = "El nombre del emprendimiento es obligatorio")
    @Size(max = 200, message = "El nombre no puede exceder 200 caracteres")
    private String nombreEmprendimiento;

    @Size(max = 5000, message = "La descripción no puede exceder 5000 caracteres")
    private String descripcion;

    @Size(max = 100, message = "La ciudad no puede exceder 100 caracteres")
    private String ciudad;

    @Size(max = 100, message = "La categoría no puede exceder 100 caracteres")
    private String categoria;

    @Email(message = "El correo electrónico debe ser válido")
    private String correoElectronico;

    @Size(max = 20, message = "El número telefónico no puede exceder 20 caracteres")
    private String numeroTelefonico;

    private String facebook;
    private String instagram;
    private String whatsapp;
    private String website;

    private List<String> etiquetas;
}
