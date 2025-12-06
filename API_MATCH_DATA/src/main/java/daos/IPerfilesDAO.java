
package daos;

import dominio.Perfil;
import java.util.List;

/**
 *
 * @author juanpheras
 */
public interface IPerfilesDAO {
    
    public List<Perfil> obtenerPerfilesPorCriterio(String genero, String pais, int edad) throws Exception;
    
    public Perfil registrarPerfil(Perfil usuarioNuevo) throws Exception;
    
}
