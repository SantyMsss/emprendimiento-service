package com.example.emprendimiento.service;

import com.example.emprendimiento.dto.EmprendimientoDTO;
import com.example.emprendimiento.dto.EmprendimientoResponseDTO;
import com.example.emprendimiento.mapper.EmprendimientoMapper;
import com.example.emprendimiento.model.Emprendimiento;
import com.example.emprendimiento.repository.EmprendimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmprendimientoService {

    private final EmprendimientoRepository emprendimientoRepository;
    private final EmprendimientoMapper emprendimientoMapper;

    @Transactional
    public EmprendimientoResponseDTO crearEmprendimiento(EmprendimientoDTO emprendimientoDTO) {
        Emprendimiento emprendimiento = emprendimientoMapper.toEntity(emprendimientoDTO);
        Emprendimiento savedEmprendimiento = emprendimientoRepository.save(emprendimiento);
        return emprendimientoMapper.toResponseDTO(savedEmprendimiento);
    }

    @Transactional(readOnly = true)
    public EmprendimientoResponseDTO obtenerEmprendimientoPorId(Long id) {
        Emprendimiento emprendimiento = emprendimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emprendimiento no encontrado con ID: " + id));
        return emprendimientoMapper.toResponseDTO(emprendimiento);
    }

    @Transactional(readOnly = true)
    public boolean existeEmprendimiento(Long id) {
        return emprendimientoRepository.existsById(id);
    }

    @Transactional(readOnly = true)
    public List<EmprendimientoResponseDTO> obtenerTodosLosEmprendimientos() {
        return emprendimientoRepository.findAll()
                .stream()
                .map(emprendimientoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EmprendimientoResponseDTO> obtenerEmprendimientosPorEmprendedor(Long emprendedorId) {
        return emprendimientoRepository.findByEmprendedorId(emprendedorId)
                .stream()
                .map(emprendimientoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public boolean tieneEmprendimientos(Long emprendedorId) {
        return emprendimientoRepository.existsByEmprendedorId(emprendedorId);
    }

    @Transactional(readOnly = true)
    public long contarEmprendimientos(Long emprendedorId) {
        return emprendimientoRepository.countByEmprendedorId(emprendedorId);
    }

    @Transactional(readOnly = true)
    public List<EmprendimientoResponseDTO> buscarPorCategoria(String categoria) {
        return emprendimientoRepository.findByCategoria(categoria)
                .stream()
                .map(emprendimientoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EmprendimientoResponseDTO> buscarPorCiudad(String ciudad) {
        return emprendimientoRepository.findByCiudad(ciudad)
                .stream()
                .map(emprendimientoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EmprendimientoResponseDTO> buscarPorNombre(String nombre) {
        return emprendimientoRepository.findByNombreEmprendimientoContainingIgnoreCase(nombre)
                .stream()
                .map(emprendimientoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EmprendimientoResponseDTO> buscarPorEtiqueta(String etiqueta) {
        return emprendimientoRepository.findByEtiqueta(etiqueta)
                .stream()
                .map(emprendimientoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EmprendimientoResponseDTO> buscarPorCiudadYCategoria(String ciudad, String categoria) {
        return emprendimientoRepository.findByCiudadAndCategoria(ciudad, categoria)
                .stream()
                .map(emprendimientoMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public EmprendimientoResponseDTO actualizarEmprendimiento(Long id, EmprendimientoDTO emprendimientoDTO) {
        Emprendimiento emprendimiento = emprendimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emprendimiento no encontrado con ID: " + id));
        
        emprendimientoMapper.updateEntityFromDTO(emprendimientoDTO, emprendimiento);
        Emprendimiento updatedEmprendimiento = emprendimientoRepository.save(emprendimiento);
        return emprendimientoMapper.toResponseDTO(updatedEmprendimiento);
    }

    @Transactional
    public void eliminarEmprendimiento(Long id) {
        if (!emprendimientoRepository.existsById(id)) {
            throw new RuntimeException("Emprendimiento no encontrado con ID: " + id);
        }
        emprendimientoRepository.deleteById(id);
    }
}
