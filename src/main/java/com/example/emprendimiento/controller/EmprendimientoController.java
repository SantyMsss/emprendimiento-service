package com.example.emprendimiento.controller;

import com.example.emprendimiento.dto.EmprendimientoDTO;
import com.example.emprendimiento.dto.EmprendimientoResponseDTO;
import com.example.emprendimiento.service.EmprendimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emprendimientos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmprendimientoController {

    private final EmprendimientoService emprendimientoService;

    @PostMapping
    public ResponseEntity<EmprendimientoResponseDTO> crearEmprendimiento(
            @Valid @RequestBody EmprendimientoDTO emprendimientoDTO) {
        EmprendimientoResponseDTO nuevoEmprendimiento = emprendimientoService.crearEmprendimiento(emprendimientoDTO);
        return new ResponseEntity<>(nuevoEmprendimiento, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmprendimientoResponseDTO> obtenerEmprendimientoPorId(@PathVariable Long id) {
        EmprendimientoResponseDTO emprendimiento = emprendimientoService.obtenerEmprendimientoPorId(id);
        return ResponseEntity.ok(emprendimiento);
    }

    @GetMapping("/{id}/existe")
    public ResponseEntity<Boolean> verificarExistencia(@PathVariable Long id) {
        boolean existe = emprendimientoService.existeEmprendimiento(id);
        return ResponseEntity.ok(existe);
    }

    @GetMapping
    public ResponseEntity<List<EmprendimientoResponseDTO>> obtenerTodosLosEmprendimientos() {
        List<EmprendimientoResponseDTO> emprendimientos = emprendimientoService.obtenerTodosLosEmprendimientos();
        return ResponseEntity.ok(emprendimientos);
    }

    @GetMapping("/emprendedor/{emprendedorId}")
    public ResponseEntity<List<EmprendimientoResponseDTO>> obtenerEmprendimientosPorEmprendedor(
            @PathVariable Long emprendedorId) {
        List<EmprendimientoResponseDTO> emprendimientos = emprendimientoService.obtenerEmprendimientosPorEmprendedor(emprendedorId);
        return ResponseEntity.ok(emprendimientos);
    }

    @GetMapping("/emprendedor/{emprendedorId}/tiene-emprendimientos")
    public ResponseEntity<Boolean> tieneEmprendimientos(@PathVariable Long emprendedorId) {
        boolean tieneEmprendimientos = emprendimientoService.tieneEmprendimientos(emprendedorId);
        return ResponseEntity.ok(tieneEmprendimientos);
    }

    @GetMapping("/emprendedor/{emprendedorId}/contar")
    public ResponseEntity<Long> contarEmprendimientos(@PathVariable Long emprendedorId) {
        long cantidad = emprendimientoService.contarEmprendimientos(emprendedorId);
        return ResponseEntity.ok(cantidad);
    }

    @GetMapping("/buscar/categoria")
    public ResponseEntity<List<EmprendimientoResponseDTO>> buscarPorCategoria(
            @RequestParam String categoria) {
        List<EmprendimientoResponseDTO> emprendimientos = emprendimientoService.buscarPorCategoria(categoria);
        return ResponseEntity.ok(emprendimientos);
    }

    @GetMapping("/buscar/ciudad")
    public ResponseEntity<List<EmprendimientoResponseDTO>> buscarPorCiudad(
            @RequestParam String ciudad) {
        List<EmprendimientoResponseDTO> emprendimientos = emprendimientoService.buscarPorCiudad(ciudad);
        return ResponseEntity.ok(emprendimientos);
    }

    @GetMapping("/buscar/nombre")
    public ResponseEntity<List<EmprendimientoResponseDTO>> buscarPorNombre(
            @RequestParam String nombre) {
        List<EmprendimientoResponseDTO> emprendimientos = emprendimientoService.buscarPorNombre(nombre);
        return ResponseEntity.ok(emprendimientos);
    }

    @GetMapping("/buscar/etiqueta")
    public ResponseEntity<List<EmprendimientoResponseDTO>> buscarPorEtiqueta(
            @RequestParam String etiqueta) {
        List<EmprendimientoResponseDTO> emprendimientos = emprendimientoService.buscarPorEtiqueta(etiqueta);
        return ResponseEntity.ok(emprendimientos);
    }

    @GetMapping("/buscar/ciudad-categoria")
    public ResponseEntity<List<EmprendimientoResponseDTO>> buscarPorCiudadYCategoria(
            @RequestParam String ciudad,
            @RequestParam String categoria) {
        List<EmprendimientoResponseDTO> emprendimientos = emprendimientoService.buscarPorCiudadYCategoria(ciudad, categoria);
        return ResponseEntity.ok(emprendimientos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmprendimientoResponseDTO> actualizarEmprendimiento(
            @PathVariable Long id,
            @Valid @RequestBody EmprendimientoDTO emprendimientoDTO) {
        EmprendimientoResponseDTO emprendimientoActualizado = emprendimientoService.actualizarEmprendimiento(id, emprendimientoDTO);
        return ResponseEntity.ok(emprendimientoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmprendimiento(@PathVariable Long id) {
        emprendimientoService.eliminarEmprendimiento(id);
        return ResponseEntity.noContent().build();
    }
}
