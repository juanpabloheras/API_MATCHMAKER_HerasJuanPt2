/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package bo;

import dominio.Perfil;
import dtos.ProfileDTO;
import java.util.List;

/**
 *
 * @author juanpheras
 */
public interface IPerfilesBO {
    
    public List<ProfileDTO> obtenerPerfilesPorCriterio(String genero, String pais, int edad) throws Exception;
    
    
    public ProfileDTO registrarPerfil(ProfileDTO usuarioNuevo) throws Exception;
    
}
