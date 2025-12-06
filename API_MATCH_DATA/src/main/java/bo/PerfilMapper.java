/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo;

import dominio.Perfil;
import dtos.ProfileDTO;

/**
 *
 * @author juanpheras
 */
public class PerfilMapper {

    // ENTIDAD → DTO
    public static ProfileDTO toDTO(Perfil entity) {
        if (entity == null) {
            return null;
        }

        ProfileDTO dto = new ProfileDTO();
        dto.setNombre(entity.getNombre());
        dto.setApellidoPaterno(entity.getApelllidoPaterno());
        dto.setApellidoMaterno(entity.getApellidoMaterno());
        dto.setCorreo(entity.getCorreo());
        dto.setCelular(entity.getCelular());
        dto.setTelefono(entity.getTelefono());
        dto.setGenero(entity.getGenero());
        dto.setPais(entity.getPais());
        dto.setEdad(entity.getEdad());
        dto.setDireccion(entity.getDireccion());
        dto.setFoto(entity.getFoto());
        dto.setFechaNacimiento(entity.getFechaNacimiento());

        return dto;
    }
    
    // DTO → ENTIDAD
    public static Perfil toEntity(ProfileDTO dto) {
        if (dto == null) return null;

        Perfil entity = new Perfil();
        entity.setNombre(dto.getNombre());
        entity.setApelllidoPaterno(dto.getApellidoPaterno());
        entity.setApellidoMaterno(dto.getApellidoMaterno());
        entity.setCorreo(dto.getCorreo());
        entity.setCelular(dto.getCelular());
        entity.setTelefono(dto.getTelefono());
        entity.setGenero(dto.getGenero());
        entity.setPais(dto.getPais());
        entity.setEdad(dto.getEdad());
        entity.setDireccion(dto.getDireccion());
        entity.setFoto(dto.getFoto());
        entity.setFechaNacimiento(dto.getFechaNacimiento());

        return entity;
    }
}
