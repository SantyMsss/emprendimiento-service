package com.example.emprendimiento.repository;

import com.example.emprendimiento.model.Emprendimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmprendimientoRepository extends JpaRepository<Emprendimiento, Long> {

    // Buscar emprendimientos por emprendedor
    List<Emprendimiento> findByEmprendedorId(Long emprendedorId);

    // Verificar si un emprendedor tiene emprendimientos
    boolean existsByEmprendedorId(Long emprendedorId);

    // Contar emprendimientos por emprendedor
    long countByEmprendedorId(Long emprendedorId);

    // Buscar por categoría
    List<Emprendimiento> findByCategoria(String categoria);

    // Buscar por ciudad
    List<Emprendimiento> findByCiudad(String ciudad);

    // Buscar por nombre (búsqueda parcial)
    List<Emprendimiento> findByNombreEmprendimientoContainingIgnoreCase(String nombre);

    // Buscar por etiquetas
    @Query("SELECT e FROM Emprendimiento e JOIN e.etiquetas et WHERE et = :etiqueta")
    List<Emprendimiento> findByEtiqueta(@Param("etiqueta") String etiqueta);

    // Buscar por ciudad y categoría
    List<Emprendimiento> findByCiudadAndCategoria(String ciudad, String categoria);
}
