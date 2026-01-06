package com.example.emprendimiento.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmprendimientoResponseDTO {

    private Long id;
    private Long emprendedorId;
    private String logoEmprendimiento;
    private String nombreEmprendimiento;
    private String descripcion;
    private String ciudad;
    private String categoria;
    private String correoElectronico;
    private String numeroTelefonico;
    private String facebook;
    private String instagram;
    private String whatsapp;
    private String website;
    private List<String> etiquetas;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}
