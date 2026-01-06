package com.example.emprendimiento.mapper;

import com.example.emprendimiento.dto.EmprendimientoDTO;
import com.example.emprendimiento.dto.EmprendimientoResponseDTO;
import com.example.emprendimiento.model.Emprendimiento;
import org.springframework.stereotype.Component;

@Component
public class EmprendimientoMapper {

    public Emprendimiento toEntity(EmprendimientoDTO dto) {
        if (dto == null) {
            return null;
        }

        Emprendimiento emprendimiento = new Emprendimiento();
        emprendimiento.setEmprendedorId(dto.getEmprendedorId());
        emprendimiento.setLogoEmprendimiento(dto.getLogoEmprendimiento());
        emprendimiento.setNombreEmprendimiento(dto.getNombreEmprendimiento());
        emprendimiento.setDescripcion(dto.getDescripcion());
        emprendimiento.setCiudad(dto.getCiudad());
        emprendimiento.setCategoria(dto.getCategoria());
        emprendimiento.setCorreoElectronico(dto.getCorreoElectronico());
        emprendimiento.setNumeroTelefonico(dto.getNumeroTelefonico());
        emprendimiento.setFacebook(dto.getFacebook());
        emprendimiento.setInstagram(dto.getInstagram());
        emprendimiento.setWhatsapp(dto.getWhatsapp());
        emprendimiento.setWebsite(dto.getWebsite());
        emprendimiento.setEtiquetas(dto.getEtiquetas());

        return emprendimiento;
    }

    public EmprendimientoResponseDTO toResponseDTO(Emprendimiento entity) {
        if (entity == null) {
            return null;
        }

        EmprendimientoResponseDTO dto = new EmprendimientoResponseDTO();
        dto.setId(entity.getId());
        dto.setEmprendedorId(entity.getEmprendedorId());
        dto.setLogoEmprendimiento(entity.getLogoEmprendimiento());
        dto.setNombreEmprendimiento(entity.getNombreEmprendimiento());
        dto.setDescripcion(entity.getDescripcion());
        dto.setCiudad(entity.getCiudad());
        dto.setCategoria(entity.getCategoria());
        dto.setCorreoElectronico(entity.getCorreoElectronico());
        dto.setNumeroTelefonico(entity.getNumeroTelefonico());
        dto.setFacebook(entity.getFacebook());
        dto.setInstagram(entity.getInstagram());
        dto.setWhatsapp(entity.getWhatsapp());
        dto.setWebsite(entity.getWebsite());
        dto.setEtiquetas(entity.getEtiquetas());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setFechaActualizacion(entity.getFechaActualizacion());

        return dto;
    }

    public void updateEntityFromDTO(EmprendimientoDTO dto, Emprendimiento entity) {
        if (dto == null || entity == null) {
            return;
        }

        if (dto.getLogoEmprendimiento() != null) {
            entity.setLogoEmprendimiento(dto.getLogoEmprendimiento());
        }
        if (dto.getNombreEmprendimiento() != null) {
            entity.setNombreEmprendimiento(dto.getNombreEmprendimiento());
        }
        if (dto.getDescripcion() != null) {
            entity.setDescripcion(dto.getDescripcion());
        }
        if (dto.getCiudad() != null) {
            entity.setCiudad(dto.getCiudad());
        }
        if (dto.getCategoria() != null) {
            entity.setCategoria(dto.getCategoria());
        }
        if (dto.getCorreoElectronico() != null) {
            entity.setCorreoElectronico(dto.getCorreoElectronico());
        }
        if (dto.getNumeroTelefonico() != null) {
            entity.setNumeroTelefonico(dto.getNumeroTelefonico());
        }
        if (dto.getFacebook() != null) {
            entity.setFacebook(dto.getFacebook());
        }
        if (dto.getInstagram() != null) {
            entity.setInstagram(dto.getInstagram());
        }
        if (dto.getWhatsapp() != null) {
            entity.setWhatsapp(dto.getWhatsapp());
        }
        if (dto.getWebsite() != null) {
            entity.setWebsite(dto.getWebsite());
        }
        if (dto.getEtiquetas() != null) {
            entity.setEtiquetas(dto.getEtiquetas());
        }
    }
}
