/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo;

import daos.IPerfilesDAO;
import daos.PerfilesDAO;
import dominio.Perfil;
import dtos.ProfileDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author juanpheras
 */
public class PerfilesBO implements IPerfilesBO{
    
    IPerfilesDAO perfilesDAO = new PerfilesDAO();

    

    @Override
    public List<ProfileDTO> obtenerPerfilesPorCriterio(String genero, String pais, int edad) throws Exception {
        List<Perfil> perfilesEntidad = perfilesDAO.obtenerPerfilesPorCriterio(genero, pais, edad);
        
        List<ProfileDTO> perfilesDTO = new ArrayList<>();
        for (Perfil perfil : perfilesEntidad) {
            perfilesDTO.add(PerfilMapper.toDTO(perfil));
        }
        
        return perfilesDTO;
    }

    @Override
    public ProfileDTO registrarPerfil(ProfileDTO usuarioNuevo) throws Exception {
        Perfil perfil = perfilesDAO.registrarPerfil(PerfilMapper.toEntity(usuarioNuevo));
        
        return PerfilMapper.toDTO(perfil);
    }
    
}
