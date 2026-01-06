package com.example.emprendimiento.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "emprendimientos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Emprendimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emprendedor_id", nullable = false)
    private Long emprendedorId; // FK del id de usuario

    @Column(name = "logo_emprendimiento", length = 500)
    private String logoEmprendimiento; // URL de imagen

    @Column(name = "nombre_emprendimiento", nullable = false, length = 200)
    private String nombreEmprendimiento;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "ciudad", length = 100)
    private String ciudad;

    @Column(name = "categoria", length = 100)
    private String categoria;

    @Column(name = "correo_electronico", length = 100)
    private String correoElectronico; // Puede ser null

    @Column(name = "numero_telefonico", length = 20)
    private String numeroTelefonico;

    // Redes sociales
    @Column(name = "facebook", length = 200)
    private String facebook;

    @Column(name = "instagram", length = 200)
    private String instagram;

    @Column(name = "whatsapp", length = 20)
    private String whatsapp;

    @Column(name = "website", length = 200)
    private String website;

    // Etiquetas (hashtags)
    @ElementCollection
    @CollectionTable(name = "emprendimiento_etiquetas", 
                     joinColumns = @JoinColumn(name = "emprendimiento_id"))
    @Column(name = "etiqueta")
    private List<String> etiquetas;

    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
}
