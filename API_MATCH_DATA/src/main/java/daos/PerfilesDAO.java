/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import dominio.Perfil;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;

/**
 *
 * @author juanpheras
 */
public class PerfilesDAO implements IPerfilesDAO {

    @Override
    public List<Perfil> obtenerPerfilesPorCriterio(String genero, String pais, int edad) throws Exception {
        EntityManager entityManager = ManejadorConexiones.getEntityManager();

        try {
            String jpql
                    = "SELECT p FROM Perfil p "
                    + "WHERE (p.genero = :g AND p.pais = :p) "
                    + "   OR (p.genero = :g AND p.edad = :e) "
                    + "   OR (p.pais = :p AND p.edad = :e)";

            TypedQuery<Perfil> query = entityManager.createQuery(jpql, Perfil.class);
            query.setParameter("g", genero);
            query.setParameter("p", pais);
            query.setParameter("e", edad);

            return query.getResultList();

        
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Error al encontrar perfiles", e);
        }
    }

    @Override
    public Perfil registrarPerfil(Perfil usuarioNuevo) throws Exception {
        EntityManager entityManager = ManejadorConexiones.getEntityManager();

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(usuarioNuevo);
            entityManager.getTransaction().commit();

            return usuarioNuevo;
        } catch (Exception e) {
            entityManager.getTransaction().rollback();
            throw new Exception("Error al registrarse : " + e.getMessage(), e);
        } finally {
            entityManager.close();
        }
    }

}
