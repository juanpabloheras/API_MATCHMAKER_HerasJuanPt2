/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package bo;

import dtos.ProfileDTO;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author juanpheras
 */
public class API_MATCH_BO {

    public static void main(String[] args) {
        try {
            PerfilesBO p = new PerfilesBO();
            List<ProfileDTO> lista = p.obtenerPerfilesPorCriterio("F", "México", 20);
            lista.stream().forEach(System.out::println);
        } catch (Exception ex) {
            Logger.getLogger(API_MATCH_BO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
